package creational;

/**
 * Factory Pattern - Object creation
 */
interface Animal {
    void sound();
}

class Dog implements Animal {
    @Override
    public void sound() {
        System.out.println("Woof!");
    }
}

class Cat implements Animal {
    @Override
    public void sound() {
        System.out.println("Meow!");
    }
}

class Bird implements Animal {
    @Override
    public void sound() {
        System.out.println("Tweet!");
    }
}

class AnimalFactory {
    public static Animal createAnimal(String type) {
        return switch (type.toLowerCase()) {
            case "dog" -> new Dog();
            case "cat" -> new Cat();
            case "bird" -> new Bird();
            default -> throw new IllegalArgumentException("Unknown animal: " + type);
        };
    }
}

public class FactoryPattern {
    public static void main(String[] args) {
        System.out.println("=== Factory Pattern ===\n");
        
        Animal dog = AnimalFactory.createAnimal("dog");
        Animal cat = AnimalFactory.createAnimal("cat");
        Animal bird = AnimalFactory.createAnimal("bird");
        
        dog.sound();
        cat.sound();
        bird.sound();
    }
}
