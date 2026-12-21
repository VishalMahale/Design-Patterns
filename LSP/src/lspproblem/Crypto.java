package lspproblem;

public class Crypto implements Payment{
    @Override
    public void pay() {
        System.out.println("Payment done by Crypto.");
    }

    @Override
    public void refund() {
        throw new UnsupportedOperationException("Refund not supported in Crypto.");
    }
}
