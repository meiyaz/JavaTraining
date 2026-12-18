package com.training.dsa.problems.arrays;

/**
 * Find the majority element in an array
 * A majority element appears more than n/2 times
 */
public class MajorityElement {

    // Boyer-Moore Voting Algorithm - O(n) time, O(1) space
    public static int findMajorityElement(int[] nums) {
        int candidate = nums[0];
        int count = 1;

        // Find candidate
        for (int i = 1; i < nums.length; i++) {
            if (count == 0) {
                candidate = nums[i];
                count = 1;
            } else if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        // Verify candidate (optional, but good practice)
        count = 0;
        for (int num : nums) {
            if (num == candidate) {
                count++;
            }
        }

        return count > nums.length / 2 ? candidate : -1;
    }

    // Using HashMap - O(n) time, O(n) space
    public static int findMajorityElementHashMap(int[] nums) {
        java.util.Map<Integer, Integer> frequencyMap = new java.util.HashMap<>();

        for (int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }

        for (java.util.Map.Entry<Integer, Integer> entry : frequencyMap.entrySet()) {
            if (entry.getValue() > nums.length / 2) {
                return entry.getKey();
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] arr1 = {3, 3, 4, 2, 4, 4, 2, 4, 4}; // 4 appears 5 times (> 4.5)
        int[] arr2 = {1, 2, 3, 4, 5}; // No majority element
        int[] arr3 = {2, 2, 1, 1, 1, 2, 2}; // 2 appears 4 times (> 3.5)

        System.out.println("Array 1: " + java.util.Arrays.toString(arr1));
        System.out.println("Majority element (Voting): " + findMajorityElement(arr1));
        System.out.println("Majority element (HashMap): " + findMajorityElementHashMap(arr1));

        System.out.println("\nArray 2: " + java.util.Arrays.toString(arr2));
        System.out.println("Majority element (Voting): " + findMajorityElement(arr2));

        System.out.println("\nArray 3: " + java.util.Arrays.toString(arr3));
        System.out.println("Majority element (Voting): " + findMajorityElement(arr3));
    }
}