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
    }
}