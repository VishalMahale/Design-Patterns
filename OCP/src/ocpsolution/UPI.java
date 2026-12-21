package ocpsolution;

public class UPI implements PaymentService{
    @Override
    public void processPayment() {
        System.out.println("Payment done by UPI.");
    }
}
