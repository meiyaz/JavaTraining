package com.training.basics;

/**
 * Static Keyword & Variables
 */
public class Statics {
    
    // Static variable - shared across all instances
    static int counter = 0;
    static String appName = "MyApp";
    
    // Instance variable - each object has its own
    int id;
    String name;
    
    public Statics(int id, String name) {
        this.id = id;
        this.name = name;
        counter++;  // Increment shared counter
    }
    
    // Static method - accessed without object
    public static void displayAppInfo() {
        System.out.println("App: " + appName);
        System.out.println("Total instances: " + counter);
    }
    
    // Instance method
    public void display() {
        System.out.println("ID: " + id + ", Name: " + name);
    }
    
    // Static block - runs once when class loads
    static {
        System.out.println("Static block executed");
        appName = "Statics App v1.0";
    }
    
    public static void main(String[] args) {
        System.out.println("=== Static Keyword ===\n");
        
        Statics.displayAppInfo();
        System.out.println();
        
        Statics obj1 = new Statics(1, "Alice");
        obj1.display();
        System.out.println("Counter: " + Statics.counter + "\n");
        
        Statics obj2 = new Statics(2, "Bob");
        obj2.display();
        System.out.println("Counter: " + Statics.counter + "\n");
        
        Statics.displayAppInfo();
    }
}

