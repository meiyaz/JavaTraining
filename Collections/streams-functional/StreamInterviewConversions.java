package com.training.collections.streams.interview;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class StreamInterviewConversions {

    public static void maxMinDemo() {
        int[] numbers = {7, 2, 14, 5, 14, 9, 1};
        int max = Arrays.stream(numbers).max().orElseThrow();
        int min = Arrays.stream(numbers).min().orElseThrow();

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }

    public static void secondLargestDemo() {
        int[] numbers = {7, 2, 14, 5, 14, 9, 1};
        int secondLargest = Arrays.stream(numbers)
            .distinct()
            .boxed()
            .sorted(Comparator.reverseOrder())
            .skip(1)
            .findFirst()
            .orElseThrow();

        System.out.println("Second largest: " + secondLargest);
    }

    public static void duplicatesDemo() {
        List<String> names = Arrays.asList("Asha", "Ravi", "Asha", "Meena", "Ravi", "Kiran");
        List<String> duplicates = names.stream()
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
            .entrySet()
            .stream()
            .filter(entry -> entry.getValue() > 1)
            .map(Map.Entry::getKey)
            .sorted()
            .toList();

        System.out.println("Duplicates: " + duplicates);
    }

    public static void frequencyMapDemo() {
        String input = "stream";
        Map<Character, Long> frequencies = input.chars()
            .mapToObj(ch -> (char) ch)
            .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("Character frequency: " + frequencies);
    }

    public static void groupingDemo() {
        List<String> words = Arrays.asList("java", "js", "spring", "go", "streams");
        Map<Integer, List<String>> byLength = words.stream()
            .collect(Collectors.groupingBy(String::length));

        System.out.println("Grouped by length: " + byLength);
    }

    public static void main(String[] args) {
        maxMinDemo();
        secondLargestDemo();
        duplicatesDemo();
        frequencyMapDemo();
        groupingDemo();
    }
}
