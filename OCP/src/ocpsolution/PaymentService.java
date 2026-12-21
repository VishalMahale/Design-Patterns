package ocpsolution;

public interface PaymentService {
    void processPayment();
}

//OCP - Open Closed Principle
//Software entities (classes, modules, methods, etc.) should be open for extension but closed for modification.
//One should be able to add new functionality without changing the already existing and tested code.
//Solution is OCP.
//We can create an Interface named PaymentService with processPayment method. Each Payment method class can implement this interface and provides its own implementation for the processPayment method.
//Now, if we want to introduce a new payment option in the future, we simply create another class that implements the Payment interface.
//eg. Paypal
