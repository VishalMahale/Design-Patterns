public class Crypto implements NonRefundablePayment{
    @Override
    public void pay() {
        System.out.println("Payment done by Crypto.");
    }
}
