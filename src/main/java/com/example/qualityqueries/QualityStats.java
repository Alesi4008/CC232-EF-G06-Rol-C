package com.example.qualityqueries;

public class QualityStats {
    private static final class BinEntry {
        final int bin;
        int count;
        BinEntry next;

        BinEntry(int bin, int count, BinEntry next) {
            this.bin = bin;
            this.count = count;
            this.next = next;
        }
    }

    private final BinEntry[] buckets;
    private int distinctBins;
    private int totalSamples;
    private final int binCount;

    public QualityStats(int binCount, int tableCapacity) {
        if (binCount < 1 || tableCapacity < 1) {
            throw new IllegalArgumentException("Parámetros inválidos para QualityStats");
        }
        this.binCount = binCount;
        this.buckets = new BinEntry[tableCapacity];
    }

    public void updateBins(double qualityValue) {
        double clamped = Math.max(0.0, Math.min(1.0, qualityValue));
        int bin = (int) Math.min(binCount - 1, Math.floor(clamped * binCount));
        int idx = (bin & 0x7fffffff) % buckets.length;
        BinEntry cur = buckets[idx];
        while (cur != null) {
            if (cur.bin == bin) {
                cur.count++;
                totalSamples++;
                return;
            }
            cur = cur.next;
        }
        buckets[idx] = new BinEntry(bin, 1, buckets[idx]);
        distinctBins++;
        totalSamples++;
    }

    public int countForBin(int bin) {
        int idx = (bin & 0x7fffffff) % buckets.length;
        BinEntry cur = buckets[idx];
        while (cur != null) {
            if (cur.bin == bin) {
                return cur.count;
            }
            cur = cur.next;
        }
        return 0;
    }

    public int distinctBins() {
        return distinctBins;
    }

    public int totalSamples() {
        return totalSamples;
    }
}
