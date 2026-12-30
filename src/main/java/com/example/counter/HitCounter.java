package com.example.counter;

public class HitCounter {
    private int count;

    /** Adds one hit. Called from many threads at once. */
    public synchronized void hit() {
        count++;
    }

    public synchronized int get() {
        return count;
    }

    public void reset() {
        count = 0;
    }
}
