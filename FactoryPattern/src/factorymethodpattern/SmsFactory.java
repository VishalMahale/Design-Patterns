package factorymethodpattern;

import factorypattern.Notification;
import factorypattern.SmsNotification;

public class SmsFactory implements NotificationFactory{
    @Override
    public Notification createNotification() {
        return new SmsNotification();
    }
}
