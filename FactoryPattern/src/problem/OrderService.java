package problem;

public class OrderService {

    private Notification notification;
    public void sendNotification(String type){
        if(type.equals("SMS")){
            notification = new SmsNotification();
        }else if(type.equals("Email")){
            notification = new EmailNotification();
        }else{
            System.out.println("Invalid Type");
        }
        notification.send();
    }

}
//Here the problem is that we are creating objects in the client. However, clients job is to send notification and not to create objects.
//Rather we should have separate factory class for creating objects.
//Client should not have object creation logic. It will break the Single Responsibility Principle.