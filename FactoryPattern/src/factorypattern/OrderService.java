package factorypattern;

public class OrderService {

    private Notification notification = NotificationFactory.getNotification("Email");
    public void sendNotification(){
        notification.send();
    }

}
//Here the problem is that we are creating objects in the client. However, clients job is to send notification and not to create objects.
//Rather we should have separate factory class for creating objects.
//Client should not have object creation logic. It will break the Single Responsibility Principle.