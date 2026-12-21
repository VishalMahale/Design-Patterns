package lspproblem;

public class UPI implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment done by UPI.");
    }

    @Override
    public void refund() {
        System.out.println("Refund done to UPI.");
    }
}
