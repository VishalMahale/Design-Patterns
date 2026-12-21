package ocpsolution;

public class NetBanking implements PaymentService{
    @Override
    public void processPayment() {
        System.out.println("Payment done by Net-Banking.");
    }
}
