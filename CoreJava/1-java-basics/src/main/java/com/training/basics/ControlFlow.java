package com.training.basics;

// If, switch, loops, jumps
public class ControlFlow {

    public static void ifStatement() {
        int marks = 75;
        
        System.out.println("=== If Statement ===");
        if (marks >= 50) {
            System.out.println("You passed!");
        } else {
            System.out.println("You failed!");
        }
    }

    public static void ifElseIfStatement() {
        int score = 85;
        
        System.out.println("\n=== If-Else-If Statement ===");
        if (score >= 90) {
            System.out.println("Grade: A");
        } else if (score >= 80) {
            System.out.println("Grade: B");
        } else if (score >= 70) {
            System.out.println("Grade: C");
        } else if (score >= 60) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }

    public static void switchStatement() {
        int day = 3;
        
        System.out.println("\n=== Switch Statement ===");
        switch (day) {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            default:
                System.out.println("Weekend");
        }
    }

    public static void forLoop() {
        System.out.println("\n=== For Loop ===");
        System.out.println("Numbers 1 to 5:");
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void whileLoop() {
        System.out.println("\n=== While Loop ===");
        int count = 0;
        System.out.println("Count from 0 to 3:");
        while (count < 4) {
            System.out.print(count + " ");
            count++;
        }
        System.out.println();
    }

    public static void doWhileLoop() {
        System.out.println("\n=== Do-While Loop ===");
        int num = 1;
        System.out.println("Numbers 1 to 3:");
        do {
            System.out.print(num + " ");
            num++;
        } while (num <= 3);
        System.out.println();
    }

    public static void enhancedForLoop() {
        System.out.println("\n=== Enhanced For Loop ===");
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Array elements:");
        for (int num : numbers) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void breakAndContinue() {
        System.out.println("\n=== Break and Continue ===");
        
        // Break example
        System.out.println("Break example - stop at 3:");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) break;
            System.out.print(i + " ");
        }
        System.out.println();
        
        // Continue example
        System.out.println("Continue example - skip 3:");
        for (int i = 1; i <= 5; i++) {
            if (i == 3) continue;
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        System.out.println("=== Control Flow Statements ===\n");
        
        ifStatement();
        ifElseIfStatement();
        switchStatement();
        forLoop();
        whileLoop();
        doWhileLoop();
        enhancedForLoop();
        breakAndContinue();
    }
}

