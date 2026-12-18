package com.training.dsa.problems.strings;

import java.util.*;

/**
 * Generate all permutations of a string
 * Using backtracking approach
 */
public class StringPermutations {

    // Method to generate all permutations
    public static List<String> generatePermutations(String str) {
        List<String> result = new ArrayList<>();
        if (str == null || str.length() == 0) {
            return result;
        }

        char[] chars = str.toCharArray();
        Arrays.sort(chars); // Sort to handle duplicates
        backtrack(chars, new boolean[chars.length], new StringBuilder(), result);
        return result;
    }

    private static void backtrack(char[] chars, boolean[] used, StringBuilder current, List<String> result) {
        if (current.length() == chars.length) {
            result.add(current.toString());
            return;
        }

        for (int i = 0; i < chars.length; i++) {
            // Skip if character is already used or duplicate
            if (used[i] || (i > 0 && chars[i] == chars[i-1] && !used[i-1])) {
                continue;
            }

            // Choose
            used[i] = true;
            current.append(chars[i]);

            // Explore
            backtrack(chars, used, current, result);

            // Unchoose (backtrack)
            used[i] = false;
            current.deleteCharAt(current.length() - 1);
        }
    }

    // Iterative approach using next permutation
    public static List<String> generatePermutationsIterative(String str) {
        List<String> result = new ArrayList<>();
        if (str == null || str.length() == 0) {
            return result;
        }

        char[] chars = str.toCharArray();
        Arrays.sort(chars);
        result.add(new String(chars));

        while (nextPermutation(chars)) {
            result.add(new String(chars));
        }

        return result;
    }

    private static boolean nextPermutation(char[] array) {
        int i = array.length - 2;
        while (i >= 0 && array[i] >= array[i + 1]) {
            i--;
        }
        if (i < 0) return false;

        int j = array.length - 1;
        while (array[j] <= array[i]) {
            j--;
        }
        swap(array, i, j);

        reverse(array, i + 1, array.length - 1);
        return true;
    }

    private static void swap(char[] array, int i, int j) {
        char temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    private static void reverse(char[] array, int start, int end) {
        while (start < end) {
            swap(array, start, end);
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        String str1 = "ABC";
        String str2 = "AAB"; // With duplicates

        System.out.println("Permutations of '" + str1 + "' (Backtracking):");
        List<String> perms1 = generatePermutations(str1);
        System.out.println(perms1);
        System.out.println("Total: " + perms1.size());

        System.out.println("\nPermutations of '" + str1 + "' (Iterative):");
        List<String> perms1Iter = generatePermutationsIterative(str1);
        System.out.println(perms1Iter);

        System.out.println("\nPermutations of '" + str2 + "' (Backtracking - handles duplicates):");
        List<String> perms2 = generatePermutations(str2);
        System.out.println(perms2);
        System.out.println("Total: " + perms2.size());
    }
}