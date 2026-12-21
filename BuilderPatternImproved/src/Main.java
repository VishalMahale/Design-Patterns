//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        LoginService loginService = new LoginService();
        loginService.loginUser("Vishal",
                "vishu@gmail.com");
        UserMigrationService userMigrationService = new UserMigrationService();
        userMigrationService.migrateUser();
        UserCreationService userCreationService = new UserCreationService();
        userCreationService.createUser();

        //Builder Pattern:  It is a design pattern that helps us to create complex objects easily, by keeping the object creation process
        //flexible, readable and maintainable.

        //Builder pattern gives us below advantages:
        //1. Backward Compatibility: meaning that if we change Class Structure and make necessary changes in constructor and builder class, then we do not to make changes in all client classes where User class is getting used. The code will not break.
        //2. It makes object creation flexible, readable.
        //3. We do not need to make as many constructors for different combinations, because we can create object with the fields only with which we want to create object.
        //like, if any client wants only 2 fields for certain object, but the object has 5 fields then we can create the object only with those two fields.
        //In the future, if any new client wants a new field in the object then we can make necessary changes in the class itself, and remaining clients which used the class earlier will still support and code will not break without making any changes inside the clients. Unless the requirement specifies to do so.
    }
}