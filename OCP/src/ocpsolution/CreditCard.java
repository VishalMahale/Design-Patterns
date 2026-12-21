package ocpsolution;

public class CreditCard implements PaymentService{
    @Override
    public void processPayment() {
        System.out.println("Payment done by Credit Card.");
    }
}
