package com.training.basics;

// All Java Operators
public class Operators {

    public static void arithmeticOperators() {
        int a = 20, b = 10;
        
        System.out.println("=== Arithmetic Operators ===");
        System.out.println("Addition: " + (a + b));        // 30
        System.out.println("Subtraction: " + (a - b));     // 10
        System.out.println("Multiplication: " + (a * b));  // 200
        System.out.println("Division: " + (a / b));        // 2
        System.out.println("Modulus: " + (a % b));         // 0
    }

    public static void comparisonOperators() {
        int x = 15, y = 10;
        
        System.out.println("\n=== Comparison Operators ===");
        System.out.println("x == y: " + (x == y));    // false
        System.out.println("x != y: " + (x != y));    // true
        System.out.println("x > y: " + (x > y));      // true
        System.out.println("x < y: " + (x < y));      // false
        System.out.println("x >= y: " + (x >= y));    // true
        System.out.println("x <= y: " + (x <= y));    // false
    }

    public static void logicalOperators() {
        boolean p = true, q = false;
        
        System.out.println("\n=== Logical Operators ===");
        System.out.println("p && q (AND): " + (p && q));   // false
        System.out.println("p || q (OR): " + (p || q));    // true
        System.out.println("!p (NOT): " + (!p));           // false
    }

    public static void bitwiseOperators() {
        int a = 5;      // 0101
        int b = 3;      // 0011
        
        System.out.println("\n=== Bitwise Operators ===");
        System.out.println("a & b (AND): " + (a & b));     // 0001 = 1
        System.out.println("a | b (OR): " + (a | b));      // 0111 = 7
        System.out.println("a ^ b (XOR): " + (a ^ b));     // 0110 = 6
        System.out.println("~a (NOT): " + (~a));           // inverts all bits
        System.out.println("a << 1 (Left Shift): " + (a << 1));   // 1010 = 10
        System.out.println("a >> 1 (Right Shift): " + (a >> 1));  // 0010 = 2
    }

    public static void assignmentOperators() {
        int num = 10;
        
        System.out.println("\n=== Assignment Operators ===");
        System.out.println("Initial: " + num);
        
        num += 5;   // num = num + 5
        System.out.println("After += 5: " + num);  // 15
        
        num -= 3;   // num = num - 3
        System.out.println("After -= 3: " + num);  // 12
        
        num *= 2;   // num = num * 2
        System.out.println("After *= 2: " + num);  // 24
        
        num /= 4;   // num = num / 4
        System.out.println("After /= 4: " + num);  // 6
    }

    public static void ternaryOperator() {
        int age = 20;
        String status = (age >= 18) ? "Adult" : "Minor";
        
        System.out.println("\n=== Ternary Operator ===");
        System.out.println("Age: " + age);
        System.out.println("Status: " + status);   // Adult
    }

    public static void main(String[] args) {
        System.out.println("=== Java Operators ===" + "\n");
        
        arithmeticOperators();
        comparisonOperators();
        logicalOperators();
        bitwiseOperators();
        assignmentOperators();
        ternaryOperator();
    }
}

