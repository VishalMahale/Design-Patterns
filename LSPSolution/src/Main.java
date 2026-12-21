import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        PaymentService paymentService = new PaymentService();
        ArrayList<Payment> paymentList = new ArrayList<>(List.of(new CreditCard(), new UPI()));
        for(Payment p: paymentList){
            paymentService.processPayment(p);
        }

        NonRefundablePayment nonRefundablePayment = new Crypto();
        paymentService.processPayment(nonRefundablePayment);
    }
}

//LSP : Liskov Substitution Principle
//If a child class extends a parent class, then we should be able to replace the parent object with the child object without breaking the application behaviour.
//Here, as we go through the solution, We can see the PaymentService's processPayment method has two variants one taken Payment and other takes NonRefundablePayment and in both the methods we can replace the Parent class Object with the Child class object.
//Payment with the CreditCard and UPI
//NonRefundablePayment with the Crypto
// Hence, it is not breaking the contract with those interfaces.