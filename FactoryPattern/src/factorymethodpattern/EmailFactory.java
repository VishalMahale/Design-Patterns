package factorymethodpattern;

import factorypattern.EmailNotification;
import factorypattern.Notification;

public class EmailFactory implements NotificationFactory{
    @Override
    public Notification createNotification() {
        return new EmailNotification();
    }
}
