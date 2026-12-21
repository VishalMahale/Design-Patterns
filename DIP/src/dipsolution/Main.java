package dipsolution;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("DIP: Dependency Inversion Principle.");
        //It states that,
        //High level modules should not depend on low level modules.
        //Both should depend on abstractions.
        //In simpler words,
        //Instead of one class directly depending on another concrete class, we should depend on interfaces.
        //Loosely coupled code is easier to maintain,scale and modify in the future.

        UserServiceDIP userService = new UserServiceDIP(new MongoDB());
        userService.saveUser("Vishal");

    }
}