package abstractfactorypattern;

public class SmsNotification implements Notification {
    @Override
    public void send() {
        System.out.println("SMS has been sent.");
    }
}
