public class PayPalGatewayAdapter implements PaymentService{

    private PayPalGateway payPalGateway;
    PayPalGatewayAdapter(PayPalGateway payPalGateway){
        this.payPalGateway = payPalGateway;
    }
    @Override
    public String pay(int amount, int customerId) {
        boolean res = payPalGateway.doPayment(Double.valueOf(amount), customerId);
        if(res){
            return "SUCCESS";
        }
        return "FAILED";
    }
}
