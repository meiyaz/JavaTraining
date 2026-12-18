package com.training.basics;

/**
 * Enums in Java
 */
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}

enum Season {
    SPRING(20), SUMMER(35), AUTUMN(25), WINTER(10);
    
    private int temperature;
    
    Season(int temperature) {
        this.temperature = temperature;
    }
    
    public int getTemperature() {
        return temperature;
    }
}

enum Status {
    ACTIVE("Running"), INACTIVE("Stopped"), PAUSED("Paused");
    
    private String description;
    
    Status(String description) {
        this.description = description;
    }
    
    public String getDescription() {
        return description;
    }
}

public class Enums {

    public static void main(String[] args) {
        System.out.println("=== Enums ===\n");
        
        // Simple enum
        Day today = Day.WEDNESDAY;
        System.out.println("Today: " + today);
        
        // Iterate through enum
        System.out.println("\nDays of week:");
        for (Day day : Day.values()) {
            System.out.println("- " + day);
        }
        
        // Enum with fields and methods
        System.out.println("\nSeasons:");
        for (Season season : Season.values()) {
            System.out.println(season + ": " + season.getTemperature() + "Â°C");
        }
        
        // Enum switch
        System.out.println("\nStatus check:");
        Status current = Status.ACTIVE;
        switch (current) {
            case ACTIVE:
                System.out.println("System is " + current.getDescription());
                break;
            case INACTIVE:
                System.out.println("System is " + current.getDescription());
                break;
            default:
                System.out.println("Unknown status");
        }
    }
}

