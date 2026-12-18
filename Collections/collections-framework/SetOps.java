package com.training.collections;

import java.util.*;

/**
 * Set Interface and Implementations
 *
 * Topics:
 * 1. HashSet - hash table implementation
 * 2. LinkedHashSet - maintains insertion order
 * 3. TreeSet - sorted set (Red-Black tree)
 * 4. Set operations: union, intersection, difference
 * 5. Common methods: add, remove, contains, size
 */
public class SetOps {

    public static void hashSetDemo() {
        System.out.println("=== HashSet ===");

        Set<String> fruits = new HashSet<>();
        fruits.add("Apple");
        fruits.add("Banana");
        fruits.add("Cherry");
        fruits.add("Apple"); // Duplicate - won't be added

        System.out.println("HashSet: " + fruits);
        System.out.println("Size: " + fruits.size());
        System.out.println("Contains 'Banana': " + fruits.contains("Banana"));

        // Remove element
        fruits.remove("Cherry");
        System.out.println("After removing Cherry: " + fruits);
    }

    public static void linkedHashSetDemo() {
        System.out.println("\n=== LinkedHashSet (Insertion Order) ===");

        Set<String> colors = new LinkedHashSet<>();
        colors.add("Red");
        colors.add("Green");
        colors.add("Blue");
        colors.add("Red"); // Duplicate - won't be added

        System.out.println("LinkedHashSet (maintains insertion order): " + colors);
    }

    public static void treeSetDemo() {
        System.out.println("\n=== TreeSet (Sorted Order) ===");

        TreeSet<String> names = new TreeSet<>();
        names.add("Zara");
        names.add("Alice");
        names.add("Bob");
        names.add("Charlie");

        System.out.println("TreeSet (sorted): " + names);
        System.out.println("First element: " + names.first());
        System.out.println("Last element: " + names.last());
    }

    public static void setOperations() {
        System.out.println("\n=== Set Operations ===");

        Set<Integer> set1 = new HashSet<>(Arrays.asList(1, 2, 3, 4, 5));
        Set<Integer> set2 = new HashSet<>(Arrays.asList(3, 4, 5, 6, 7));

        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);

        // Union
        Set<Integer> union = new HashSet<>(set1);
        union.addAll(set2);
        System.out.println("Union (set1 ∪ set2): " + union);

        // Intersection
        Set<Integer> intersection = new HashSet<>(set1);
        intersection.retainAll(set2);
        System.out.println("Intersection (set1 ∩ set2): " + intersection);

        // Difference
        Set<Integer> difference = new HashSet<>(set1);
        difference.removeAll(set2);
        System.out.println("Difference (set1 - set2): " + difference);

        // Symmetric difference (elements in either set but not both)
        Set<Integer> symmetricDiff = new HashSet<>(union);
        symmetricDiff.removeAll(intersection);
        System.out.println("Symmetric difference: " + symmetricDiff);
    }

    public static void iteratingSets() {
        System.out.println("\n=== Iterating Over Sets ===");

        Set<String> set = new HashSet<>(Arrays.asList("Apple", "Banana", "Cherry"));

        // Enhanced for loop
        System.out.println("Enhanced for loop:");
        for (String fruit : set) {
            System.out.println("  " + fruit);
        }

        // Iterator
        System.out.println("Iterator:");
        Iterator<String> iterator = set.iterator();
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }

        // forEach (Java 8+)
        System.out.println("forEach:");
        set.forEach(fruit -> System.out.println("  " + fruit));
    }

    public static void setMethods() {
        System.out.println("\n=== Set Methods ===");

        Set<String> set = new HashSet<>();
        set.add("A");
        set.add("B");
        set.add("C");

        System.out.println("Initial set: " + set);

        // addAll
        set.addAll(Arrays.asList("D", "E"));
        System.out.println("After addAll: " + set);

        // removeAll
        set.removeAll(Arrays.asList("A", "C"));
        System.out.println("After removeAll: " + set);

        // retainAll (intersection)
        Set<String> other = new HashSet<>(Arrays.asList("B", "F", "G"));
        set.retainAll(other);
        System.out.println("After retainAll with {'B','F','G'}: " + set);

        // clear
        set.clear();
        System.out.println("After clear: " + set + " (size: " + set.size() + ")");
    }

    public static void performanceComparison() {
        System.out.println("\n=== Performance Comparison ===");
        System.out.println("HashSet:");
        System.out.println("  - O(1) operations");
        System.out.println("  - No ordering guarantee");
        System.out.println("  - Most commonly used");

        System.out.println("\nLinkedHashSet:");
        System.out.println("  - O(1) operations");
        System.out.println("  - Maintains insertion order");
        System.out.println("  - Slightly slower than HashSet");

        System.out.println("\nTreeSet:");
        System.out.println("  - O(log n) operations");
        System.out.println("  - Sorted order");
        System.out.println("  - Use for sorted elements");
    }

    public static void practicalExamples() {
        System.out.println("\n=== Practical Examples ===");

        // Remove duplicates from list
        List<Integer> numbers = Arrays.asList(1, 2, 2, 3, 3, 3, 4, 5, 5);
        Set<Integer> uniqueNumbers = new HashSet<>(numbers);
        System.out.println("Original list: " + numbers);
        System.out.println("Unique numbers: " + uniqueNumbers);

        // Check for duplicates
        boolean hasDuplicates = numbers.size() != uniqueNumbers.size();
        System.out.println("Has duplicates: " + hasDuplicates);

        // Find duplicates
        Set<Integer> duplicates = new HashSet<>();
        Set<Integer> seen = new HashSet<>();
        for (Integer num : numbers) {
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }
        System.out.println("Duplicate values: " + duplicates);
    }

    public static void main(String[] args) {
        hashSetDemo();
        linkedHashSetDemo();
        treeSetDemo();
        setOperations();
        iteratingSets();
        setMethods();
        performanceComparison();
        practicalExamples();
    }
}