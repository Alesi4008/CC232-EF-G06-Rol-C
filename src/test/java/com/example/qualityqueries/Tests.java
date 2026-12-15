package com.example.qualityqueries;

import com.example.qualityqueries.model.OperationCounters;
import com.example.qualityqueries.model.QualityMap;
import com.example.qualityqueries.model.QueryResult;
import com.example.qualityqueries.model.Region;

public class Tests {
    public static void main(String[] args) {
        testQualityAgenda();
        testRegionKeysGrow();
        testQualityStats();
        testBlockMinIndexEquivalence();
        testFusionRunAtomic();
        System.out.println("ROL_C_TESTS_OK");
    }

    private static void testQualityAgenda() {
        QueryResult[] items = {
                new QueryResult("r3", 0.2, 1, 1, "OK"),
                new QueryResult("r2", 0.1, 2, 2, "OK"),
                new QueryResult("r1", 0.1, 0, 0, "OK")
        };
        QualityAgenda agenda = new QualityAgenda(items);
        check(agenda.nextTile().regionId().equals("r1"), "desempate lexicográfico r1");
        check(agenda.nextTile().regionId().equals("r2"), "siguiente r2");
        check(agenda.nextTile().regionId().equals("r3"), "último r3");
    }

    private static void testRegionKeysGrow() {
        RegionKeys keys = new RegionKeys(2, 0.75);
        int cap0 = keys.capacity();
        for (int i = 0; i < 12; i++) {
            check(keys.registerWindow("win_" + i), "insert win_" + i);
        }
        check(keys.capacity() > cap0 && keys.resizeCount() > 0, "crecimiento esperado");
        for (int i = 0; i < 12; i++) {
            check(keys.contains("win_" + i), "rehash preserva win_" + i);
        }
    }

    private static void testQualityStats() {
        QualityStats stats = new QualityStats(10, 8);
        stats.updateBins(0.05);
        stats.updateBins(0.08);
        stats.updateBins(0.95);
        check(stats.totalSamples() == 3 && stats.distinctBins() == 2 && stats.countForBin(0) == 2, "bins");

        QualityStats.HashKeySet hset = new QualityStats.HashKeySet(8);
        QualityStats.AvlKeySet aset = new QualityStats.AvlKeySet();
        String[] keys = { "k3", "k1", "k2", "k1" };
        for (String k : keys) {
            check(hset.add(k) == aset.add(k), "paridad HashSet/AvlSet");
        }
        check(hset.size() == 3 && aset.size() == 3, "tamaño sets");
    }

    private static void testBlockMinIndexEquivalence() {
        int w = 13, h = 11;
        double[] values = new double[w * h];
        for (int y = 0; y < h; y++) {
            for (int x = 0; x < w; x++) {
                values[y * w + x] = 0.5 + ((x * 7 + y * 13) % 17) * 0.01;
            }
        }
        values[10 * w + 12] = 0.01;
        QualityMap map = new QualityMap(w, h, values);
        ScanMinQuery scan = new ScanMinQuery(map);
        OperationCounters bc = new OperationCounters();
        BlockMinIndex block = new BlockMinIndex(map, 4, bc);
        check(bc.buildReads == (long) w * h, "buildReads exacto");

        Region[] queries = {
                new Region("full", 0, 0, 13, 11),
                new Region("edge", 1, 2, 13, 11),
                new Region("single", 12, 10, 13, 11)
        };
        for (Region r : queries) {
            QueryResult rs = scan.query(r, new OperationCounters());
            QueryResult rb = block.query(r, new OperationCounters());
            check(Double.compare(rs.minimum(), rb.minimum()) == 0 && rs.x() == rb.x() && rs.y() == rb.y(),
                    "equivalencia AMQ en " + r.id());
        }
    }

    private static void testFusionRunAtomic() {
        FusionRun run = new FusionRun();
        int n1 = run.publishQuality(new QueryResult[] {
                new QueryResult("a", 0.2, 1, 1, "OK"),
                QueryResult.rejected("bad", "REJECTED_FORMAT")
        });
        check(n1 == 1 && run.committedCount() == 1, "publica solo válidos");
        int n2 = run.publishQuality(new QueryResult[] {
                QueryResult.rejected("bad2", "REJECTED_OUT_OF_BOUNDS")
        });
        check(n2 == 1 && run.snapshot()[0].regionId().equals("a"), "no corrompe estado ante lote inválido");
    }

    private static void check(boolean cond, String msg) {
        if (!cond) {
            throw new AssertionError("Fallo: " + msg);
        }
    }
}
