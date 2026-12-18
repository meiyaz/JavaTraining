package com.training.collections;

import java.util.*;
import java.util.stream.*;

/**
 * Stream Collectors Operations
 *
 * Topics:
 * 1. toList(), toSet(), toMap() - Basic collectors
 * 2. joining() - String concatenation
 * 3. averagingInt/Long/Double() - Averages
 * 4. summingInt/Long/Double() - Sums
 * 5. summarizingInt/Long/Double() - Statistics
 * 6. counting() - Count elements
 * 7. maxBy(), minBy() - Maximum/Minimum
 * 8. groupingBy() - Group elements
 * 9. partitioningBy() - Partition into true/false
 */
public class CollectorsOps {

    static class Employee {
        String name;
        String department;
        double salary;
        int age;

        Employee(String name, String department, double salary, int age) {
            this.name = name;
            this.department = department;
            this.salary = salary;
            this.age = age;
        }

        @Override
        public String toString() {
            return name + " (" + department + ", $" + salary + ")";
        }
    }

    public static void basicCollectors() {
        System.out.println("=== Basic Collectors ===");

        List<String> words = Arrays.asList("apple", "banana", "cherry", "date", "elderberry");

        // toList()
        List<String> upperCaseWords = words.stream()
            .map(String::toUpperCase)
            .collect(Collectors.toList());
        System.out.println("toList(): " + upperCaseWords);

        // toSet()
        Set<String> uniqueWords = words.stream()
            .collect(Collectors.toSet());
        System.out.println("toSet(): " + uniqueWords);

        // toCollection() - specify collection type
        LinkedList<String> linkedList = words.stream()
            .collect(Collectors.toCollection(LinkedList::new));
        System.out.println("toCollection(LinkedList): " + linkedList);
    }

    public static void stringCollectors() {
        System.out.println("=== String Collectors ===");

        List<String> words = Arrays.asList("Java", "is", "awesome");

        // joining()
        String sentence = words.stream()
            .collect(Collectors.joining());
        System.out.println("joining(): '" + sentence + "'");

        // joining(delimiter)
        String commaSeparated = words.stream()
            .collect(Collectors.joining(", "));
        System.out.println("joining(', '): '" + commaSeparated + "'");

        // joining(delimiter, prefix, suffix)
        String quoted = words.stream()
            .collect(Collectors.joining(" ", "\"", "\""));
        System.out.println("joining(' ', '\"', '\"'): " + quoted);
    }

    public static void numericCollectors() {
        System.out.println("=== Numeric Collectors ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // averagingInt()
        double average = numbers.stream()
            .collect(Collectors.averagingInt(Integer::intValue));
        System.out.println("averagingInt(): " + average);

        // summingInt()
        int sum = numbers.stream()
            .collect(Collectors.summingInt(Integer::intValue));
        System.out.println("summingInt(): " + sum);

        // summarizingInt()
        IntSummaryStatistics stats = numbers.stream()
            .collect(Collectors.summarizingInt(Integer::intValue));
        System.out.println("summarizingInt():");
        System.out.println("  Count: " + stats.getCount());
        System.out.println("  Sum: " + stats.getSum());
        System.out.println("  Min: " + stats.getMin());
        System.out.println("  Max: " + stats.getMax());
        System.out.println("  Average: " + stats.getAverage());
    }

    public static void countingAndExtremes() {
        System.out.println("=== Counting and Extremes ===");

        List<String> words = Arrays.asList("apple", "banana", "cherry", "date");

        // counting()
        long count = words.stream()
            .collect(Collectors.counting());
        System.out.println("counting(): " + count);

        // maxBy()
        Optional<String> longest = words.stream()
            .collect(Collectors.maxBy(Comparator.comparingInt(String::length)));
        System.out.println("maxBy(length): " + longest.orElse("None"));

        // minBy()
        Optional<String> shortest = words.stream()
            .collect(Collectors.minBy(Comparator.comparingInt(String::length)));
        System.out.println("minBy(length): " + shortest.orElse("None"));
    }

    public static void groupingByDemo() {
        System.out.println("=== groupingBy() ===");

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "Engineering", 75000, 25),
            new Employee("Bob", "Engineering", 80000, 30),
            new Employee("Charlie", "HR", 65000, 28),
            new Employee("David", "Engineering", 90000, 35),
            new Employee("Eve", "HR", 70000, 32)
        );

        // Group by department
        Map<String, List<Employee>> byDepartment = employees.stream()
            .collect(Collectors.groupingBy(emp -> emp.department));

        System.out.println("Grouped by department:");
        byDepartment.forEach((dept, emps) -> {
            System.out.println("  " + dept + ": " + emps.size() + " employees");
            emps.forEach(emp -> System.out.println("    " + emp));
        });

        // Group by department and count
        Map<String, Long> countByDepartment = employees.stream()
            .collect(Collectors.groupingBy(emp -> emp.department, Collectors.counting()));

        System.out.println("\nEmployee count by department:");
        countByDepartment.forEach((dept, count) -> {
            System.out.println("  " + dept + ": " + count + " employees");
        });
    }

    public static void partitioningByDemo() {
        System.out.println("=== partitioningBy() ===");

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "Engineering", 75000, 25),
            new Employee("Bob", "Engineering", 80000, 30),
            new Employee("Charlie", "HR", 65000, 28),
            new Employee("David", "Engineering", 90000, 35),
            new Employee("Eve", "HR", 70000, 32)
        );

        // Partition by salary > 70000
        Map<Boolean, List<Employee>> partitioned = employees.stream()
            .collect(Collectors.partitioningBy(emp -> emp.salary > 70000));

        System.out.println("Partitioned by salary > 70000:");
        partitioned.forEach((highSalary, emps) -> {
            String category = highSalary ? "High Salary" : "Regular Salary";
            System.out.println("  " + category + ": " + emps.size() + " employees");
            emps.forEach(emp -> System.out.println("    " + emp));
        });
    }

    public static void advancedGrouping() {
        System.out.println("=== Advanced Grouping ===");

        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "Engineering", 75000, 25),
            new Employee("Bob", "Engineering", 80000, 30),
            new Employee("Charlie", "HR", 65000, 28),
            new Employee("David", "Engineering", 90000, 35),
            new Employee("Eve", "HR", 70000, 32)
        );

        // Group by department, then by age range
        Map<String, Map<String, List<Employee>>> nestedGrouping = employees.stream()
            .collect(Collectors.groupingBy(
                emp -> emp.department,
                Collectors.groupingBy(emp -> emp.age < 30 ? "Young" : "Experienced")
            ));

        System.out.println("Nested grouping (department -> age group):");
        nestedGrouping.forEach((dept, ageGroups) -> {
            System.out.println("  " + dept + ":");
            ageGroups.forEach((ageGroup, emps) -> {
                System.out.println("    " + ageGroup + ": " + emps);
            });
        });
    }

    public static void customCollectorDemo() {
        System.out.println("=== Custom Collector ===");

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        // Custom collector to calculate product
        long product = numbers.stream()
            .collect(Collectors.reducing(1L, Integer::longValue, (a, b) -> a * b));

        System.out.println("Product of numbers: " + product);

        // Custom collector for string concatenation with custom logic
        String customJoin = numbers.stream()
            .map(String::valueOf)
            .collect(Collectors.reducing("", (a, b) -> a + (a.isEmpty() ? "" : "-") + b));

        System.out.println("Custom join: " + customJoin);
    }

    public static void collectorCharacteristics() {
        System.out.println("=== Collector Characteristics ===");

        System.out.println("Collector characteristics:");
        System.out.println("CONCURRENT - Can be used with parallel streams");
        System.out.println("UNORDERED - Order doesn't matter");
        System.out.println("IDENTITY_FINISH - Finisher function is identity");

        // Example: toList() characteristics
        Collector<String, ?, List<String>> toList = Collectors.toList();
        Set<Collector.Characteristics> characteristics = toList.characteristics();

        System.out.println("\ntoList() characteristics: " + characteristics);
    }

    public static void main(String[] args) {
        basicCollectors();
        stringCollectors();
        numericCollectors();
        countingAndExtremes();
        groupingByDemo();
        partitioningByDemo();
        advancedGrouping();
        customCollectorDemo();
        collectorCharacteristics();
    }
}