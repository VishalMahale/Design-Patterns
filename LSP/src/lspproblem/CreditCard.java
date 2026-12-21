package lspproblem;

public class CreditCard implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment done by CreditCard.");
    }

    @Override
    public void refund() {
        System.out.println("Refund done to CreditCard.");
    }
}
