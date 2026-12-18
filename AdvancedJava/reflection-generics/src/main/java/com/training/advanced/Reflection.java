package com.training.advanced;

import java.lang.reflect.*;

/**
 * Reflection API - Inspect classes at runtime
 */
public class Reflection {

    public static void main(String[] args) {
        System.out.println("=== Reflection API ===\n");
        
        Class<?> clazz = String.class;
        
        // Class name
        System.out.println("Class: " + clazz.getName());
        System.out.println("Simple name: " + clazz.getSimpleName());
        
        // Methods
        System.out.println("\nPublic Methods:");
        Method[] methods = clazz.getDeclaredMethods();
        for (Method m : methods) {
            if (m.getName().startsWith("get")) {
                System.out.println("- " + m.getName());
            }
        }
        
        // Fields
        System.out.println("\nFields:");
        Field[] fields = clazz.getDeclaredFields();
        System.out.println("Total fields: " + fields.length);
        
        // Constructors
        System.out.println("\nConstructors:");
        Constructor<?>[] constructors = clazz.getDeclaredConstructors();
        System.out.println("Total constructors: " + constructors.length);
        
        // Create instance via reflection
        try {
            String str = String.class.getDeclaredConstructor(String.class)
                .newInstance("Hello Reflection");
            System.out.println("\nCreated: " + str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
