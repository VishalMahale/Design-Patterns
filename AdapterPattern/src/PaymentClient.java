public class PaymentClient {

    private PaymentService paymentService;
    PaymentClient(PaymentService paymentService){
        this.paymentService = paymentService;
    }
    public void pay(int amount, int customerId){
        String result = paymentService.pay(amount, customerId);
        if(result.equals("SUCCESS")){
            System.out.println("Payment done successfully.");
        }
        else{
            System.out.println("Payment Failed.");
        }
    }
}
