package com.training.oop.inheritance;

/**
 * Inheritance in Java
 * 
 * Topics:
 * 1. Parent (Super) and Child (Sub) classes
 * 2. extends keyword
 * 3. super keyword
 * 4. Method overriding
 * 5. Types of inheritance (single, multilevel)
 */

// Parent class
public class Vehicle {
    protected String brand;
    protected String color;

    public Vehicle(String brand, String color) {
        this.brand = brand;
        this.color = color;
    }

    public void start() {
        System.out.println(brand + " vehicle is starting...");
    }

    public void stop() {
        System.out.println(brand + " vehicle is stopping...");
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Color: " + color);
    }
}

// Child class - Single inheritance
class Car extends Vehicle {
    private int doors;

    public Car(String brand, String color, int doors) {
        super(brand, color);  // Call parent constructor
        this.doors = doors;
    }

    @Override
    public void start() {
        System.out.println("Car's engine is starting smoothly...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();  // Call parent method
        System.out.println("Doors: " + doors);
    }

    public void openTrunk() {
        System.out.println("Car trunk is open");
    }
}

// Another child class
class Bike extends Vehicle {
    private int gears;

    public Bike(String brand, String color, int gears) {
        super(brand, color);
        this.gears = gears;
    }

    @Override
    public void start() {
        System.out.println("Bike's engine/motor is starting...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Gears: " + gears);
    }

    public void wheelie() {
        System.out.println("Performing a wheelie!");
    }
}

// Multilevel inheritance
class ElectricCar extends Car {
    private int batteryCapacity;

    public ElectricCar(String brand, String color, int doors, int batteryCapacity) {
        super(brand, color, doors);
        this.batteryCapacity = batteryCapacity;
    }

    @Override
    public void start() {
        System.out.println("Electric motor is starting silently...");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Battery Capacity: " + batteryCapacity + " kWh");
    }

    public void charge() {
        System.out.println("Charging the battery...");
    }
}

class InheritanceDemo {
    public static void main(String[] args) {
        System.out.println("=== Inheritance ===\n");

        System.out.println("--- Car (Single Inheritance) ---");
        Car car = new Car("Toyota", "Red", 4);
        car.displayInfo();
        car.start();
        car.openTrunk();
        car.stop();

        System.out.println("\n--- Bike ---");
        Bike bike = new Bike("Yamaha", "Black", 6);
        bike.displayInfo();
        bike.start();
        bike.wheelie();
        bike.stop();

        System.out.println("\n--- Electric Car (Multilevel Inheritance) ---");
        ElectricCar eCar = new ElectricCar("Tesla", "White", 4, 100);
        eCar.displayInfo();
        eCar.start();
        eCar.charge();
        eCar.openTrunk();
        eCar.stop();
    }
}
