package com.example.qualityqueries;

import com.example.qualityqueries.model.OperationCounters;
import com.example.qualityqueries.model.QualityMap;

public class BlockMinIndex {
    private final QualityMap map;
    private final int blockSize;
    private final int blocksX;
    private final int blocksY;
    private final double[] blockMin;
    private final int[] blockX;
    private final int[] blockY;

    public BlockMinIndex(QualityMap map) {
        this(map, defaultBlockSize(map.width(), map.height()), null);
    }

    public BlockMinIndex(QualityMap map, int blockSize, OperationCounters counters) {
        if (map == null) {
            throw new IllegalArgumentException("QualityMap no puede ser null");
        }
        if (blockSize < 1) {
            throw new IllegalArgumentException("Tamaño de bloque inválido: " + blockSize);
        }
        this.map = map;
        this.blockSize = blockSize;
        this.blocksX = (map.width() + blockSize - 1) / blockSize;
        this.blocksY = (map.height() + blockSize - 1) / blockSize;
        int totalBlocks = blocksX * blocksY;
        this.blockMin = new double[totalBlocks];
        this.blockX = new int[totalBlocks];
        this.blockY = new int[totalBlocks];
        if (counters != null) {
            counters.estimatedBytes = estimatedBytes();
        }
        build(counters);
    }

    public static int defaultBlockSize(int width, int height) {
        int s = (int) Math.floor(Math.sqrt(Math.min(width, height)));
        return Math.max(2, s);
    }

    private void build(OperationCounters counters) {
        int w = map.width();
        int h = map.height();
        for (int by = 0; by < blocksY; by++) {
            int y0 = by * blockSize;
            int y1 = Math.min(h, y0 + blockSize);
            for (int bx = 0; bx < blocksX; bx++) {
                int x0 = bx * blockSize;
                int x1 = Math.min(w, x0 + blockSize);
                int bestX = x0;
                int bestY = y0;
                double bestQ = map.get(x0, y0);
                if (counters != null) {
                    counters.buildReads++;
                }
                for (int y = y0; y < y1; y++) {
                    for (int x = x0; x < x1; x++) {
                        if (x == x0 && y == y0) {
                            continue;
                        }
                        double q = map.get(x, y);
                        if (counters != null) {
                            counters.buildReads++;
                        }
                        if (ScanMinQuery.isBetter(q, x, y, bestQ, bestX, bestY)) {
                            bestQ = q;
                            bestX = x;
                            bestY = y;
                        }
                    }
                }
                int bIdx = by * blocksX + bx;
                blockMin[bIdx] = bestQ;
                blockX[bIdx] = bestX;
                blockY[bIdx] = bestY;
            }
        }
    }

    public int blockSize() {
        return blockSize;
    }

    public long estimatedBytes() {
        return (long) blocksX * blocksY * 16L;
    }
}
