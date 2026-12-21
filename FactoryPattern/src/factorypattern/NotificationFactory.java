package factorypattern;

public class NotificationFactory {

    public static Notification getNotification(String type){
        if(type.equals("SMS")){
            return new SmsNotification();
        }
        else if(type.equals("Email")){
            return new EmailNotification();
        }
        throw new IllegalArgumentException("Invalid type.");
    }
}
