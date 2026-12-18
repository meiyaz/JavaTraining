package com.training.collections;

import java.util.*;

/**
 * Iterator and Iterable Interface
 *
 * Topics:
 * 1. Iterable interface - for-each loop support
 * 2. Iterator interface - safe iteration and removal
 * 3. ListIterator - bidirectional iteration for lists
 * 4. Fail-fast iterators and ConcurrentModificationException
 * 5. Custom iterator implementation
 * 6. Iterator vs for-each loop
 */
public class IteratorOps {

    public static void basicIteratorDemo() {
        System.out.println("=== Basic Iterator Usage ===");

        List<String> fruits = new ArrayList<>(Arrays.asList("Apple", "Banana", "Cherry", "Date"));
        System.out.println("List: " + fruits);

        System.out.println("Using Iterator:");
        Iterator<String> iterator = fruits.iterator();
        while (iterator.hasNext()) {
            System.out.println("  " + iterator.next());
        }

        System.out.println("Using enhanced for loop (implements Iterable):");
        for (String fruit : fruits) {
            System.out.println("  " + fruit);
        }
    }

    public static void iteratorVsForLoop() {
        System.out.println("\n=== Iterator vs For Loop ===");

        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

        System.out.println("Original list: " + numbers);

        // Traditional for loop - elements are accessed by index
        System.out.println("Traditional for loop (index-based):");
        for (int i = 0; i < numbers.size(); i++) {
            System.out.println("  Index " + i + ": " + numbers.get(i));
        }

        // Enhanced for loop - uses Iterator internally
        System.out.println("Enhanced for loop (Iterator):");
        for (Integer num : numbers) {
            System.out.println("  Value: " + num);
        }

        // Iterator explicitly
        System.out.println("Iterator (explicit):");
        for (Iterator<Integer> iter = numbers.iterator(); iter.hasNext(); ) {
            System.out.println("  Value: " + iter.next());
        }
    }

    public static void iteratorRemovalDemo() {
        System.out.println("\n=== Safe Removal Using Iterator ===");

        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));
        System.out.println("Original: " + numbers);

        // Correct way - using Iterator.remove()
        System.out.println("Remove even numbers using Iterator:");
        Iterator<Integer> iterator = numbers.iterator();
        while (iterator.hasNext()) {
            Integer num = iterator.next();
            if (num % 2 == 0) {
                iterator.remove();
            }
        }
        System.out.println("After removing evens: " + numbers);

        // Incorrect way would cause ConcurrentModificationException
        List<Integer> numbers2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        System.out.println("\nIncorrect approach (using list.remove() in for-each):");
        System.out.println("This would throw ConcurrentModificationException");
    }

    public static void listIteratorDemo() {
        System.out.println("\n=== ListIterator (Bidirectional) ===");

        List<String> colors = new ArrayList<>(Arrays.asList("Red", "Green", "Blue", "Yellow"));
        System.out.println("Original: " + colors);

        System.out.println("Forward iteration:");
        ListIterator<String> forward = colors.listIterator();
        while (forward.hasNext()) {
            System.out.println("  " + forward.next());
        }

        System.out.println("Backward iteration:");
        while (forward.hasPrevious()) {
            System.out.println("  " + forward.previous());
        }
    }

    public static void listIteratorModificationDemo() {
        System.out.println("\n=== ListIterator Modification ===");

        List<String> items = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));
        System.out.println("Original: " + items);

        ListIterator<String> iterator = items.listIterator();

        System.out.println("Adding and removing during iteration:");
        while (iterator.hasNext()) {
            String item = iterator.next();
            if (item.equals("B")) {
                iterator.remove(); // Remove B
            } else if (item.equals("C")) {
                iterator.add("C-inserted"); // Add after C
                iterator.previous(); // Move back to continue iteration
            }
        }
        System.out.println("After modifications: " + items);
    }

    public static void failFastBehavior() {
        System.out.println("\n=== Fail-Fast Iterator Behavior ===");

        List<String> items = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        System.out.println("Original: " + items);

        System.out.println("Attempting to modify list during iteration (using Iterator.remove - safe):");
        Iterator<String> iterator = items.iterator();
        while (iterator.hasNext()) {
            String item = iterator.next();
            if (item.equals("B")) {
                iterator.remove(); // Safe
            }
        }
        System.out.println("Success: " + items);

        System.out.println("\nAttempting to modify list directly (would cause ConcurrentModificationException):");
        items = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
        try {
            for (String item : items) {
                if (item.equals("B")) {
                    items.remove(item); // Unsafe!
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught exception: " + e.getClass().getSimpleName());
        }
    }

    public static void customIterableDemo() {
        System.out.println("\n=== Custom Iterable Implementation ===");

        class CustomList implements Iterable<Integer> {
            private int[] data = {10, 20, 30, 40, 50};

            @Override
            public Iterator<Integer> iterator() {
                return new Iterator<Integer>() {
                    private int index = 0;

                    @Override
                    public boolean hasNext() {
                        return index < data.length;
                    }

                    @Override
                    public Integer next() {
                        return data[index++];
                    }
                };
            }
        }

        CustomList list = new CustomList();
        System.out.println("Iterating custom iterable:");
        for (Integer num : list) {
            System.out.println("  " + num);
        }
    }

    public static void reverseIteratorDemo() {
        System.out.println("\n=== Reverse Iterator using ListIterator ===");

        List<String> animals = new ArrayList<>(Arrays.asList("Dog", "Cat", "Elephant", "Tiger"));
        System.out.println("Original: " + animals);

        System.out.println("Reverse iteration:");
        ListIterator<String> iterator = animals.listIterator(animals.size());
        while (iterator.hasPrevious()) {
            System.out.println("  " + iterator.previous());
        }
    }

    public static void collectionIteratorMethods() {
        System.out.println("\n=== Various Collection Iterator Methods ===");

        List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D", "E"));
        Set<String> set = new HashSet<>(list);

        System.out.println("List: " + list);
        System.out.println("Set: " + set);

        System.out.println("\nIterator methods:");
        System.out.println("list.iterator()");
        System.out.println("list.listIterator()");
        System.out.println("set.iterator()");
        System.out.println("Deque.iterator(), descending Iterator()");
        System.out.println("values().iterator() from Map");
        System.out.println("keySet().iterator() from Map");
        System.out.println("entrySet().iterator() from Map");
    }

    public static void iteratorPatterns() {
        System.out.println("\n=== Common Iterator Patterns ===");

        List<Integer> numbers = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        // Pattern 1: Filter and process
        System.out.println("Pattern 1 - Filter even numbers:");
        Iterator<Integer> iter1 = numbers.iterator();
        while (iter1.hasNext()) {
            int num = iter1.next();
            if (num % 2 == 0) {
                System.out.println("  " + num);
            }
        }

        // Pattern 2: Find and remove
        System.out.println("\nPattern 2 - Find and remove element:");
        List<Integer> items = new ArrayList<>(numbers);
        Iterator<Integer> iter2 = items.iterator();
        while (iter2.hasNext()) {
            if (iter2.next() == 5) {
                iter2.remove();
                System.out.println("  Found and removed 5");
                break;
            }
        }
        System.out.println("  Result: " + items);

        // Pattern 3: Transform (using ListIterator)
        System.out.println("\nPattern 3 - Transform elements:");
        List<Integer> items2 = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));
        ListIterator<Integer> iter3 = items2.listIterator();
        while (iter3.hasNext()) {
            int num = iter3.next();
            iter3.set(num * 2); // Double each element
        }
        System.out.println("  After doubling: " + items2);
    }

    public static void iteratorPerformance() {
        System.out.println("\n=== Iterator Performance Considerations ===");

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();

        // Fill lists
        for (int i = 0; i < 10000; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        System.out.println("ArrayList iterator performance:");
        long start = System.nanoTime();
        int sum1 = 0;
        for (int num : arrayList) {
            sum1 += num;
        }
        long time1 = System.nanoTime() - start;

        System.out.println("LinkedList iterator performance:");
        start = System.nanoTime();
        int sum2 = 0;
        for (int num : linkedList) {
            sum2 += num;
        }
        long time2 = System.nanoTime() - start;

        System.out.println("ArrayList time: " + time1 / 1000000 + "ms");
        System.out.println("LinkedList time: " + time2 / 1000000 + "ms");
        System.out.println("Both sums equal: " + (sum1 == sum2));
    }

    public static void main(String[] args) {
        basicIteratorDemo();
        iteratorVsForLoop();
        iteratorRemovalDemo();
        listIteratorDemo();
        listIteratorModificationDemo();
        failFastBehavior();
        customIterableDemo();
        reverseIteratorDemo();
        collectionIteratorMethods();
        iteratorPatterns();
        iteratorPerformance();
    }
}