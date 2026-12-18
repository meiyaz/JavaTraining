package com.training.designpatterns.structural;

/**
 * Composite Pattern
 * Composes objects into tree structures to represent part-whole hierarchies
 */
public class CompositePattern {

    // Component interface
    interface Employee {
        void showDetails();
        double getSalary();
        void addSubordinate(Employee employee);
        void removeSubordinate(Employee employee);
        java.util.List<Employee> getSubordinates();
    }

    // Leaf class
    static class Developer implements Employee {
        private String name;
        private String position;
        private double salary;

        public Developer(String name, String position, double salary) {
            this.name = name;
            this.position = position;
            this.salary = salary;
        }

        @Override
        public void showDetails() {
            System.out.println("Developer: " + name + " (" + position + ") - $" + salary);
        }

        @Override
        public double getSalary() {
            return salary;
        }

        @Override
        public void addSubordinate(Employee employee) {
            // Leaf cannot have subordinates
            throw new UnsupportedOperationException("Leaf cannot have subordinates");
        }

        @Override
        public void removeSubordinate(Employee employee) {
            // Leaf cannot have subordinates
            throw new UnsupportedOperationException("Leaf cannot have subordinates");
        }

        @Override
        public java.util.List<Employee> getSubordinates() {
            return new java.util.ArrayList<>();
        }
    }

    // Composite class
    static class Manager implements Employee {
        private String name;
        private String position;
        private double salary;
        private java.util.List<Employee> subordinates;

        public Manager(String name, String position, double salary) {
            this.name = name;
            this.position = position;
            this.salary = salary;
            this.subordinates = new java.util.ArrayList<>();
        }

        @Override
        public void showDetails() {
            System.out.println("Manager: " + name + " (" + position + ") - $" + salary);
            System.out.println("  Subordinates:");
            for (Employee subordinate : subordinates) {
                System.out.print("    ");
                subordinate.showDetails();
            }
        }

        @Override
        public double getSalary() {
            double totalSalary = salary;
            for (Employee subordinate : subordinates) {
                totalSalary += subordinate.getSalary();
            }
            return totalSalary;
        }

        @Override
        public void addSubordinate(Employee employee) {
            subordinates.add(employee);
        }

        @Override
        public void removeSubordinate(Employee employee) {
            subordinates.remove(employee);
        }

        @Override
        public java.util.List<Employee> getSubordinates() {
            return subordinates;
        }
    }

    public static void main(String[] args) {
        // Create leaf employees
        Employee dev1 = new Developer("John", "Senior Developer", 80000);
        Employee dev2 = new Developer("Jane", "Developer", 60000);
        Employee dev3 = new Developer("Bob", "Junior Developer", 50000);

        // Create managers
        Employee manager1 = new Manager("Alice", "Engineering Manager", 100000);
        Employee manager2 = new Manager("Charlie", "VP Engineering", 150000);

        // Build hierarchy
        manager1.addSubordinate(dev1);
        manager1.addSubordinate(dev2);
        manager2.addSubordinate(manager1);
        manager2.addSubordinate(dev3);

        // Show organization structure
        System.out.println("Organization Structure:");
        manager2.showDetails();

        System.out.println("\nTotal salary under VP: $" + manager2.getSalary());
        System.out.println("Total salary under Manager: $" + manager1.getSalary());

        System.out.println("\nComposite pattern allows treating individual objects");
        System.out.println("and compositions uniformly");
    }
}