package com.training.java8;

import java.util.*;
import java.util.stream.*;

/**
 * Streams API - Process collections functionally
 */
public class StreamsFeatures {

    public static void main(String[] args) {
        System.out.println("=== Streams API ===\n");
        
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        
        // Filter - keep even numbers
        System.out.println("Even numbers:");
        numbers.stream()
            .filter(n -> n % 2 == 0)
            .forEach(System.out::println);
        
        // Map - square each number
        System.out.println("\nSquares:");
        numbers.stream()
            .map(n -> n * n)
            .forEach(System.out::println);
        
        // Reduce - sum all numbers
        System.out.println("\nSum of numbers: " + 
            numbers.stream()
                .reduce(0, Integer::sum));
        
        // Collect - to list
        System.out.println("\nNumbers > 5:");
        List<Integer> filtered = numbers.stream()
            .filter(n -> n > 5)
            .collect(Collectors.toList());
        System.out.println(filtered);
        
        // Count
        System.out.println("\nCount of even: " + 
            numbers.stream()
                .filter(n -> n % 2 == 0)
                .count());
        
        // FindFirst
        System.out.println("\nFirst even: " + 
            numbers.stream()
                .filter(n -> n % 2 == 0)
                .findFirst()
                .orElse(-1));
        
        // Group by
        List<String> words = Arrays.asList("car", "cat", "dog", "ant", "bear", "camel");
        System.out.println("\nGrouped by length:");
        words.stream()
            .collect(Collectors.groupingBy(String::length))
            .forEach((len, list) -> System.out.println(len + ": " + list));
    }
}
