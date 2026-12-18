package com.training.collections;

import java.util.*;

/**
 * List Interface and Implementations
 *
 * Topics:
 * 1. ArrayList - dynamic array
 * 2. LinkedList - doubly linked list
 * 3. Vector - synchronized ArrayList
 * 4. Common methods: add, remove, get, size, iterate
 */
public class ListOps {

    public static void arrayListDemo() {
        System.out.println("=== ArrayList ===");

        List<String> fruits = new ArrayList<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Date");

        System.out.println("ArrayList: " + fruits);
        System.out.println("Size: " + fruits.size());
        System.out.println("Get element at index 1: " + fruits.get(1));

        // Remove element
        fruits.remove("Banana");
        System.out.println("After removing Banana: " + fruits);
    }

    public static void linkedListDemo() {
        System.out.println("\n=== LinkedList ===");

        LinkedList<String> animals = new LinkedList<>();
        animals.add("Dog");
        animals.add("Cat");
        animals.add("Horse");

        System.out.println("LinkedList: " + animals);
        System.out.println("First element: " + animals.getFirst());
        System.out.println("Last element: " + animals.getLast());

        // LinkedList specific operations
        animals.addFirst("Bird");
        animals.addLast("Fish");
        System.out.println("After adding first/last: " + animals);

        animals.removeFirst();
        animals.removeLast();
        System.out.println("After removing first/last: " + animals);
    }

    public static void vectorDemo() {
        System.out.println("\n=== Vector (Legacy) ===");

        Vector<String> vector = new Vector<>();
        vector.add("Java");
        vector.add("Python");
        vector.add("C++");

        System.out.println("Vector: " + vector);
        System.out.println("Capacity: " + vector.capacity());
        System.out.println("Size: " + vector.size());

        // Vector is synchronized (thread-safe)
        System.out.println("Vector is synchronized (thread-safe)");
    }

    public static void listOperations() {
        System.out.println("\n=== Common List Operations ===");

        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        // Add elements
        numbers.add(6);
        numbers.add(0, 0); // Insert at index
        System.out.println("After adding: " + numbers);

        // Remove elements
        numbers.remove(0); // Remove by index
        numbers.remove(Integer.valueOf(3)); // Remove by value
        System.out.println("After removing: " + numbers);

        // Update elements
        numbers.set(0, 10);
        System.out.println("After setting index 0 to 10: " + numbers);

        // Search
        System.out.println("Index of 4: " + numbers.indexOf(4));
        System.out.println("Contains 5: " + numbers.contains(5));

        // SubList
        List<Integer> subList = numbers.subList(1, 4);
        System.out.println("SubList (1-4): " + subList);
    }

    public static void iterationMethods() {
        System.out.println("\n=== Iteration Methods ===");

        List<String> colors = Arrays.asList("Red", "Green", "Blue", "Yellow");

        // Traditional for loop
        System.out.println("Traditional for loop:");
        for (int i = 0; i < colors.size(); i++) {
            System.out.println("  " + colors.get(i));
        }

        // Enhanced for loop
        System.out.println("Enhanced for loop:");
        for (String color : colors) {
            System.out.println("  " + color);
        }

        // Iterator
        System.out.println("Iterator:");
        Iterator<String> iterator = colors.iterator();
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }

        // ListIterator (bidirectional)
        System.out.println("ListIterator (backward):");
        ListIterator<String> listIterator = colors.listIterator(colors.size());
        while (listIterator.hasPrevious()) {
            System.out.println("  " + listIterator.previous());
        }
    }

    public static void performanceComparison() {
        System.out.println("\n=== Performance Comparison ===");
        System.out.println("ArrayList:");
        System.out.println("  - Fast random access O(1)");
        System.out.println("  - Slow insertions/deletions in middle O(n)");
        System.out.println("  - Good for read-heavy operations");

        System.out.println("\nLinkedList:");
        System.out.println("  - Fast insertions/deletions O(1)");
        System.out.println("  - Slow random access O(n)");
        System.out.println("  - Good for frequent modifications");

        System.out.println("\nVector:");
        System.out.println("  - Synchronized (thread-safe)");
        System.out.println("  - Slower than ArrayList");
        System.out.println("  - Legacy, use ArrayList with Collections.synchronizedList() instead");
    }

    public static void main(String[] args) {
        arrayListDemo();
        linkedListDemo();
        vectorDemo();
        listOperations();
        iterationMethods();
        performanceComparison();
    }
}