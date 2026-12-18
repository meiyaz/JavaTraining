package com.training.multithreading;

/**
 * Thread Creation in Java
 * 
 * Topics:
 * 1. Creating threads by extending Thread class
 * 2. Creating threads by implementing Runnable interface
 * 3. Thread lifecycle (new, runnable, running, blocked, dead)
 * 4. Thread methods (start, run, sleep, join)
 */

// Method 1: Extend Thread class
class MyThread extends Thread {
    private String name;

    public MyThread(String name) {
        this.name = name;
        setName(name);
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(name + " - Count: " + i);
            try {
                Thread.sleep(500);  // Sleep for 500ms
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        System.out.println(name + " finished");
    }
}

// Method 2: Implement Runnable interface
class PrintTask implements Runnable {
    private String name;

    public PrintTask(String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 3; i++) {
            System.out.println(name + " - Iteration: " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}

class ThreadCreation {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Thread Creation ===\n");

        // Method 1: Extend Thread
        System.out.println("--- Extending Thread Class ---");
        MyThread thread1 = new MyThread("Thread-1");
        MyThread thread2 = new MyThread("Thread-2");

        thread1.start();
        thread2.start();

        thread1.join();  // Wait for thread1 to finish
        thread2.join();  // Wait for thread2 to finish

        System.out.println("\n--- Implementing Runnable Interface ---");

        // Method 2: Implement Runnable
        Thread thread3 = new Thread(new PrintTask("Runnable-1"));
        Thread thread4 = new Thread(new PrintTask("Runnable-2"));

        thread3.start();
        thread4.start();

        thread3.join();
        thread4.join();

        System.out.println("\nMain thread finished");
    }
}
