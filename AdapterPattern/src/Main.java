//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //It is a structural design pattern that allows two incompatible systems or interfaces to work together.

        //Client -> Target Class -> 3rd Party Class
        //PaymentClient ->PaymentService -> PayPalGateway
        PaymentClient paymentClient = new PaymentClient(new RazorPayGatewayAdapter(new RazorPayGateway()));
        paymentClient.pay(200, 3333);

        PaymentClient paymentClient1 = new PaymentClient(new RazorPayGatewayAdapter(new RazorPayGateway()));
        paymentClient1.pay(500,444);

        //Here, we have created PayPalGatewayAdapter and RazorPayGatewayAdapter classes implementing PaymentService interface.
        //And overridden the pay method and then used the 3rd party class(PayPalGateway,RazorPayGateway) function inside the pay method.
        //So that, we don't have to change code in payment service if any change is there in 3rd Party class or any other 3rd party class is created.
        //We can just create another third party class and its adapter class implementing the PaymentService interface.
        //So that, we can just plug and play whatever 3rd party class we want to integrate with.

    }
}