package com.training.collections.streams.collectors;

/**
 * Advanced Stream Collectors and Operations
 * Custom collectors, partitioning, and complex transformations
 */
public class AdvancedStreamCollectors {

    static class Person {
        String name;
        int age;
        String department;
        double salary;

        Person(String name, int age, String department, double salary) {
            this.name = name;
            this.age = age;
            this.department = department;
            this.salary = salary;
        }

        @Override
        public String toString() {
            return name + "(" + age + "," + department + ",$" + salary + ")";
        }
    }

    public static void demonstrateGrouping() {
        System.out.println("=== Advanced Grouping ===");

        java.util.List<Person> people = java.util.Arrays.asList(
            new Person("Alice", 25, "Engineering", 75000),
            new Person("Bob", 30, "Engineering", 80000),
            new Person("Charlie", 28, "HR", 65000),
            new Person("David", 35, "Engineering", 90000),
            new Person("Eve", 32, "HR", 70000)
        );

        // Group by department
        java.util.Map<String, java.util.List<Person>> byDepartment = people.stream()
            .collect(java.util.stream.Collectors.groupingBy(p -> p.department));

        System.out.println("Grouped by department:");
        byDepartment.forEach((dept, persons) -> {
            System.out.println("  " + dept + ": " + persons);
        });

        // Group by department and count
        java.util.Map<String, Long> countByDepartment = people.stream()
            .collect(java.util.stream.Collectors.groupingBy(p -> p.department,
                    java.util.stream.Collectors.counting()));

        System.out.println("\nCount by department: " + countByDepartment);

        // Group by department and get average salary
        java.util.Map<String, Double> avgSalaryByDept = people.stream()
            .collect(java.util.stream.Collectors.groupingBy(p -> p.department,
                    java.util.stream.Collectors.averagingDouble(p -> p.salary)));

        System.out.println("Average salary by department: " + avgSalaryByDept);
    }

    public static void demonstratePartitioning() {
        System.out.println("\n=== Partitioning ===");

        java.util.List<Integer> numbers = java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Partition into even and odd
        java.util.Map<Boolean, java.util.List<Integer>> partitioned = numbers.stream()
            .collect(java.util.stream.Collectors.partitioningBy(n -> n % 2 == 0));

        System.out.println("Even numbers: " + partitioned.get(true));
        System.out.println("Odd numbers: " + partitioned.get(false));

        // Partition and collect statistics
        java.util.Map<Boolean, java.util.IntSummaryStatistics> statsByParity = numbers.stream()
            .collect(java.util.stream.Collectors.partitioningBy(n -> n % 2 == 0,
                    java.util.stream.Collectors.summarizingInt(Integer::intValue)));

        System.out.println("Even stats: " + statsByParity.get(true));
        System.out.println("Odd stats: " + statsByParity.get(false));
    }

    public static void demonstrateCustomCollector() {
        System.out.println("\n=== Custom Collector ===");

        java.util.List<String> words = java.util.Arrays.asList(
            "hello", "world", "java", "streams", "are", "powerful"
        );

        // Custom collector to create a comma-separated string
        String result = words.stream()
            .collect(java.util.stream.Collector.of(
                StringBuilder::new,                          // Supplier
                (sb, str) -> {                               // Accumulator
                    if (sb.length() > 0) sb.append(", ");
                    sb.append(str);
                },
                StringBuilder::append,                       // Combiner
                StringBuilder::toString                      // Finisher
            ));

        System.out.println("Custom collected result: " + result);
    }

    public static void demonstrateTeeingCollector() {
        System.out.println("\n=== Teeing Collector (Java 12+) ===");

        java.util.List<Integer> numbers = java.util.Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Calculate sum and count in single pass
        java.util.Map<String, Number> result = numbers.stream()
            .collect(java.util.stream.Collectors.teeing(
                java.util.stream.Collectors.summingInt(Integer::intValue),  // First collector
                java.util.stream.Collectors.counting(),                     // Second collector
                (sum, count) -> {                                           // Merger function
                    java.util.Map<String, Number> map = new java.util.HashMap<>();
                    map.put("sum", sum);
                    map.put("count", count.intValue());
                    map.put("average", sum / count.intValue());
                    return map;
                }
            ));

        System.out.println("Teeing result: " + result);
    }

    public static void demonstrateOptionalOperations() {
        System.out.println("\n=== Optional Stream Operations ===");

        java.util.List<String> names = java.util.Arrays.asList("Alice", "Bob", null, "Charlie", null, "David");

        // Filter out nulls and find first
        java.util.Optional<String> firstNonNull = names.stream()
            .filter(java.util.Objects::nonNull)
            .findFirst();

        System.out.println("First non-null name: " + firstNonNull.orElse("None found"));

        // Find any element matching condition
        java.util.Optional<String> anyLongName = names.stream()
            .filter(java.util.Objects::nonNull)
            .filter(name -> name.length() > 4)
            .findAny();

        System.out.println("Any long name: " + anyLongName.orElse("None found"));

        // Check if any/all/none match
        boolean anyEmpty = names.stream()
            .anyMatch(name -> name != null && name.isEmpty());
        boolean allNonNull = names.stream()
            .allMatch(java.util.Objects::nonNull);
        boolean noneStartWithZ = names.stream()
            .filter(java.util.Objects::nonNull)
            .noneMatch(name -> name.startsWith("Z"));

        System.out.println("Any empty names: " + anyEmpty);
        System.out.println("All names non-null: " + allNonNull);
        System.out.println("No names start with Z: " + noneStartWithZ);
    }

    public static void demonstrateInfiniteStreams() {
        System.out.println("\n=== Infinite Streams ===");

        // Generate infinite stream of random numbers
        java.util.stream.Stream<Double> randoms = java.util.stream.Stream.generate(Math::random);

        // Take first 5 random numbers
        java.util.List<Double> firstFive = randoms
            .limit(5)
            .collect(java.util.stream.Collectors.toList());

        System.out.println("First 5 random numbers: " + firstFive);

        // Generate Fibonacci sequence
        java.util.stream.Stream.iterate(new int[]{0, 1},
            fib -> new int[]{fib[1], fib[0] + fib[1]})
            .limit(10)
            .map(fib -> fib[0])
            .forEach(num -> System.out.print(num + " "));

        System.out.println();
    }

    public static void main(String[] args) {
        demonstrateGrouping();
        demonstratePartitioning();
        demonstrateCustomCollector();
        demonstrateTeeingCollector();
        demonstrateOptionalOperations();
        demonstrateInfiniteStreams();

        System.out.println("\n=== Advanced Collectors Summary ===");
        System.out.println("• groupingBy(): Group elements by classifier");
        System.out.println("• partitioningBy(): Split into two groups (true/false)");
        System.out.println("• teeing(): Combine results from two collectors");
        System.out.println("• Custom collectors: Full control over collection process");
        System.out.println("• Optional operations: findFirst, findAny, anyMatch, allMatch, noneMatch");
    }
}
