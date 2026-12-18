package com.training.collections.streams.interview;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class OptionalPatterns {

    public static void basicOptionalDemo() {
        System.out.println("=== Basic Optional ===");

        Optional<String> value = Optional.of("java");
        System.out.println("Uppercase: " + value.map(String::toUpperCase).orElse("EMPTY"));
    }

    public static void streamAndOptionalDemo() {
        System.out.println("\n=== Stream + Optional ===");

        List<String> names = Arrays.asList("Asha", "Ravi", "Meena");
        String result = names.stream()
            .filter(name -> name.startsWith("R"))
            .findFirst()
            .orElse("No match");

        System.out.println("First name starting with R: " + result);
    }

    public static void orElseVsOrElseGetDemo() {
        System.out.println("\n=== orElse vs orElseGet ===");

        Optional<String> value = Optional.of("available");
        System.out.println("orElse: " + value.orElse("default"));
        System.out.println("orElseGet: " + value.orElseGet(() -> "generated"));
    }

    public static void main(String[] args) {
        basicOptionalDemo();
        streamAndOptionalDemo();
        orElseVsOrElseGetDemo();
    }
}
