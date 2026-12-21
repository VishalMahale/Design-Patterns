package abstractfactorypattern;

import factorypattern.Notification;

public interface NotificationFactory {

    Notification createNotification();

    Template createTemplate();
}
