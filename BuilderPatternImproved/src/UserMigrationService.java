public class UserMigrationService {

    public void migrateUser(){
        User user = new User.UserBuilder().setName("Vishal").setAge(24).setEmail("vishu@gmail.com").build();
        System.out.println(user + " has been migrated.");
    }
}
