package com.training.exception;

/**
 * Exception Handling in Java
 * 
 * Topics:
 * 1. try-catch-finally blocks
 * 2. Multiple catch blocks
 * 3. throw and throws keywords
 * 4. Custom exceptions
 * 5. Exception hierarchy
 */
public class ExceptionHandling {

    // Custom Exception
    static class InvalidAgeException extends Exception {
        public InvalidAgeException(String message) {
            super(message);
        }
    }

    // Method that throws custom exception
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Age must be between 0 and 150");
        }
        System.out.println("Age " + age + " is valid");
    }

    public static void tryCatchDemo() {
        System.out.println("=== Try-Catch-Finally ===");
        
        try {
            int[] numbers = {1, 2, 3};
            System.out.println("Accessing index 5: " + numbers[5]);  // ArrayIndexOutOfBoundsException
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Caught exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block always executes\n");
        }
    }

    public static void multipleCatchDemo() {
        System.out.println("=== Multiple Catch Blocks ===");
        
        try {
            String str = "abc";
            int num = Integer.parseInt(str);  // NumberFormatException
        } catch (NumberFormatException e) {
            System.out.println("Caught NumberFormatException: " + e.getMessage());
        } catch (ArithmeticException e) {
            System.out.println("Caught ArithmeticException: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Caught general Exception: " + e.getMessage());
        } finally {
            System.out.println("Finally block executed\n");
        }
    }

    public static void arithmeticExceptionDemo() {
        System.out.println("=== Arithmetic Exception ===");
        
        try {
            int a = 10, b = 0;
            int result = a / b;  // ArithmeticException
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }
        System.out.println();
    }

    public static void nullPointerExceptionDemo() {
        System.out.println("=== Null Pointer Exception ===");
        
        try {
            String str = null;
            int length = str.length();  // NullPointerException
        } catch (NullPointerException e) {
            System.out.println("Caught NullPointerException: " + e.getMessage());
        }
        System.out.println();
    }

    public static void customExceptionDemo() {
        System.out.println("=== Custom Exception ===");
        
        try {
            validateAge(25);
            validateAge(-5);  // Throws custom exception
        } catch (InvalidAgeException e) {
            System.out.println("Caught custom exception: " + e.getMessage());
        }
        System.out.println();
    }

    public static void throwsDemo() throws InvalidAgeException {
        System.out.println("=== Throws Keyword ===");
        validateAge(30);
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Exception Handling in Java ===\n");
        
        tryCatchDemo();
        multipleCatchDemo();
        arithmeticExceptionDemo();
        nullPointerExceptionDemo();
        customExceptionDemo();
        
        try {
            throwsDemo();
        } catch (InvalidAgeException e) {
            System.out.println("Exception propagated: " + e.getMessage());
        }
    }
}
