package com.training.basics;

/**
 * Final Keyword - Constants, Immutability
 */
public class Finals {
    
    // Final variable - constant value
    public static final double PI = 3.14159;
    public static final String APP_NAME = "Java Training";
    
    // Final instance variable
    private final int maxSize;
    
    public Finals(int maxSize) {
        this.maxSize = maxSize;  // Can be set once in constructor
    }
    
    // Final method - cannot be overridden
    public final void displayConfig() {
        System.out.println("Max Size: " + maxSize);
    }
    
    public static void main(String[] args) {
        System.out.println("=== Final Keyword ===\n");
        
        // Access final constants
        System.out.println("PI: " + Finals.PI);
        System.out.println("APP: " + Finals.APP_NAME);
        
        // PI = 3.14;  // Error: cannot assign to final variable
        
        Finals obj = new Finals(100);
        obj.displayConfig();
        // obj.maxSize = 200;  // Error: cannot assign to final variable
        
        System.out.println("\nFinal prevents:");
        System.out.println("- Reassignment of variables");
        System.out.println("- Overriding of methods");
        System.out.println("- Extending of classes");
    }
}

// Final class - cannot be extended
final class ImmutableClass {
    private final String value;
    
    public ImmutableClass(String value) {
        this.value = value;
    }
    
    public String getValue() {
        return value;
    }
}

// class ExtendImmutable extends ImmutableClass {}  // Error: cannot extend final class

