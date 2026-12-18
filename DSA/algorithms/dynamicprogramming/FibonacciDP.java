package com.training.dsa.algorithms.dynamicprogramming;

/**
 * Fibonacci Sequence using Dynamic Programming
 * Demonstrates memoization and tabulation approaches
 */
public class FibonacciDP {

    // Memoization approach - Top-down
    public static long fibonacciMemo(int n) {
        long[] memo = new long[n + 1];
        return fibonacciMemoHelper(n, memo);
    }

    private static long fibonacciMemoHelper(int n, long[] memo) {
        if (n <= 1) {
            return n;
        }

        if (memo[n] != 0) {
            return memo[n];
        }

        memo[n] = fibonacciMemoHelper(n - 1, memo) + fibonacciMemoHelper(n - 2, memo);
        return memo[n];
    }

    // Tabulation approach - Bottom-up
    public static long fibonacciTabulation(int n) {
        if (n <= 1) {
            return n;
        }

        long[] dp = new long[n + 1];
        dp[0] = 0;
        dp[1] = 1;

        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];
    }

    // Space-optimized tabulation
    public static long fibonacciOptimized(int n) {
        if (n <= 1) {
            return n;
        }

        long prev2 = 0;
        long prev1 = 1;
        long current = 0;

        for (int i = 2; i <= n; i++) {
            current = prev1 + prev2;
            prev2 = prev1;
            prev1 = current;
        }

        return current;
    }

    public static void main(String[] args) {
        int n = 10;

        System.out.println("Fibonacci of " + n + " using Memoization: " + fibonacciMemo(n));
        System.out.println("Fibonacci of " + n + " using Tabulation: " + fibonacciTabulation(n));
        System.out.println("Fibonacci of " + n + " using Optimized: " + fibonacciOptimized(n));

        // Performance comparison for larger n
        int largeN = 40;
        long startTime = System.nanoTime();
        long result1 = fibonacciMemo(largeN);
        long endTime = System.nanoTime();
        System.out.println("\nMemoization result for " + largeN + ": " + result1 +
                          " (Time: " + (endTime - startTime) + " ns)");

        startTime = System.nanoTime();
        long result2 = fibonacciOptimized(largeN);
        endTime = System.nanoTime();
        System.out.println("Optimized result for " + largeN + ": " + result2 +
                          " (Time: " + (endTime - startTime) + " ns)");
    }
}