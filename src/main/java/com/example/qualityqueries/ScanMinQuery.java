package com.example.qualityqueries;

import com.example.qualityqueries.model.OperationCounters;
import com.example.qualityqueries.model.QualityMap;
import com.example.qualityqueries.model.QueryResult;
import com.example.qualityqueries.model.Region;

public class ScanMinQuery {
    private final QualityMap map;

    public ScanMinQuery(QualityMap map) {
        if (map == null) {
            throw new IllegalArgumentException("QualityMap no puede ser null");
        }
        this.map = map;
    }

    public QueryResult query(Region region, OperationCounters counters) {
        int bestX = region.x0();
        int bestY = region.y0();
        double bestQ = map.get(bestX, bestY);
        if (counters != null) {
            counters.queryQualityReads++;
        }
        for (int y = region.y0(); y < region.y1(); y++) {
            for (int x = region.x0(); x < region.x1(); x++) {
                if (x == region.x0() && y == region.y0()) {
                    continue;
                }
                double q = map.get(x, y);
                if (counters != null) {
                    counters.queryQualityReads++;
                    counters.comparisons++;
                }
                if (isBetter(q, x, y, bestQ, bestX, bestY)) {
                    bestQ = q;
                    bestX = x;
                    bestY = y;
                }
            }
        }
        return new QueryResult(region.id(), bestQ, bestX, bestY, "OK");
    }

    public static boolean isBetter(double qa, int xa, int ya, double qb, int xb, int yb) {
        if (qa < qb) {
            return true;
        }
        if (qa > qb) {
            return false;
        }
        if (ya < yb) {
            return true;
        }
        if (ya > yb) {
            return false;
        }
        return xa < xb;
    }
}
