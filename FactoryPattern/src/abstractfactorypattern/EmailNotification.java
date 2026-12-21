package abstractfactorypattern;

public class EmailNotification implements Notification {
    @Override
    public void send() {
        System.out.println("Email has been delivered.");
    }
}
