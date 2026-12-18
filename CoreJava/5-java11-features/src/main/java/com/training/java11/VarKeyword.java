package com.training.java11;

/**
 * Local Variable Type Inference - var keyword
 */
public class VarKeyword {

    public static void main(String[] args) {
        System.out.println("=== var Keyword (Java 10+) ===\n");
        
        // Traditional
        String name = "Alice";
        System.out.println("Traditional: " + name);
        
        // Using var - type is inferred
        var name2 = "Bob";
        System.out.println("Using var: " + name2);
        
        // Numbers
        var count = 42;  // int
        var price = 19.99;  // double
        var active = true;  // boolean
        
        System.out.println("Count: " + count + " (type: " + 
            ((Object)count).getClass().getSimpleName() + ")");
        System.out.println("Price: " + price + " (type: " + 
            ((Object)price).getClass().getSimpleName() + ")");
        System.out.println("Active: " + active + " (type: " + 
            ((Object)active).getClass().getSimpleName() + ")");
        
        // Collections
        var numbers = java.util.Arrays.asList(1, 2, 3, 4, 5);
        System.out.println("\nNumbers: " + numbers);
        
        // Lambda with var (Java 11)
        // var add = (int a, int b) -> a + b;  // Error: var not allowed with lambda
        
        System.out.println("\nBenefits:");
        System.out.println("- Reduces boilerplate");
        System.out.println("- Improves readability");
        System.out.println("- Type safety maintained");
    }
}
