package com.training.java17;

/**
 * Pattern Matching - instanceof improvements
 */
public class PatternMatching {

    public static void main(String[] args) {
        System.out.println("=== Pattern Matching (Java 16+) ===\n");
        
        Object obj = "Hello Pattern";
        
        // Traditional instanceof
        System.out.println("Traditional:");
        if (obj instanceof String) {
            String str = (String) obj;
            System.out.println("String: " + str);
        }
        
        // Pattern matching with instanceof
        System.out.println("\nPattern Matching:");
        if (obj instanceof String str) {
            System.out.println("String: " + str);
        }
        
        // Pattern matching with numbers
        Object[] objects = {"text", 42, 3.14, true};
        
        System.out.println("\nPattern matching loop:");
        for (Object o : objects) {
            String result = switch (o) {
                case String s -> "String: " + s;
                case Integer i -> "Integer: " + i;
                case Double d -> "Double: " + d;
                case Boolean b -> "Boolean: " + b;
                default -> "Unknown";
            };
            System.out.println(result);
        }
    }
}
