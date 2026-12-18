package com.training.basics;

/**
 * Methods in Java
 */
public class Methods {

    // Method with no parameters, no return
    public void greet() {
        System.out.println("Hello!");
    }

    // Method with parameters, no return
    public void printMessage(String message, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(i + 1 + ". " + message);
        }
    }

    // Method with return value
    public int add(int a, int b) {
        return a + b;
    }

    // Method with varargs
    public int sum(int... numbers) {
        int total = 0;
        for (int num : numbers) {
            total += num;
        }
        return total;
    }

    // Static method
    public static void displayInfo() {
        System.out.println("This is a static method");
    }

    // Method overloading
    public double multiply(int a, int b) {
        return a * b;
    }

    public double multiply(double a, double b) {
        return a * b;
    }

    public int multiply(int a, int b, int c) {
        return a * b * c;
    }

    public static void main(String[] args) {
        System.out.println("=== Methods ===\n");
        
        Methods obj = new Methods();
        obj.greet();
        System.out.println();
        
        obj.printMessage("Java", 3);
        System.out.println();
        
        System.out.println("10 + 5 = " + obj.add(10, 5));
        System.out.println("Sum: " + obj.sum(1, 2, 3, 4, 5));
        System.out.println();
        
        Methods.displayInfo();
        System.out.println();
        
        System.out.println("5 * 3 = " + obj.multiply(5, 3));
        System.out.println("5.5 * 2.2 = " + obj.multiply(5.5, 2.2));
        System.out.println("2 * 3 * 4 = " + obj.multiply(2, 3, 4));
    }
}

