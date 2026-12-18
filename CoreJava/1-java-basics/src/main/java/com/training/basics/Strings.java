package com.training.basics;

/**
 * String Handling in Java
 * 
 * Topics Covered:
 * 1. String creation and literals
 * 2. String methods (length, charAt, substring, etc.)
 * 3. String immutability
 * 4. String comparison
 * 5. StringBuilder and StringBuffer for mutable strings
 */
public class Strings {

    public static void stringCreation() {
        System.out.println("=== String Creation ===");
        
        // String literal
        String str1 = "Hello Java";
        
        // String object
        String str2 = new String("Hello Java");
        
        System.out.println("Literal: " + str1);
        System.out.println("Object: " + str2);
        System.out.println("str1 == str2: " + (str1 == str2));      // false (different objects)
        System.out.println("str1.equals(str2): " + (str1.equals(str2))); // true (same content)
    }

    public static void stringMethods() {
        System.out.println("\n=== String Methods ===");
        
        String str = "Java Programming";
        
        System.out.println("String: " + str);
        System.out.println("Length: " + str.length());
        System.out.println("Character at index 5: " + str.charAt(5));
        System.out.println("Substring (0,4): " + str.substring(0, 4));
        System.out.println("Index of 'P': " + str.indexOf('P'));
        System.out.println("Uppercase: " + str.toUpperCase());
        System.out.println("Lowercase: " + str.toLowerCase());
        System.out.println("Trim '  Hello  ': '" + "  Hello  ".trim() + "'");
        System.out.println("Replace 'Java' with 'Python': " + str.replace("Java", "Python"));
        System.out.println("Starts with 'Java': " + str.startsWith("Java"));
        System.out.println("Ends with 'ing': " + str.endsWith("ing"));
    }

    public static void stringComparison() {
        System.out.println("\n=== String Comparison ===");
        
        String str1 = "Hello";
        String str2 = "Hello";
        String str3 = new String("Hello");
        String str4 = "hello";
        
        System.out.println("str1 == str2: " + (str1 == str2));       // true (same reference)
        System.out.println("str1 == str3: " + (str1 == str3));       // false (different objects)
        System.out.println("str1.equals(str3): " + (str1.equals(str3))); // true (same content)
        System.out.println("str1.equals(str4): " + (str1.equals(str4))); // false (different case)
        System.out.println("str1.equalsIgnoreCase(str4): " + (str1.equalsIgnoreCase(str4))); // true
    }

    public static void stringImmutability() {
        System.out.println("\n=== String Immutability ===");
        
        String original = "Hello";
        System.out.println("Original: " + original + " (HashCode: " + original.hashCode() + ")");
        
        String modified = original.concat(" World");
        System.out.println("After concat: " + modified + " (HashCode: " + modified.hashCode() + ")");
        System.out.println("Original unchanged: " + original);
        // Strings are immutable - modifications create new String objects
    }

    public static void stringBuilderExample() {
        System.out.println("\n=== StringBuilder (Mutable Strings) ===");
        
        StringBuilder sb = new StringBuilder("Hello");
        System.out.println("Initial: " + sb);
        
        sb.append(" ");
        sb.append("World");
        System.out.println("After append: " + sb);
        
        sb.insert(6, "Java ");
        System.out.println("After insert: " + sb);
        
        sb.reverse();
        System.out.println("After reverse: " + sb);
        
        sb.deleteCharAt(0);
        System.out.println("After delete: " + sb);
        
        String result = sb.toString();
        System.out.println("Final String: " + result);
    }

    public static void stringSplit() {
        System.out.println("\n=== String Split ===");
        
        String csv = "Apple,Banana,Cherry,Date";
        String[] fruits = csv.split(",");
        
        System.out.println("Original: " + csv);
        System.out.println("After split:");
        for (String fruit : fruits) {
            System.out.println("- " + fruit);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== String Handling ===\n");
        
        stringCreation();
        stringMethods();
        stringComparison();
        stringImmutability();
        stringBuilderExample();
        stringSplit();
    }
}

