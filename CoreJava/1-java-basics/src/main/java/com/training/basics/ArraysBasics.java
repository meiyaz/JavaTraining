package com.training.basics;

import java.util.Arrays;

/**
 * Arrays in Java
 * 
 * Topics Covered:
 * 1. Single-dimensional arrays
 * 2. Multi-dimensional arrays (2D, 3D)
 * 3. Array operations (accessing, modifying, iteration)
 * 4. Common array methods
 */
public class ArraysBasics {

    public static void singleDimensionalArray() {
        System.out.println("=== Single-Dimensional Arrays ===");
        
        // Declaration and initialization
        int[] numbers = {10, 20, 30, 40, 50};
        
        // Access elements
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("First element: " + numbers[0]);
        System.out.println("Last element: " + numbers[numbers.length - 1]);
        
        // Modify elements
        numbers[2] = 999;
        System.out.println("After modification: " + Arrays.toString(numbers));
    }

    public static void twoDimensionalArray() {
        System.out.println("\n=== Two-Dimensional Arrays (Matrix) ===");
        
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        // Access elements
        System.out.println("Matrix:");
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("Element at [1][1]: " + matrix[1][1]);  // 5
    }

    public static void stringArray() {
        System.out.println("\n=== String Array ===");
        
        String[] fruits = {"Apple", "Banana", "Cherry", "Date"};
        
        System.out.println("Fruits: " + Arrays.toString(fruits));
        System.out.println("Array length: " + fruits.length);
        
        // Iterate using enhanced for loop
        System.out.println("Iterating:");
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }
    }

    public static void arrayMethods() {
        System.out.println("\n=== Array Methods ===");
        
        int[] numbers = {5, 2, 8, 1, 9, 3};
        
        // toString
        System.out.println("Original: " + Arrays.toString(numbers));
        
        // sort
        Arrays.sort(numbers);
        System.out.println("Sorted: " + Arrays.toString(numbers));
        
        // binarySearch
        int index = Arrays.binarySearch(numbers, 8);
        System.out.println("Index of 8: " + index);
        
        // fill
        int[] arr = new int[5];
        Arrays.fill(arr, 10);
        System.out.println("Filled array: " + Arrays.toString(arr));
        
        // copyOf
        int[] copied = Arrays.copyOf(numbers, 3);
        System.out.println("Copied (first 3 elements): " + Arrays.toString(copied));
    }

    public static void main(String[] args) {
        System.out.println("=== Java Arrays ===\n");
        
        singleDimensionalArray();
        twoDimensionalArray();
        stringArray();
        arrayMethods();
    }
}

