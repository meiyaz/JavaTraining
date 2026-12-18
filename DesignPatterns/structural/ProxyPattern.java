package com.training.designpatterns.structural;

/**
 * Proxy Pattern
 * Provides a surrogate or placeholder for another object to control access to it
 */
public class ProxyPattern {

    // Subject interface
    interface Image {
        void display();
    }

    // Real subject
    static class RealImage implements Image {
        private String filename;

        public RealImage(String filename) {
            this.filename = filename;
            loadFromDisk();
        }

        private void loadFromDisk() {
            System.out.println("Loading image from disk: " + filename);
            // Simulate expensive operation
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        @Override
        public void display() {
            System.out.println("Displaying image: " + filename);
        }
    }

    // Proxy
    static class ProxyImage implements Image {
        private RealImage realImage;
        private String filename;
        private boolean loaded = false;

        public ProxyImage(String filename) {
            this.filename = filename;
        }

        @Override
        public void display() {
            if (!loaded) {
                // Lazy loading - only create real object when needed
                realImage = new RealImage(filename);
                loaded = true;
            }
            realImage.display();
        }
    }

    public static void main(String[] args) {
        System.out.println("Creating proxy images...");

        // Create proxy images (no real loading yet)
        Image image1 = new ProxyImage("photo1.jpg");
        Image image2 = new ProxyImage("photo2.jpg");

        System.out.println("\nFirst display of image1:");
        image1.display(); // Loads and displays

        System.out.println("\nSecond display of image1:");
        image1.display(); // Already loaded, just displays

        System.out.println("\nFirst display of image2:");
        image2.display(); // Loads and displays

        System.out.println("\nProxy pattern provides controlled access to expensive objects");
        System.out.println("and can implement lazy loading, caching, access control, etc.");
    }
}