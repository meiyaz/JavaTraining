package examples;

public class Calculator {

    public int add(int a, int b) {
        return a + b;
    }

    public int subtract(int a, int b) {
        return a - b;
    }

    public int multiply(int a, int b) {
        return a * b;
    }

    public int divide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Denominator cannot be zero");
        }
        return a / b;
    }

    public int sum(int[] values) {
        int total = 0;
        for (int value : values) {
            total += value;
        }
        return total;
    }

    public int max(int[] values) {
        int max = values[0];
        for (int i = 1; i < values.length; i++) {
            if (values[i] > max) {
                max = values[i];
            }
        }
        return max;
    }

    public String reverse(String value) {
        return new StringBuilder(value).reverse().toString();
    }

    public boolean isPalindrome(String value) {
        String normalized = value.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
        return normalized.equals(reverse(normalized));
    }
}
