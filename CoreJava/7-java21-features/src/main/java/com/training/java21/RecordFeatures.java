package com.training.java21;

/**
 * Records - Immutable data carriers
 */
public record Person(String name, int age) {
    // Compact constructor for validation
    public Person {
        if (age < 0) throw new IllegalArgumentException("Age cannot be negative");
    }
}

record Point(int x, int y) {
    public double distance() {
        return Math.sqrt(x * x + y * y);
    }
}

public class RecordFeatures {

    public static void main(String[] args) {
        System.out.println("=== Records (Java 14+, finalized in 17) ===\n");
        
        Person person = new Person("Alice", 30);
        System.out.println("Name: " + person.name());
        System.out.println("Age: " + person.age());
        System.out.println(person);
        
        Point p1 = new Point(3, 4);
        System.out.println("\nPoint: " + p1);
        System.out.println("Distance from origin: " + p1.distance());
        
        System.out.println("\nRecord benefits:");
        System.out.println("- Auto equals() and hashCode()");
        System.out.println("- Auto toString()");
        System.out.println("- Less boilerplate");
        System.out.println("- Immutable by design");
    }
}
