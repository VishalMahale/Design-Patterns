package factorymethodpattern;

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

//Factory Method Pattern: It defines an interface for creating objects, and allows subclasses to decide which concrete object to create.