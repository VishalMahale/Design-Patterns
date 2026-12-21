public class UserMigrationService {

    public void migrateUser(){
        UserBuilder userBuilder = new UserBuilder().setName("Vishal").setAge(24).setEmail("vishu@gmail.com");
        User user = new User(userBuilder);
        System.out.println(user + " has been migrated.");
    }
}
