package com.training.oop.basics;

/**
 * Classes and Objects in Java
 * 
 * Topics:
 * 1. Class definition and object creation
 * 2. Constructors (default, parameterized)
 * 3. Methods and method overloading
 * 4. this keyword
 */
public class Animal {
    // Properties
    private String name;
    private int age;
    private String type;

    // Default constructor
    public Animal() {
        this.name = "Unknown";
        this.age = 0;
        this.type = "Generic";
    }

    // Parameterized constructor
    public Animal(String name, int age, String type) {
        this.name = name;
        this.age = age;
        this.type = type;
    }

    // Getter methods (Encapsulation)
    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getType() {
        return type;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        }
    }

    // Method overloading - same method name, different parameters
    public void eat() {
        System.out.println(name + " is eating.");
    }

    public void eat(String food) {
        System.out.println(name + " is eating " + food);
    }

    public void eat(String food, int quantity) {
        System.out.println(name + " is eating " + quantity + " kg of " + food);
    }

    // Display info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age + ", Type: " + type);
    }

    public static void main(String[] args) {
        System.out.println("=== Classes and Objects ===\n");

        // Creating objects
        Animal dog = new Animal("Buddy", 5, "Dog");
        dog.displayInfo();
        dog.eat();
        dog.eat("meat");
        dog.eat("dog food", 2);

        System.out.println();

        Animal cat = new Animal();
        cat.setName("Whiskers");
        cat.setAge(3);
        cat.displayInfo();
    }
}
