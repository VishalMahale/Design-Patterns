package factorypattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        OrderService orderService = new OrderService();
        orderService.sendNotification();
    }
}

//Here we have switched the object creation logic to NotificationFactory by following Factory Pattern.
//Factory Pattern: It is a design pattern which is used to create objects without exposing the object creation logic to the clients.