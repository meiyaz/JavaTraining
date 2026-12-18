package structural;

interface Notifier {
    String send(String message);
}

class EmailNotifier implements Notifier {
    @Override
    public String send(String message) {
        return "Email: " + message;
    }
}

abstract class NotifierDecorator implements Notifier {
    protected final Notifier wrapped;

    protected NotifierDecorator(Notifier wrapped) {
        this.wrapped = wrapped;
    }
}

class SmsDecorator extends NotifierDecorator {
    SmsDecorator(Notifier wrapped) {
        super(wrapped);
    }

    @Override
    public String send(String message) {
        return wrapped.send(message) + " | SMS: " + message;
    }
}

class SlackDecorator extends NotifierDecorator {
    SlackDecorator(Notifier wrapped) {
        super(wrapped);
    }

    @Override
    public String send(String message) {
        return wrapped.send(message) + " | Slack: " + message;
    }
}

public class DecoratorPattern {
    public static void main(String[] args) {
        Notifier notifier = new SlackDecorator(new SmsDecorator(new EmailNotifier()));
        System.out.println(notifier.send("Class starts at 9 AM"));
    }
}
