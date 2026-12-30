package com.example.counter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HitCounterTest {
    @Test
    void countsHits() {
        HitCounter c = new HitCounter();
        c.hit();
        c.hit();
        assertEquals(2, c.get());
        c.hit();
        assertEquals(3, c.get());
    }

    @Test
    void reset() {
        HitCounter c = new HitCounter();
        c.hit();
        c.reset();
        assertEquals(0, c.get());
    }
}
