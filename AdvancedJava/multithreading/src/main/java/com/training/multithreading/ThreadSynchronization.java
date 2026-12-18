package com.training.multithreading;

/**
 * Thread Synchronization
 * 
 * Topics:
 * 1. Race conditions
 * 2. Synchronized methods
 * 3. Synchronized blocks
 * 4. Deadlocks
 */

// Example of shared resource without synchronization
class Counter {
    private int count = 0;

    public void increment() {
        count++;
    }

    public int getCount() {
        return count;
    }
}

// Synchronized counter
class SynchronizedCounter {
    private int count = 0;

    // Synchronized method
    public synchronized void increment() {
        count++;
    }

    public synchronized int getCount() {
        return count;
    }

    // Synchronized block
    public void incrementBlock() {
        synchronized (this) {
            count++;
        }
    }
}

class ThreadSynchronization {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Thread Synchronization ===\n");

        // Problem: Race condition
        System.out.println("--- Without Synchronization (Race Condition) ---");
        Counter unsynchronizedCounter = new Counter();

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                unsynchronizedCounter.increment();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                unsynchronizedCounter.increment();
            }
        });

        t1.start();
        t2.start();
        t1.join();
        t2.join();

        System.out.println("Expected: 2000, Actual: " + unsynchronizedCounter.getCount());

        // Solution: Synchronization
        System.out.println("\n--- With Synchronization ---");
        SynchronizedCounter synchronizedCounter = new SynchronizedCounter();

        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronizedCounter.increment();
            }
        });

        Thread t4 = new Thread(() -> {
            for (int i = 0; i < 1000; i++) {
                synchronizedCounter.increment();
            }
        });

        t3.start();
        t4.start();
        t3.join();
        t4.join();

        System.out.println("Expected: 2000, Actual: " + synchronizedCounter.getCount());
    }
}
