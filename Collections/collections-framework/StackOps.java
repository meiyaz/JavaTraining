package com.training.collections;

import java.util.*;

/**
 * Stack Operations and LIFO Data Structure
 *
 * Topics:
 * 1. Stack class - legacy LIFO implementation
 * 2. Deque as modern stack alternative
 * 3. Stack operations: push, pop, peek
 * 4. Stack applications: balanced parentheses, expression evaluation
 * 5. Performance comparison
 */
public class StackOps {

    public static void stackDemo() {
        System.out.println("=== Stack (Legacy Implementation) ===");

        Stack<Integer> stack = new Stack<>();

        // Push elements
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);

        System.out.println("Stack after pushes: " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println("Top element (peek): " + stack.peek());
        System.out.println("Is empty: " + stack.isEmpty());

        // Pop elements
        System.out.println("Popping elements:");
        while (!stack.isEmpty()) {
            System.out.println("  Popped: " + stack.pop());
        }

        System.out.println("Stack after all pops: " + stack);
    }

    public static void modernStackWithDeque() {
        System.out.println("\n=== Modern Stack using ArrayDeque ===");

        Deque<String> stack = new ArrayDeque<>();

        // Push elements
        stack.push("First");
        stack.push("Second");
        stack.push("Third");

        System.out.println("Stack: " + stack);
        System.out.println("Size: " + stack.size());
        System.out.println("Top element (peek): " + stack.peek());

        // Pop elements
        System.out.println("Popping elements:");
        while (!stack.isEmpty()) {
            System.out.println("  Popped: " + stack.pop());
        }
    }

    public static void stackOperations() {
        System.out.println("\n=== Stack Operations ===");

        Stack<String> stack = new Stack<>();
        stack.push("A");
        stack.push("B");
        stack.push("C");

        System.out.println("Initial stack: " + stack);

        // peek() - view top without removing
        System.out.println("Peek: " + stack.peek());
        System.out.println("Stack after peek: " + stack);

        // pop() - remove and return top
        System.out.println("Pop: " + stack.pop());
        System.out.println("Stack after pop: " + stack);

        // search() - find position from top (1-based)
        stack.push("D");
        System.out.println("After pushing D: " + stack);
        System.out.println("Position of 'A' from top: " + stack.search("A"));
        System.out.println("Position of 'D' from top: " + stack.search("D"));
        System.out.println("Position of 'X' from top: " + stack.search("X"));
    }

    public static void stackApplications() {
        System.out.println("\n=== Stack Applications ===");

        // 1. Balanced Parentheses
        System.out.println("Balanced parentheses check:");
        String[] expressions = {"(())", "((()))", "())(", "(()())", "((", "()))"};
        for (String expr : expressions) {
            System.out.println("  " + expr + " -> " + (isBalanced(expr) ? "Balanced" : "Unbalanced"));
        }

        // 2. Reverse a string
        System.out.println("\nReverse string using Stack:");
        String word = "Hello World";
        Stack<Character> charStack = new Stack<>();
        for (char c : word.toCharArray()) {
            charStack.push(c);
        }

        System.out.print("  Original: " + word + "\n  Reversed: ");
        while (!charStack.isEmpty()) {
            System.out.print(charStack.pop());
        }
        System.out.println();

        // 3. Browser back button simulation
        System.out.println("\nBrowser history simulation:");
        Stack<String> history = new Stack<>();
        history.push("Home");
        history.push("About");
        history.push("Contact");
        history.push("Services");

        System.out.println("Navigation: Home -> About -> Contact -> Services");
        System.out.println("Going back:");
        while (!history.isEmpty()) {
            System.out.println("  Current page: " + history.pop());
            if (!history.isEmpty()) {
                System.out.println("  Back to: " + history.peek());
            }
        }
    }

    public static boolean isBalanced(String expression) {
        Stack<Character> stack = new Stack<>();
        for (char c : expression.toCharArray()) {
            if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                if (stack.isEmpty()) return false;
                stack.pop();
            }
        }
        return stack.isEmpty();
    }

    public static void expressionEvaluation() {
        System.out.println("\n=== Simple Expression Evaluation ===");

        // Simple postfix evaluation
        System.out.println("Postfix evaluation: 2 3 + 4 *");
        System.out.println("Result: " + evaluatePostfix("2 3 + 4 *"));
    }

    public static int evaluatePostfix(String expression) {
        Stack<Integer> stack = new Stack<>();
        String[] tokens = expression.split(" ");

        for (String token : tokens) {
            if (isOperator(token)) {
                int b = stack.pop();
                int a = stack.pop();
                stack.push(applyOperator(a, b, token));
            } else {
                stack.push(Integer.parseInt(token));
            }
        }

        return stack.pop();
    }

    private static boolean isOperator(String token) {
        return "+-*/".contains(token);
    }

    private static int applyOperator(int a, int b, String operator) {
        switch (operator) {
            case "+": return a + b;
            case "-": return a - b;
            case "*": return a * b;
            case "/": return a / b;
            default: throw new IllegalArgumentException("Unknown operator: " + operator);
        }
    }

    public static void stackVsDeque() {
        System.out.println("\n=== Stack vs Deque Comparison ===");

        System.out.println("Stack (legacy):");
        System.out.println("  - Extends Vector (synchronized)");
        System.out.println("  - Methods: push(), pop(), peek(), search()");
        System.out.println("  - Thread-safe but slower");

        System.out.println("\nDeque as Stack (modern):");
        System.out.println("  - ArrayDeque or LinkedList");
        System.out.println("  - Methods: push(), pop(), peek()");
        System.out.println("  - Not thread-safe but faster");
        System.out.println("  - More flexible (can be used as queue too)");

        // Performance demo
        System.out.println("\nPerformance comparison:");
        int operations = 100000;

        // Stack
        Stack<Integer> stack = new Stack<>();
        long start = System.nanoTime();
        for (int i = 0; i < operations; i++) {
            stack.push(i);
        }
        for (int i = 0; i < operations; i++) {
            stack.pop();
        }
        long stackTime = System.nanoTime() - start;

        // ArrayDeque
        Deque<Integer> deque = new ArrayDeque<>();
        start = System.nanoTime();
        for (int i = 0; i < operations; i++) {
            deque.push(i);
        }
        for (int i = 0; i < operations; i++) {
            deque.pop();
        }
        long dequeTime = System.nanoTime() - start;

        System.out.println("Stack time: " + stackTime / 1000000 + "ms");
        System.out.println("Deque time: " + dequeTime / 1000000 + "ms");
        System.out.println("Deque is " + (stackTime / dequeTime) + "x faster");
    }

    public static void main(String[] args) {
        stackDemo();
        modernStackWithDeque();
        stackOperations();
        stackApplications();
        expressionEvaluation();
        stackVsDeque();
    }
}