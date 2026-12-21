public class UPI implements Payment{

    @Override
    public void refund() {
        System.out.println("Refund done to UPI.");
    }

    @Override
    public void pay() {
        System.out.println("Payment done by UPI.");
    }
}
