package com.training.designpatterns.behavioral;

/**
 * Chain of Responsibility Pattern
 * Allows passing requests along a chain of handlers
 */
public class ChainOfResponsibilityPattern {

    // Handler interface
    static abstract class Handler {
        protected Handler nextHandler;

        public void setNextHandler(Handler nextHandler) {
            this.nextHandler = nextHandler;
        }

        public abstract void handleRequest(Request request);
    }

    // Concrete handlers
    static class Level1Support extends Handler {
        @Override
        public void handleRequest(Request request) {
            if (request.getLevel() == 1) {
                System.out.println("Level 1 Support: Handling request level " + request.getLevel());
            } else if (nextHandler != null) {
                System.out.println("Level 1 Support: Passing to next handler");
                nextHandler.handleRequest(request);
            } else {
                System.out.println("Level 1 Support: Cannot handle request level " + request.getLevel());
            }
        }
    }

    static class Level2Support extends Handler {
        @Override
        public void handleRequest(Request request) {
            if (request.getLevel() == 2) {
                System.out.println("Level 2 Support: Handling request level " + request.getLevel());
            } else if (nextHandler != null) {
                System.out.println("Level 2 Support: Passing to next handler");
                nextHandler.handleRequest(request);
            } else {
                System.out.println("Level 2 Support: Cannot handle request level " + request.getLevel());
            }
        }
    }

    static class Level3Support extends Handler {
        @Override
        public void handleRequest(Request request) {
            if (request.getLevel() == 3) {
                System.out.println("Level 3 Support: Handling request level " + request.getLevel());
            } else {
                System.out.println("Level 3 Support: Cannot handle request level " + request.getLevel());
            }
        }
    }

    // Request class
    static class Request {
        private int level;
        private String description;

        public Request(int level, String description) {
            this.level = level;
            this.description = description;
        }

        public int getLevel() { return level; }
        public String getDescription() { return description; }
    }

    public static void main(String[] args) {
        // Create handlers
        Handler level1 = new Level1Support();
        Handler level2 = new Level2Support();
        Handler level3 = new Level3Support();

        // Set up chain
        level1.setNextHandler(level2);
        level2.setNextHandler(level3);

        // Test requests
        Request[] requests = {
            new Request(1, "Simple issue"),
            new Request(2, "Medium issue"),
            new Request(3, "Complex issue"),
            new Request(4, "Critical issue") // Cannot be handled
        };

        for (Request request : requests) {
            System.out.println("\nProcessing: " + request.getDescription());
            level1.handleRequest(request);
        }
    }
}