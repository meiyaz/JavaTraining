package com.training.designpatterns.creational;

/**
 * Prototype Pattern
 * Creates new objects by copying existing objects (prototypes)
 */
public class PrototypePattern {

    // Prototype interface
    interface Shape extends Cloneable {
        Shape clone();
        void draw();
        void setColor(String color);
        String getColor();
    }

    // Concrete prototype 1
    static class Circle implements Shape {
        private String color;
        private int radius;

        public Circle(String color, int radius) {
            this.color = color;
            this.radius = radius;
        }

        @Override
        public Shape clone() {
            try {
                return (Shape) super.clone();
            } catch (CloneNotSupportedException e) {
                return null;
            }
        }

        @Override
        public void draw() {
            System.out.println("Drawing a " + color + " circle with radius " + radius);
        }

        @Override
        public void setColor(String color) {
            this.color = color;
        }

        @Override
        public String getColor() {
            return color;
        }

        public void setRadius(int radius) {
            this.radius = radius;
        }

        public int getRadius() {
            return radius;
        }
    }

    // Concrete prototype 2
    static class Rectangle implements Shape {
        private String color;
        private int width;
        private int height;

        public Rectangle(String color, int width, int height) {
            this.color = color;
            this.width = width;
            this.height = height;
        }

        @Override
        public Shape clone() {
            try {
                return (Shape) super.clone();
            } catch (CloneNotSupportedException e) {
                return null;
            }
        }

        @Override
        public void draw() {
            System.out.println("Drawing a " + color + " rectangle " + width + "x" + height);
        }

        @Override
        public void setColor(String color) {
            this.color = color;
        }

        @Override
        public String getColor() {
            return color;
        }

        public void setWidth(int width) {
            this.width = width;
        }

        public int getWidth() {
            return width;
        }

        public void setHeight(int height) {
            this.height = height;
        }

        public int getHeight() {
            return height;
        }
    }

    // Shape registry/cache
    static class ShapeCache {
        private static java.util.Map<String, Shape> shapeMap = new java.util.HashMap<>();

        // Load cache with prototype shapes
        public static void loadCache() {
            Circle circle = new Circle("Red", 10);
            shapeMap.put("RedCircle", circle);

            Rectangle rectangle = new Rectangle("Blue", 20, 15);
            shapeMap.put("BlueRectangle", rectangle);
        }

        // Get cloned shape from cache
        public static Shape getShape(String shapeId) {
            Shape cachedShape = shapeMap.get(shapeId);
            return (Shape) cachedShape.clone();
        }
    }

    public static void main(String[] args) {
        // Load cache with prototypes
        ShapeCache.loadCache();

        // Get cloned shapes
        Shape clonedCircle = ShapeCache.getShape("RedCircle");
        clonedCircle.setColor("Green");
        clonedCircle.draw();

        Shape clonedRectangle = ShapeCache.getShape("BlueRectangle");
        clonedRectangle.setColor("Yellow");
        clonedRectangle.draw();

        // Original shapes remain unchanged
        Shape anotherCircle = ShapeCache.getShape("RedCircle");
        anotherCircle.draw(); // Still red

        System.out.println("\nPrototype pattern allows creating objects by cloning");
        System.out.println("existing instances instead of creating from scratch");
    }
}