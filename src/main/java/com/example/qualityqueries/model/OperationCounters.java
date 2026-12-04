package com.example.qualityqueries.model;

/**
 * Contadores instrumentados para comparar estrategias de consulta.
 */
public class OperationCounters {
    public long buildReads;
    public long queryQualityReads;
    public long queryBlockReads;
    public long comparisons;
    public long estimatedBytes;

    public void resetQueryCounters() {
        queryQualityReads = 0;
        queryBlockReads = 0;
        comparisons = 0;
    }
}
