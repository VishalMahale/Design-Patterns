public class PaymentService {

    public void processPayment(Payment payment){
        payment.pay();
        payment.refund();
    }
    public void processPayment(NonRefundablePayment payment){
        payment.pay();
    }
}
