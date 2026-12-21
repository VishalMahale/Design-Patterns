package ocpsolution;

public class PayPal implements PaymentService{
    @Override
    public void processPayment() {
        System.out.println("Payment done by PayPal.");
    }
}
