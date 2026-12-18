package com.training.collections;

import java.util.*;
import java.util.concurrent.*;

/**
 * Queue Interface and Implementations
 *
 * Topics:
 * 1. Queue interface - FIFO (First-In-First-Out)
 * 2. PriorityQueue - priority-based ordering
 * 3. LinkedList as Queue - doubly-linked list implementation
 * 4. ArrayDeque - resizable array implementation
 * 5. BlockingQueue - thread-safe queues
 * 6. Queue operations: offer, poll, peek, remove, element
 */
public class QueueOps {

    public static void basicQueueDemo() {
        System.out.println("=== Basic Queue Operations ===");

        // Using LinkedList as Queue
        Queue<String> queue = new LinkedList<>();
        queue.offer("First");
        queue.offer("Second");
        queue.offer("Third");

        System.out.println("Queue: " + queue);
        System.out.println("Size: " + queue.size());
        System.out.println("Peek (view front): " + queue.peek());
        System.out.println("Poll (remove front): " + queue.poll());
        System.out.println("After poll: " + queue);
    }

    public static void linkedListAsQueue() {
        System.out.println("\n=== LinkedList as Queue ===");

        Queue<Integer> queue = new LinkedList<>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);

        System.out.println("Queue: " + queue);

        // Process all elements
        System.out.println("Processing queue:");
        while (!queue.isEmpty()) {
            System.out.println("  Processing: " + queue.poll());
        }
    }

    public static void arrayDequeDemo() {
        System.out.println("\n=== ArrayDeque (Double-Ended Queue) ===");

        Deque<String> deque = new ArrayDeque<>();
        deque.addFirst("Front");
        deque.addLast("Back");
        deque.addFirst("Very Front");

        System.out.println("Deque: " + deque);
        System.out.println("First element: " + deque.getFirst());
        System.out.println("Last element: " + deque.getLast());

        // Remove from both ends
        System.out.println("Remove first: " + deque.removeFirst());
        System.out.println("Remove last: " + deque.removeLast());
        System.out.println("After removals: " + deque);
    }

    public static void priorityQueueDemo() {
        System.out.println("\n=== PriorityQueue (Natural Ordering) ===");

        PriorityQueue<Integer> pq = new PriorityQueue<>();
        pq.add(30);
        pq.add(10);
        pq.add(50);
        pq.add(20);
        pq.add(40);

        System.out.println("PriorityQueue: " + pq);
        System.out.println("Peek (smallest): " + pq.peek());

        System.out.println("Polling elements (smallest first):");
        while (!pq.isEmpty()) {
            System.out.println("  " + pq.poll());
        }
    }

    public static void priorityQueueCustomComparator() {
        System.out.println("\n=== PriorityQueue (Custom Comparator) ===");

        // Max-heap (largest first)
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Comparator.reverseOrder());
        maxHeap.addAll(Arrays.asList(30, 10, 50, 20, 40));

        System.out.println("Max-heap PriorityQueue: " + maxHeap);

        System.out.println("Polling elements (largest first):");
        while (!maxHeap.isEmpty()) {
            System.out.println("  " + maxHeap.poll());
        }
    }

    public static void priorityQueueWithObjects() {
        System.out.println("\n=== PriorityQueue with Custom Objects ===");

        class Task implements Comparable<Task> {
            String name;
            int priority;

            Task(String name, int priority) {
                this.name = name;
                this.priority = priority;
            }

            @Override
            public int compareTo(Task other) {
                return Integer.compare(other.priority, this.priority); // Higher priority first
            }

            @Override
            public String toString() {
                return name + "(p:" + priority + ")";
            }
        }

        PriorityQueue<Task> taskQueue = new PriorityQueue<>();
        taskQueue.add(new Task("Low priority", 1));
        taskQueue.add(new Task("High priority", 5));
        taskQueue.add(new Task("Medium priority", 3));
        taskQueue.add(new Task("Urgent", 10));

        System.out.println("Task queue: " + taskQueue);

        System.out.println("Processing tasks by priority:");
        while (!taskQueue.isEmpty()) {
            System.out.println("  Executing: " + taskQueue.poll());
        }
    }

    public static void blockingQueueDemo() {
        System.out.println("\n=== BlockingQueue (Thread-Safe) ===");

        BlockingQueue<String> blockingQueue = new ArrayBlockingQueue<>(3);

        try {
            blockingQueue.put("Task1");
            blockingQueue.put("Task2");
            blockingQueue.put("Task3");

            System.out.println("BlockingQueue: " + blockingQueue);
            System.out.println("Take: " + blockingQueue.take());
            System.out.println("After take: " + blockingQueue);

            // Try to add to full queue (would block in real scenario)
            boolean offered = blockingQueue.offer("Task4", 1, TimeUnit.SECONDS);
            System.out.println("Offered Task4: " + offered);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void queueMethodsComparison() {
        System.out.println("\n=== Queue Methods Comparison ===");

        Queue<String> queue = new LinkedList<>();

        System.out.println("add() vs offer():");
        System.out.println("  add() throws exception if full");
        System.out.println("  offer() returns false if full");

        System.out.println("\nremove() vs poll():");
        System.out.println("  remove() throws exception if empty");
        System.out.println("  poll() returns null if empty");

        System.out.println("\nelement() vs peek():");
        System.out.println("  element() throws exception if empty");
        System.out.println("  peek() returns null if empty");

        // Demonstration
        queue.clear();
        System.out.println("\nDemonstration:");
        System.out.println("poll() on empty queue: " + queue.poll());
        System.out.println("peek() on empty queue: " + queue.peek());

        queue.add("Item");
        System.out.println("After adding item:");
        System.out.println("poll(): " + queue.poll());
        System.out.println("poll() again: " + queue.poll());
    }

    public static void queueApplications() {
        System.out.println("\n=== Queue Applications ===");

        // 1. Breadth-First Search simulation
        System.out.println("Breadth-First Search simulation:");
        Queue<String> bfsQueue = new LinkedList<>();
        bfsQueue.add("Start");
        bfsQueue.add("Process A");
        bfsQueue.add("Process B");

        while (!bfsQueue.isEmpty()) {
            System.out.println("  Visiting: " + bfsQueue.poll());
        }

        // 2. Print queue
        System.out.println("\nTask scheduling:");
        PriorityQueue<String> taskQueue = new PriorityQueue<>(
            Arrays.asList("Low: Clean desk", "High: Fix bug", "Medium: Write docs")
        );

        while (!taskQueue.isEmpty()) {
            System.out.println("  " + taskQueue.poll());
        }
    }

    public static void performanceComparison() {
        System.out.println("\n=== Performance Comparison ===");

        System.out.println("LinkedList as Queue:");
        System.out.println("  - O(1) add/remove from ends");
        System.out.println("  - Good for frequent modifications");

        System.out.println("\nArrayDeque:");
        System.out.println("  - O(1) add/remove from ends");
        System.out.println("  - Better performance than LinkedList");
        System.out.println("  - Preferred for stack/queue operations");

        System.out.println("\nPriorityQueue:");
        System.out.println("  - O(log n) add/remove");
        System.out.println("  - O(1) peek");
        System.out.println("  - Use when ordering matters");
    }

    public static void main(String[] args) {
        basicQueueDemo();
        linkedListAsQueue();
        arrayDequeDemo();
        priorityQueueDemo();
        priorityQueueCustomComparator();
        priorityQueueWithObjects();
        blockingQueueDemo();
        queueMethodsComparison();
        queueApplications();
        performanceComparison();
    }
}