package com.training.designpatterns.structural;

/**
 * Facade Pattern
 * Provides a simplified interface to a complex subsystem
 */
public class FacadePattern {

    // Complex subsystem classes
    static class CPU {
        public void freeze() {
            System.out.println("CPU: Freezing processor");
        }

        public void jump(long position) {
            System.out.println("CPU: Jumping to position " + position);
        }

        public void execute() {
            System.out.println("CPU: Executing instructions");
        }
    }

    static class Memory {
        public void load(long position, byte[] data) {
            System.out.println("Memory: Loading data at position " + position);
        }
    }

    static class HardDrive {
        public byte[] read(long lba, int size) {
            System.out.println("HardDrive: Reading " + size + " bytes from sector " + lba);
            return new byte[size]; // Mock data
        }
    }

    // Facade class
    static class ComputerFacade {
        private CPU cpu;
        private Memory memory;
        private HardDrive hardDrive;

        public ComputerFacade() {
            this.cpu = new CPU();
            this.memory = new Memory();
            this.hardDrive = new HardDrive();
        }

        // Simplified interface for booting computer
        public void startComputer() {
            System.out.println("Starting computer...");
            cpu.freeze();
            memory.load(0, hardDrive.read(0, 1024));
            cpu.jump(0);
            cpu.execute();
            System.out.println("Computer started successfully!");
        }

        // Simplified interface for shutting down
        public void shutDown() {
            System.out.println("Shutting down computer...");
            cpu.freeze();
            System.out.println("Computer shut down successfully!");
        }
    }

    public static void main(String[] args) {
        ComputerFacade computer = new ComputerFacade();

        // Client uses simple interface instead of dealing with complex subsystems
        computer.startComputer();

        System.out.println("\nDoing some work...\n");

        computer.shutDown();

        System.out.println("\nFacade pattern provides a simplified interface");
        System.out.println("to a complex subsystem");
    }
}