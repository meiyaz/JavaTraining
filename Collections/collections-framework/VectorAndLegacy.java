package com.training.collections;

import java.util.*;

/**
 * Legacy Collection Classes
 *
 * Topics:
 * 1. Vector - synchronized dynamic array (thread-safe, legacy)
 * 2. Hashtable - synchronized map (thread-safe, legacy)
 * 3. Enumeration - legacy iterator interface
 * 4. Modern alternatives comparison
 */
public class VectorAndLegacy {

    public static void vectorDemo() {
        System.out.println("=== Vector ===");

        Vector<String> vector = new Vector<>();
        vector.add("Java");
        vector.add("Python");
        vector.add("C++");
        vector.add("JavaScript");

        System.out.println("Vector: " + vector);
        System.out.println("Size: " + vector.size());
        System.out.println("Capacity: " + vector.capacity());
        System.out.println("First element: " + vector.firstElement());
        System.out.println("Last element: " + vector.lastElement());

        // Using Enumeration (legacy way)
        System.out.println("Elements using Enumeration:");
        Enumeration<String> enumeration = vector.elements();
        while (enumeration.hasMoreElements()) {
            System.out.println("  - " + enumeration.nextElement());
        }

        // Remove element
        vector.remove("Python");
        System.out.println("After removing Python: " + vector);

        // Insert at specific position
        vector.insertElementAt("Ruby", 1);
        System.out.println("After inserting Ruby at index 1: " + vector);
    }

    public static void hashtableDemo() {
        System.out.println("\n=== Hashtable ===");

        Hashtable<String, Integer> hashtable = new Hashtable<>();
        hashtable.put("Alice", 25);
        hashtable.put("Bob", 30);
        hashtable.put("Charlie", 28);
        hashtable.put("Diana", 26);

        System.out.println("Hashtable: " + hashtable);
        System.out.println("Get Bob's age: " + hashtable.get("Bob"));
        System.out.println("Contains key 'Alice': " + hashtable.containsKey("Alice"));
        System.out.println("Contains value 30: " + hashtable.containsValue(30));

        // Iterate using Enumeration (legacy way)
        System.out.println("Keys using Enumeration:");
        Enumeration<String> keys = hashtable.keys();
        while (keys.hasMoreElements()) {
            String key = keys.nextElement();
            System.out.println("  " + key + ": " + hashtable.get(key));
        }

        // Remove entry
        hashtable.remove("Bob");
        System.out.println("After removing Bob: " + hashtable);
    }

    public static void legacyVsModern() {
        System.out.println("\n=== Legacy vs Modern Collections ===");

        System.out.println("Vector vs ArrayList:");
        System.out.println("  Vector: synchronized (slower), legacy");
        System.out.println("  ArrayList: not synchronized (faster), modern, use synchronized wrapper if needed");

        System.out.println("\nHashtable vs HashMap:");
        System.out.println("  Hashtable: synchronized, legacy");
        System.out.println("  HashMap: not synchronized, modern, use Collections.synchronizedMap() if needed");

        System.out.println("\nStack is Vector-based:");
        System.out.println("  Stack extends Vector (legacy design)");
        System.out.println("  Modern alternative: use Deque<Integer> deque = new ArrayDeque<>();");
    }

    public static void modernStackAlternative() {
        System.out.println("\n=== Modern Stack Alternative using Deque ===");

        Deque<Integer> deque = new ArrayDeque<>();

        // Push (addLast)
        deque.push(5);
        deque.push(10);
        deque.push(15);

        System.out.println("Deque used as Stack: " + deque);
        System.out.println("Peek (getFirst): " + deque.peek());
        System.out.println("Pop: " + deque.pop());
        System.out.println("After pop: " + deque);
    }

    public static void main(String[] args) {
        vectorDemo();
        hashtableDemo();
        legacyVsModern();
        modernStackAlternative();
    }
}