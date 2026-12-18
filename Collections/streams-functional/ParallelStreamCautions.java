package com.training.collections.streams.interview;

import java.util.Arrays;
import java.util.List;

public class ParallelStreamCautions {

    public static void compareSequentialAndParallel() {
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);

        int sequential = numbers.stream()
            .mapToInt(n -> n * 2)
            .sum();

        int parallel = numbers.parallelStream()
            .mapToInt(n -> n * 2)
            .sum();

        System.out.println("Sequential sum: " + sequential);
        System.out.println("Parallel sum: " + parallel);
    }

    public static void cautionNotes() {
        System.out.println("\n=== Cautions ===");
        System.out.println("Parallel streams help only when work per element is large enough.");
        System.out.println("Avoid shared mutable state inside stream operations.");
        System.out.println("Do not assume ordering unless the operation guarantees it.");
    }

    public static void main(String[] args) {
        compareSequentialAndParallel();
        cautionNotes();
    }
}
