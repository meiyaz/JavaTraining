package com.training.collections.streams.basics;

/**
 * Stream Operations - Filtering, Mapping, Reducing
 * Intermediate vs Terminal operations
 */
public class StreamOperations {

    public static void demonstrateFiltering() {
        System.out.println("=== Stream Filtering ===");

        java.util.List<String> fruits = java.util.Arrays.asList(
            "Apple", "Banana", "Cherry", "Date", "Elderberry", "Fig", "Grape"
        );

        // Filter strings starting with 'A' or 'B'
        java.util.List<String> filtered = fruits.stream()
            .filter(fruit -> fruit.startsWith("A") || fruit.startsWith("B"))
            .collect(java.util.stream.Collectors.toList());

        System.out.println("Original: " + fruits);
        System.out.println("Filtered (A/B): " + filtered);

        // Filter by length
        java.util.List<String> longFruits = fruits.stream()
            .filter(fruit -> fruit.length() > 5)
            .collect(java.util.stream.Collectors.toList());

        System.out.println("Long fruits (>5 chars): " + longFruits);
    }

    public static void demonstrateMapping() {
        System.out.println("\n=== Stream Mapping ===");

        java.util.List<String> words = java.util.Arrays.asList(
            "hello", "world", "java", "streams", "powerful"
        );

        // Map to uppercase
        java.util.List<String> upperCase = words.stream()
            .map(String::toUpperCase)
            .collect(java.util.stream.Collectors.toList());

        System.out.println("Original: " + words);
        System.out.println("Uppercase: " + upperCase);

        // Map to lengths
        java.util.List<Integer> lengths = words.stream()
            .map(String::length)
            .collect(java.util.stream.Collectors.toList());

        System.out.println("Lengths: " + lengths);

        // Map to first character
        java.util.List<Character> firstChars = words.stream()
            .map(word -> word.charAt(0))
            .collect(java.util.stream.Collectors.toList());

        System.out.println("First chars: " + firstChars);
    }

    public static void demonstrateFlatMap() {
        System.out.println("\n=== Stream FlatMap ===");

        java.util.List<java.util.List<String>> nestedList = java.util.Arrays.asList(
            java.util.Arrays.asList("A", "B"),
            java.util.Arrays.asList("C", "D", "E"),
            java.util.Arrays.asList("F")
        );

        System.out.println("Nested list: " + nestedList);

        // Flatten nested lists
        java.util.List<String> flattened = nestedList.stream()
            .flatMap(java.util.List::stream)
            .collect(java.util.stream.Collectors.toList());

        System.out.println("Flattened: " + flattened);

        // Split sentences into words
        java.util.List<String> sentences = java.util.Arrays.asList(
            "Hello world", "Java streams", "Are powerful"
        );

        java.util.List<String> words = sentences.stream()
            .flatMap(sentence -> java.util.Arrays.stream(sentence.split(" ")))
            .collect(java.util.stream.Collectors.toList());

        System.out.println("Sentences: " + sentences);
        System.out.println("Words: " + words);
    }

    public static void demonstrateReducing() {
        System.out.println("\n=== Stream Reducing ===");

        java.util.List<Integer> numbers = java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Sum using reduce
        int sum = numbers.stream()
            .reduce(0, Integer::sum);
        System.out.println("Sum: " + sum);

        // Product
        int product = numbers.stream()
            .reduce(1, (a, b) -> a * b);
        System.out.println("Product: " + product);

        // Maximum
        java.util.Optional<Integer> max = numbers.stream()
            .reduce(Integer::max);
        max.ifPresent(value -> System.out.println("Max: " + value));

        // Concatenate strings
        java.util.List<String> strings = java.util.Arrays.asList("Java", " ", "Streams", " ", "API");
        String concatenated = strings.stream()
            .reduce("", String::concat);
        System.out.println("Concatenated: '" + concatenated + "'");
    }

    public static void demonstrateCollecting() {
        System.out.println("\n=== Stream Collecting ===");

        java.util.List<String> fruits = java.util.Arrays.asList(
            "Apple", "Banana", "Cherry", "Date", "Elderberry"
        );

        // Collect to different data structures
        java.util.Set<String> fruitSet = fruits.stream()
            .collect(java.util.stream.Collectors.toSet());
        System.out.println("As Set: " + fruitSet);

        // Group by length
        java.util.Map<Integer, java.util.List<String>> byLength = fruits.stream()
            .collect(java.util.stream.Collectors.groupingBy(String::length));
        System.out.println("Grouped by length: " + byLength);

        // Join strings
        String joined = fruits.stream()
            .collect(java.util.stream.Collectors.joining(", "));
        System.out.println("Joined: " + joined);

        // Statistics
        java.util.IntSummaryStatistics stats = fruits.stream()
            .collect(java.util.stream.Collectors.summarizingInt(String::length));
        System.out.println("Length statistics: " + stats);
    }

    public static void demonstrateParallelStreams() {
        System.out.println("\n=== Parallel Streams ===");

        java.util.List<Integer> numbers = java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Sequential processing
        long startTime = System.nanoTime();
        int sequentialSum = numbers.stream()
            .map(n -> {
                try { Thread.sleep(1); } catch (InterruptedException e) {}
                return n * 2;
            })
            .reduce(0, Integer::sum);
        long sequentialTime = System.nanoTime() - startTime;

        // Parallel processing
        startTime = System.nanoTime();
        int parallelSum = numbers.parallelStream()
            .map(n -> {
                try { Thread.sleep(1); } catch (InterruptedException e) {}
                return n * 2;
            })
            .reduce(0, Integer::sum);
        long parallelTime = System.nanoTime() - startTime;

        System.out.println("Sequential sum: " + sequentialSum + " (Time: " + (sequentialTime/1000000) + " ms)");
        System.out.println("Parallel sum: " + parallelSum + " (Time: " + (parallelTime/1000000) + " ms)");
    }

    public static void main(String[] args) {
        demonstrateFiltering();
        demonstrateMapping();
        demonstrateFlatMap();
        demonstrateReducing();
        demonstrateCollecting();
        demonstrateParallelStreams();

        System.out.println("\n=== Stream Pipeline ===");
        System.out.println("1. Source (collection, array, generator)");
        System.out.println("2. Intermediate operations (filter, map, flatMap, sorted, distinct)");
        System.out.println("3. Terminal operation (collect, reduce, forEach, count, findFirst)");
        System.out.println("4. Lazy evaluation - operations only execute when terminal operation called");
    }
}
