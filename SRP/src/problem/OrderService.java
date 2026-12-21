package problem;

public class OrderService {

    public void createOrder(){
        System.out.println("Order Created Successfully.");
    }

    public void cancelOrder(){
        System.out.println("Order Cancelled Successfully.");
    }

    public void mailSender(){
        System.out.println("Mail Sent Successfully.");

    }

    public void printGSTInvoice(){
        System.out.println("GST Invoice printed Successfully.");
    }
    //In this code architecture the problem is that the class has so many responsibilities.
    //Suppose tomorrow there is logic change in mailSending or printing GST Invoice we will have to change this class.
    //which is not good for createOrder and cancelOrder. Because it can unintentionally hamper the functionality of these methods or class.
    //These services will also need to be tested. if they are in the same class.
}


