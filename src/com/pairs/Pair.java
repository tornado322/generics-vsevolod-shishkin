package com.pairs;

public class Pair<K, V> {
    private K firstValue;
    private V secondValue;

    public Pair(K firstValue, V secondValue) {
        this.secondValue = secondValue;
        this.firstValue = firstValue;
    }

    public K getFirst() {
        return this.firstValue;
    }

    public V getSecond() {
        return this.secondValue;
    }

    public void setFirst(K firstValue) {
        this.firstValue = firstValue;
    }

    public void setSecond(V secondValue) {
        this.secondValue = secondValue;
    }
}
