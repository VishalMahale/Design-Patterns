public class RazorPayGatewayAdapter implements PaymentService{

    private RazorPayGateway razorPayGateway;
    RazorPayGatewayAdapter(RazorPayGateway razorPayGateway){
        this.razorPayGateway = razorPayGateway;
    }
    @Override
    public String pay(int amount, int customerId) {
        String result = razorPayGateway.performPayment(Double.valueOf(amount),Double.valueOf(customerId));
        if(result.equals("PaymentDone")){
            return "SUCCESS";
        }
        return "FAILED";
    }
}
