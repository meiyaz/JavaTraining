package behavioral;

import java.util.ArrayList;
import java.util.List;

interface Subscriber {
    void update(String message);
}

class EmailSubscriber implements Subscriber {
    private final String name;

    EmailSubscriber(String name) {
        this.name = name;
    }

    @Override
    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class CourseChannel {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber subscriber) {
        subscribers.add(subscriber);
    }

    public void publish(String lesson) {
        for (Subscriber subscriber : subscribers) {
            subscriber.update("New lesson published -> " + lesson);
        }
    }
}

public class ObserverPattern {
    public static void main(String[] args) {
        CourseChannel channel = new CourseChannel();
        channel.subscribe(new EmailSubscriber("Asha"));
        channel.subscribe(new EmailSubscriber("Ravi"));

        channel.publish("Observer Pattern Basics");
    }
}
