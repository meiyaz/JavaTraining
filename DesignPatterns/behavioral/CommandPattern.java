package behavioral;

interface Command {
    void execute();
}

class Light {
    void on() {
        System.out.println("Light turned ON");
    }

    void off() {
        System.out.println("Light turned OFF");
    }
}

class LightOnCommand implements Command {
    private final Light light;

    LightOnCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.on();
    }
}

class LightOffCommand implements Command {
    private final Light light;

    LightOffCommand(Light light) {
        this.light = light;
    }

    @Override
    public void execute() {
        light.off();
    }
}

class Remote {
    void press(Command command) {
        command.execute();
    }
}

public class CommandPattern {
    public static void main(String[] args) {
        Light light = new Light();
        Remote remote = new Remote();

        remote.press(new LightOnCommand(light));
        remote.press(new LightOffCommand(light));
    }
}
