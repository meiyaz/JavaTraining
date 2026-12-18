package com.training.basics;

// Variables & Data Types
public class Variables {

    // Class variable (static)
    static int totalCount = 0;

    // Instance variable
    int age;
    double salary;
    boolean isActive;
    char grade;

    public Variables() {
        // Local variables are declared within methods
        int localVar = 10;
        System.out.println("Local Variable: " + localVar);
    }

    public static void demonstrateTypes() {
        // Primitive Types
        byte byteVar = 127;           // 8-bit
        short shortVar = 32767;       // 16-bit
        int intVar = 2147483647;      // 32-bit
        long longVar = 9223372036854775807L; // 64-bit
        float floatVar = 3.14f;       // 32-bit
        double doubleVar = 3.14159;   // 64-bit
        boolean boolVar = true;       // true/false
        char charVar = 'A';           // single character

        System.out.println("Byte: " + byteVar);
        System.out.println("Short: " + shortVar);
        System.out.println("Int: " + intVar);
        System.out.println("Long: " + longVar);
        System.out.println("Float: " + floatVar);
        System.out.println("Double: " + doubleVar);
        System.out.println("Boolean: " + boolVar);
        System.out.println("Char: " + charVar);
    }

    public static void demonstrateCasting() {
        // Implicit casting (widening)
        int intVal = 100;
        long longVal = intVal;  // int to long (safe)
        System.out.println("Int to Long: " + longVal);

        // Explicit casting (narrowing)
        double doubleVal = 99.99;
        int convertedInt = (int) doubleVal;  // double to int (loses decimal)
        System.out.println("Double to Int: " + convertedInt);
    }

    public static void main(String[] args) {
        System.out.println("=== Java Variables & Data Types ===\n");
        
        demonstrateTypes();
        System.out.println();
        
        demonstrateCasting();
        System.out.println();
        
        Variables example = new Variables();
    }
}

