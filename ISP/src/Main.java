//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.println("ISP : Interface Segregation Principle.");
        //ISP : Interface Segregation Principle.
        //A class should not be forced to implement the methods which it does not use or support.
        //Instead of creating one large interface, we should create smaller and more specific interfaces.
        //Here, the Problem is that Interface is big and has many methods and individual child classes are implementing it.
        //But, The child classes are not using all the methods in interface. We are trying to force them to use them, which is wrong. We need to use ISP.
        //So, We need to make the interfaces smaller and more specific.
    }
}