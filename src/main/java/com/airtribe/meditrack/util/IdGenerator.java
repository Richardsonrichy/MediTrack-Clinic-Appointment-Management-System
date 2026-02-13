package com.airtribe.meditrack.util;

import java.util.concurrent.atomic.AtomicInteger;

public class IdGenerator {

    private static final AtomicInteger counter;

    // ✅ STATIC BLOCK
    static {
        counter = new AtomicInteger(1000);
        System.out.println("IdGenerator initialized with starting value 1000");
    }

    private IdGenerator() {
        // prevent object creation
    }

    public static int getNextId() {
        return counter.incrementAndGet();
    }
}


