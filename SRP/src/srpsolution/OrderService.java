package srpsolution;

public class OrderService {

    public void createOrder(){
        System.out.println("Order Created Successfully.");
    }

    public void cancelOrder(){
        System.out.println("Order Cancelled Successfully.");
    }
}

// SRP: Single Responsibility Principle
//Each class should have only one responsibility.
//Each class should have only one reason to change.
//Here, If any change comes in Mail Service or Document Management then we only need to modify and test these classes.
//Order Service will not be impacted.
//Just because we need to change logic for sending email and document management. We dont need to change in Order Service class.
