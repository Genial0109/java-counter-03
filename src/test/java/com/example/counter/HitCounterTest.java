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

@Test
void manyThreads() throws InterruptedException {
    HitCounter c = new HitCounter();
    Thread[] threads = new Thread[4];
    for (int t = 0; t < threads.length; t++) {
        threads[t] = new Thread(() -> {
            for (int i = 0; i < 100_000; i++) {
                c.hit();
            }
        });
        threads[t].start();
    }
    for (Thread t : threads) {
        t.join();
    }
    assertEquals(400_000, c.get());
}
}
