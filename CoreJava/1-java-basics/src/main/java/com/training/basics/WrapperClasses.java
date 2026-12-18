package com.training.basics;

/**
 * Wrapper Classes - Convert primitives to objects
 */
public class WrapperClasses {

    public static void main(String[] args) {
        System.out.println("=== Wrapper Classes ===\n");
        
        // Autoboxing - primitive to wrapper
        int primitiveInt = 10;
        Integer wrapperInt = primitiveInt;  // Autoboxing
        System.out.println("Primitive: " + primitiveInt);
        System.out.println("Wrapper: " + wrapperInt);
        
        // Unboxing - wrapper to primitive
        Integer wrapperDouble = 20;
        int primitiveDouble = wrapperDouble;  // Unboxing
        System.out.println("Unboxed: " + primitiveDouble);
        
        System.out.println();
        
        // Wrapper class methods
        System.out.println("Integer.MAX_VALUE: " + Integer.MAX_VALUE);
        System.out.println("Integer.MIN_VALUE: " + Integer.MIN_VALUE);
        System.out.println("Double.MAX_VALUE: " + Double.MAX_VALUE);
        
        System.out.println();
        
        // String conversion
        String numStr = "42";
        int num = Integer.parseInt(numStr);
        System.out.println("String to int: " + num);
        
        String doubleStr = "3.14";
        double d = Double.parseDouble(doubleStr);
        System.out.println("String to double: " + d);
        
        System.out.println();
        
        // Boolean wrapper
        String boolStr = "true";
        boolean bool = Boolean.parseBoolean(boolStr);
        System.out.println("String to boolean: " + bool);
        
        System.out.println();
        
        // Comparison
        Integer a = 127;
        Integer b = 127;
        System.out.println("a == b: " + (a == b));  // true (cached)
        
        Integer c = 128;
        Integer d1 = 128;
        System.out.println("c == d: " + (c == d1));  // false (not cached)
        System.out.println("c.equals(d): " + (c.equals(d1)));  // true
    }
}

