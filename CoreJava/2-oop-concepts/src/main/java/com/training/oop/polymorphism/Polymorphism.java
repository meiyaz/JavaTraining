package com.training.oop.polymorphism;

/**
 * Polymorphism in Java
 * 
 * Topics:
 * 1. Method overloading (Compile-time/Static polymorphism)
 * 2. Method overriding (Runtime/Dynamic polymorphism)
 * 3. Interface-based polymorphism
 */

// Method Overloading Example
class Calculator {
    // Method 1: adds two integers
    public int add(int a, int b) {
        return a + b;
    }

    // Method 2: adds three integers (Overloaded)
    public int add(int a, int b, int c) {
        return a + b + c;
    }

    // Method 3: adds two doubles (Overloaded)
    public double add(double a, double b) {
        return a + b;
    }
}

// Method Overriding Example
interface Shape {
    void draw();
    double getArea();
}

class Circle implements Shape {
    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a circle...");
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle implements Shape {
    private double length, width;

    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a rectangle...");
    }

    @Override
    public double getArea() {
        return length * width;
    }
}

class Triangle implements Shape {
    private double base, height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a triangle...");
    }

    @Override
    public double getArea() {
        return (base * height) / 2;
    }
}

class PolymorphismDemo {
    public static void main(String[] args) {
        System.out.println("=== Polymorphism ===\n");

        // Method Overloading (Compile-time)
        System.out.println("--- Method Overloading ---");
        Calculator calc = new Calculator();
        System.out.println("add(5, 10) = " + calc.add(5, 10));
        System.out.println("add(5, 10, 15) = " + calc.add(5, 10, 15));
        System.out.println("add(5.5, 10.5) = " + calc.add(5.5, 10.5));

        // Method Overriding (Runtime)
        System.out.println("\n--- Method Overriding (Runtime Polymorphism) ---");
        
        Shape[] shapes = {
            new Circle(5),
            new Rectangle(4, 6),
            new Triangle(3, 4)
        };

        for (Shape shape : shapes) {
            shape.draw();
            System.out.println("Area: " + shape.getArea() + "\n");
        }
    }
}
