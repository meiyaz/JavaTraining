package com.training.java8;

/**
 * Lambda Expressions - Concise syntax for functional interfaces
 */
@FunctionalInterface
interface Calculator {
    int calculate(int a, int b);
}

@FunctionalInterface
interface Printer {
    void print(String message);
}

public class LambdaFeatures {

    public static void main(String[] args) {
        System.out.println("=== Lambda Expressions ===\n");
        
        // Traditional anonymous class
        Calculator addOld = new Calculator() {
            @Override
            public int calculate(int a, int b) {
                return a + b;
            }
        };
        System.out.println("Traditional: " + addOld.calculate(5, 3));
        
        // Lambda expression
        Calculator add = (a, b) -> a + b;
        Calculator subtract = (a, b) -> a - b;
        Calculator multiply = (a, b) -> a * b;
        
        System.out.println("Lambda add: " + add.calculate(5, 3));
        System.out.println("Lambda subtract: " + subtract.calculate(5, 3));
        System.out.println("Lambda multiply: " + multiply.calculate(5, 3));
        
        // Lambda with multiple statements
        Calculator divide = (a, b) -> {
            if (b == 0) return 0;
            return a / b;
        };
        System.out.println("Lambda divide: " + divide.calculate(10, 2));
        
        // Lambda for Printer
        Printer messagePrinter = msg -> System.out.println("Message: " + msg);
        messagePrinter.print("Hello Lambda!");
    }
}
