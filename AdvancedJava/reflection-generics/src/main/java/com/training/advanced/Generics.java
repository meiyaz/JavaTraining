package com.training.advanced;

/**
 * Generics - Type safety and reusability
 */
public class Generics {

    // Generic class
    static class Box<T> {
        private T item;
        
        public void put(T item) {
            this.item = item;
        }
        
        public T get() {
            return item;
        }
        
        public void display() {
            System.out.println("Item: " + item);
            System.out.println("Type: " + item.getClass().getSimpleName());
        }
    }
    
    // Generic method
    static <T> void printArray(T[] array) {
        for (T item : array) {
            System.out.print(item + " ");
        }
        System.out.println();
    }
    
    // Bounded type
    static <T extends Number> void printNumber(T num) {
        System.out.println("Number: " + num);
    }

    public static void main(String[] args) {
        System.out.println("=== Generics ===\n");
        
        // Integer box
        Box<Integer> intBox = new Box<>();
        intBox.put(42);
        intBox.display();
        
        System.out.println();
        
        // String box
        Box<String> strBox = new Box<>();
        strBox.put("Hello");
        strBox.display();
        
        System.out.println();
        
        // Generic method
        System.out.println("Integer array:");
        printArray(new Integer[]{1, 2, 3});
        
        System.out.println("String array:");
        printArray(new String[]{"a", "b", "c"});
        
        System.out.println();
        
        // Bounded type
        printNumber(42);
        printNumber(3.14);
    }
}
