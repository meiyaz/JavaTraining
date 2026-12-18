package com.training.designpatterns.creational;

/**
 * Abstract Factory Pattern
 * Provides an interface for creating families of related objects
 */
public class AbstractFactoryPattern {

    // Abstract Product A
    interface Button {
        void paint();
    }

    // Abstract Product B
    interface Checkbox {
        void paint();
    }

    // Abstract Factory
    interface GUIFactory {
        Button createButton();
        Checkbox createCheckbox();
    }

    // Concrete Product A1
    static class WindowsButton implements Button {
        @Override
        public void paint() {
            System.out.println("Rendering a Windows button");
        }
    }

    // Concrete Product A2
    static class MacButton implements Button {
        @Override
        public void paint() {
            System.out.println("Rendering a Mac button");
        }
    }

    // Concrete Product B1
    static class WindowsCheckbox implements Checkbox {
        @Override
        public void paint() {
            System.out.println("Rendering a Windows checkbox");
        }
    }

    // Concrete Product B2
    static class MacCheckbox implements Checkbox {
        @Override
        public void paint() {
            System.out.println("Rendering a Mac checkbox");
        }
    }

    // Concrete Factory 1
    static class WindowsFactory implements GUIFactory {
        @Override
        public Button createButton() {
            return new WindowsButton();
        }

        @Override
        public Checkbox createCheckbox() {
            return new WindowsCheckbox();
        }
    }

    // Concrete Factory 2
    static class MacFactory implements GUIFactory {
        @Override
        public Button createButton() {
            return new MacButton();
        }

        @Override
        public Checkbox createCheckbox() {
            return new MacCheckbox();
        }
    }

    // Client code
    static class Application {
        private Button button;
        private Checkbox checkbox;

        public Application(GUIFactory factory) {
            button = factory.createButton();
            checkbox = factory.createCheckbox();
        }

        public void paint() {
            button.paint();
            checkbox.paint();
        }
    }

    public static void main(String[] args) {
        // Create Windows application
        System.out.println("Creating Windows application:");
        GUIFactory windowsFactory = new WindowsFactory();
        Application windowsApp = new Application(windowsFactory);
        windowsApp.paint();

        System.out.println("\nCreating Mac application:");
        GUIFactory macFactory = new MacFactory();
        Application macApp = new Application(macFactory);
        macApp.paint();

        // The client code works with any concrete factory type
        System.out.println("\nAbstract Factory allows creating families of related objects");
        System.out.println("without specifying concrete classes");
    }
}