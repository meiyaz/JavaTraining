package com.training.collections;

import java.util.*;

/**
 * Map Interface and Implementations
 *
 * Topics:
 * 1. HashMap - hash table implementation
 * 2. LinkedHashMap - maintains insertion order
 * 3. TreeMap - sorted map (Red-Black tree)
 * 4. Hashtable - synchronized legacy map
 * 5. Common operations: put, get, remove, contains
 */
public class MapOps {

    public static void hashMapDemo() {
        System.out.println("=== HashMap ===");

        Map<String, Integer> studentGrades = new HashMap<>();
        studentGrades.put("Alice", 95);
        studentGrades.put("Bob", 87);
        studentGrades.put("Charlie", 92);
        studentGrades.put("Diana", 88);

        System.out.println("HashMap: " + studentGrades);
        System.out.println("Size: " + studentGrades.size());
        System.out.println("Bob's grade: " + studentGrades.get("Bob"));

        // Check if key exists
        System.out.println("Contains key 'Alice': " + studentGrades.containsKey("Alice"));
        System.out.println("Contains value 95: " + studentGrades.containsValue(95));

        // Remove entry
        studentGrades.remove("Charlie");
        System.out.println("After removing Charlie: " + studentGrades);
    }

    public static void linkedHashMapDemo() {
        System.out.println("\n=== LinkedHashMap (Insertion Order) ===");

        Map<String, String> capitals = new LinkedHashMap<>();
        capitals.put("USA", "Washington DC");
        capitals.put("UK", "London");
        capitals.put("France", "Paris");
        capitals.put("Germany", "Berlin");

        System.out.println("LinkedHashMap (maintains insertion order):");
        for (Map.Entry<String, String> entry : capitals.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void treeMapDemo() {
        System.out.println("\n=== TreeMap (Sorted Order) ===");

        TreeMap<String, Integer> treeMap = new TreeMap<>();
        treeMap.put("Zebra", 26);
        treeMap.put("Apple", 1);
        treeMap.put("Mango", 13);
        treeMap.put("Banana", 2);

        System.out.println("TreeMap (sorted by key):");
        for (Map.Entry<String, Integer> entry : treeMap.entrySet()) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }

        System.out.println("First key: " + treeMap.firstKey());
        System.out.println("Last key: " + treeMap.lastKey());
    }

    public static void hashtableDemo() {
        System.out.println("\n=== Hashtable (Legacy, Synchronized) ===");

        Hashtable<String, Double> prices = new Hashtable<>();
        prices.put("Laptop", 999.99);
        prices.put("Mouse", 29.99);
        prices.put("Keyboard", 79.99);

        System.out.println("Hashtable: " + prices);
        System.out.println("Thread-safe but slower than HashMap");
        System.out.println("Legacy - use ConcurrentHashMap for modern thread-safe maps");
    }

    public static void mapOperations() {
        System.out.println("\n=== Common Map Operations ===");

        Map<String, Integer> map = new HashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);

        // putIfAbsent - only put if key doesn't exist
        map.putIfAbsent("D", 4);
        map.putIfAbsent("A", 100); // Won't change A
        System.out.println("After putIfAbsent: " + map);

        // getOrDefault
        System.out.println("Get 'E' or default 0: " + map.getOrDefault("E", 0));

        // computeIfAbsent - compute value if key absent
        map.computeIfAbsent("F", k -> k.charAt(0) - 'A' + 1);
        System.out.println("After computeIfAbsent 'F': " + map);

        // computeIfPresent - compute value if key present
        map.computeIfPresent("A", (k, v) -> v * 10);
        System.out.println("After computeIfPresent 'A': " + map);

        // merge - merge values
        map.merge("B", 5, (oldVal, newVal) -> oldVal + newVal);
        System.out.println("After merge 'B' + 5: " + map);
    }

    public static void iteratingMaps() {
        System.out.println("\n=== Iterating Over Maps ===");

        Map<String, Integer> map = new HashMap<>();
        map.put("One", 1);
        map.put("Two", 2);
        map.put("Three", 3);

        // Iterate over entries
        System.out.println("Iterating entries:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println("  " + entry.getKey() + " = " + entry.getValue());
        }

        // Iterate over keys
        System.out.println("Iterating keys:");
        for (String key : map.keySet()) {
            System.out.println("  " + key);
        }

        // Iterate over values
        System.out.println("Iterating values:");
        for (Integer value : map.values()) {
            System.out.println("  " + value);
        }

        // Using forEach (Java 8+)
        System.out.println("Using forEach:");
        map.forEach((key, value) -> System.out.println("  " + key + " -> " + value));
    }

    public static void mapViews() {
        System.out.println("\n=== Map Views ===");

        Map<String, Integer> map = new HashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);

        // Key set view
        Set<String> keys = map.keySet();
        System.out.println("Key set: " + keys);

        // Values collection view
        Collection<Integer> values = map.values();
        System.out.println("Values: " + values);

        // Entry set view
        Set<Map.Entry<String, Integer>> entries = map.entrySet();
        System.out.println("Entry set:");
        for (Map.Entry<String, Integer> entry : entries) {
            System.out.println("  " + entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void performanceComparison() {
        System.out.println("\n=== Performance Comparison ===");
        System.out.println("HashMap:");
        System.out.println("  - O(1) operations");
        System.out.println("  - No ordering guarantee");
        System.out.println("  - Most commonly used");

        System.out.println("\nLinkedHashMap:");
        System.out.println("  - O(1) operations");
        System.out.println("  - Maintains insertion order");
        System.out.println("  - Slightly slower than HashMap");

        System.out.println("\nTreeMap:");
        System.out.println("  - O(log n) operations");
        System.out.println("  - Sorted order");
        System.out.println("  - Use for sorted keys");

        System.out.println("\nHashtable:");
        System.out.println("  - O(1) operations");
        System.out.println("  - Synchronized (thread-safe)");
        System.out.println("  - Legacy, use ConcurrentHashMap");
    }

    public static void main(String[] args) {
        hashMapDemo();
        linkedHashMapDemo();
        treeMapDemo();
        hashtableDemo();
        mapOperations();
        iteratingMaps();
        mapViews();
        performanceComparison();
    }
}