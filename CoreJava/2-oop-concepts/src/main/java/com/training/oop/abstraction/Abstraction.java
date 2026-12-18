package com.training.oop.abstraction;

/**
 * Abstraction in Java
 * 
 * Topics:
 * 1. Abstract classes
 * 2. Abstract methods
 * 3. Interfaces
 * 4. Difference between abstract classes and interfaces
 */

// Abstract Class Example
abstract class Employee {
    protected String name;
    protected double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Abstract method
    abstract void calculateBonus();

    abstract void displayRole();

    // Concrete method
    public void displayInfo() {
        System.out.println("Name: " + name + ", Salary: $" + salary);
    }
}

class Manager extends Employee {
    private int teamSize;

    public Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }

    @Override
    void calculateBonus() {
        double bonus = salary * 0.20;
        System.out.println("Manager Bonus: $" + bonus);
    }

    @Override
    void displayRole() {
        System.out.println("Role: Manager (Manages " + teamSize + " people)");
    }
}

class Developer extends Employee {
    private String programmingLanguage;

    public Developer(String name, double salary, String language) {
        super(name, salary);
        this.programmingLanguage = language;
    }

    @Override
    void calculateBonus() {
        double bonus = salary * 0.15;
        System.out.println("Developer Bonus: $" + bonus);
    }

    @Override
    void displayRole() {
        System.out.println("Role: Developer (Expert in " + programmingLanguage + ")");
    }
}

// Interface Example
interface Drawable {
    void draw();
    void erase();
}

interface Resizable {
    void increaseSize();
    void decreaseSize();
}

class Circle implements Drawable, Resizable {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing circle with radius: " + radius);
    }

    @Override
    public void erase() {
        System.out.println("Erasing circle");
    }

    @Override
    public void increaseSize() {
        radius += 1;
        System.out.println("Circle size increased. New radius: " + radius);
    }

    @Override
    public void decreaseSize() {
        radius -= 1;
        System.out.println("Circle size decreased. New radius: " + radius);
    }
}

class AbstractionDemo {
    public static void main(String[] args) {
        System.out.println("=== Abstraction ===\n");

        System.out.println("--- Abstract Classes ---");
        Employee manager = new Manager("John", 50000, 10);
        manager.displayInfo();
        manager.displayRole();
        manager.calculateBonus();

        System.out.println();

        Employee developer = new Developer("Jane", 45000, "Java");
        developer.displayInfo();
        developer.displayRole();
        developer.calculateBonus();

        System.out.println("\n--- Interfaces (Multiple Implementation) ---");
        Circle circle = new Circle(5);
        circle.draw();
        circle.increaseSize();
        circle.decreaseSize();
        circle.erase();
    }
}
