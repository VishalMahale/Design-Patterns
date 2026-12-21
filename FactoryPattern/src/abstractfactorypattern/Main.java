package abstractfactorypattern;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        OrderService orderService = new OrderService();
        orderService.sendNotification();

        DeliveryService deliveryService = new DeliveryService();
        deliveryService.sendNotification();
    }
}

//Here we have switched the object creation logic to Factory Classes.
//Abstract Factory Pattern: It is a Design pattern which provides an interface for creating families of objects without specifying their concrete classes.