package problem;

public class PaymentService {

    public void processPayment(String paymentType){
        switch (paymentType) {
            case "UPI" -> System.out.println("Payment done by UPI.");
            case "Net-Banking" -> System.out.println("Payment done by NetBanking.");
            case "CreditCard" -> System.out.println("Payment done by CreditCard.");
        }

    }
}
//What is the problem?
//Suppose we want to introduce another payment option, such as PayPal.
//We would need to modify the existing PaymentService class and add another case to the switch statement.
//This creates two problems:
//1.Modification of existing code: Every time we introduce a new payment option, we need to modify the existing class.
//2.Risk of breaking existing functionality: While modifying the switch statement, we might accidentally introduce bugs that affect existing payment methods, such as UPI or Credit Card payments.
//As the number of payment options increases, the class becomes harder to maintain and test.

//Solution: in ocpsolution package