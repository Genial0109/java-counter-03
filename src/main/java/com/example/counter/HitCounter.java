package com.example.counter;

public class HitCounter {
    private volatile int count;

    /** Adds one hit. Called from many threads at once. */
    public void hit() {
        count++;
    }

    public int get() {
        return count;
    }

    public void reset() {
        count = 0;
    }
}
