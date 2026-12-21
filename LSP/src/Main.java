import lspproblem.*;

import java.util.ArrayList;
import java.util.List;


public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        ArrayList<Payment> PaymentList = new ArrayList<>(List.of(new CreditCard(),new UPI()));
        for(Payment p : PaymentList){
            paymentService.processPayment(p);
        }
    }
}
//Here, the problem is that if we add crypto to the payment list then it is throwing error. Because, Crypto does not support refund, which is a method in Payment interface to which it is implementing and it is breaking the contract.
//According to LSP, We should be able to replace the parent class with the child class. But here, we are not able to replace Crypto with Payment.
//Because processPayment in Payment Service(client) is expecting Payment. It does not know the child implementations of the Payment.
//The contract trusts that it will receive Payment. But, Crypto is not implementing the refund method of Payment.
//Hence, we are not able to replace the Payment in processPayment with Crypto. So, it is breaking the contract.
//LSP is breaking.
//Liskov Substitution Principle