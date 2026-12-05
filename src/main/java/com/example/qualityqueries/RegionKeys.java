package com.example.qualityqueries;

public class RegionKeys {
    private static final class Entry {
        final String key;
        Entry next;

        Entry(String key, Entry next) {
            this.key = key;
            this.next = next;
        }
    }

    private Entry[] buckets;
    private int size;
    private int dimension;

    public RegionKeys() {
        this(3);
    }

    public RegionKeys(int initialDimension) {
        if (initialDimension < 1) {
            throw new IllegalArgumentException("Dimensión inicial inválida: " + initialDimension);
        }
        this.dimension = initialDimension;
        this.buckets = new Entry[1 << dimension];
        this.size = 0;
    }

    public boolean registerWindow(String key) {
        if (key == null || key.isEmpty()) {
            throw new IllegalArgumentException("La clave no puede ser null ni vacía");
        }
        if (contains(key)) {
            return false;
        }
        int idx = indexFor(key, buckets.length);
        buckets[idx] = new Entry(key, buckets[idx]);
        size++;
        return true;
    }

    public boolean contains(String key) {
        if (key == null) {
            return false;
        }
        Entry cur = buckets[indexFor(key, buckets.length)];
        while (cur != null) {
            if (key.equals(cur.key)) {
                return true;
            }
            cur = cur.next;
        }
        return false;
    }

    public boolean remove(String key) {
        if (key == null) {
            return false;
        }
        int idx = indexFor(key, buckets.length);
        Entry prev = null;
        Entry cur = buckets[idx];
        while (cur != null) {
            if (key.equals(cur.key)) {
                if (prev == null) {
                    buckets[idx] = cur.next;
                } else {
                    prev.next = cur.next;
                }
                size--;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }
        return false;
    }

    public int size() {
        return size;
    }

    public int capacity() {
        return buckets.length;
    }

    private static int indexFor(String key, int capacity) {
        int h = key.hashCode();
        h ^= (h >>> 16);
        return h & (capacity - 1);
    }
}
