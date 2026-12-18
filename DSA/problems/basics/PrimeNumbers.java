package com.training.dsa.problems.basics;

/**
 * Prime Number Problems
 * Check if number is prime, find primes in range, prime factorization
 */
public class PrimeNumbers {

    // Check if a number is prime - O(sqrt(n)) time
    public static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n <= 3) return true;
        if (n % 2 == 0 || n % 3 == 0) return false;

        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    // Find all prime numbers up to n using Sieve of Eratosthenes
    public static boolean[] sieveOfEratosthenes(int n) {
        boolean[] isPrime = new boolean[n + 1];
        java.util.Arrays.fill(isPrime, true);

        isPrime[0] = isPrime[1] = false;

        for (int i = 2; i * i <= n; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j <= n; j += i) {
                    isPrime[j] = false;
                }
            }
        }

        return isPrime;
    }

    // Get all prime factors of a number
    public static java.util.List<Integer> primeFactors(int n) {
        java.util.List<Integer> factors = new java.util.ArrayList<>();

        // Check for 2
        while (n % 2 == 0) {
            factors.add(2);
            n /= 2;
        }

        // Check for odd factors
        for (int i = 3; i * i <= n; i += 2) {
            while (n % i == 0) {
                factors.add(i);
                n /= i;
            }
        }

        // If n is a prime number greater than 2
        if (n > 2) {
            factors.add(n);
        }

        return factors;
    }

    // Find next prime number after given number
    public static int nextPrime(int n) {
        if (n < 2) return 2;

        int candidate = n + 1;
        while (!isPrime(candidate)) {
            candidate++;
        }
        return candidate;
    }

    public static void main(String[] args) {
        // Test prime checking
        int[] testNumbers = {2, 3, 4, 5, 17, 18, 23, 24, 29};
        System.out.println("Prime checking:");
        for (int num : testNumbers) {
            System.out.println(num + " is " + (isPrime(num) ? "prime" : "not prime"));
        }

        // Find primes up to 50
        System.out.println("\nPrimes up to 50:");
        boolean[] primes = sieveOfEratosthenes(50);
        for (int i = 2; i <= 50; i++) {
            if (primes[i]) {
                System.out.print(i + " ");
            }
        }
        System.out.println();

        // Prime factorization
        int[] factorizeNumbers = {12, 24, 35, 49, 100};
        System.out.println("\nPrime factorization:");
        for (int num : factorizeNumbers) {
            System.out.println(num + " = " + primeFactors(num));
        }

        // Next prime
        int[] nextPrimeTests = {10, 17, 20, 29};
        System.out.println("\nNext prime after:");
        for (int num : nextPrimeTests) {
            System.out.println(num + " -> " + nextPrime(num));
        }
    }
}