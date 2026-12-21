public class UserCreationService {

    public void createUser(){

        UserBuilder userBuilder = new UserBuilder().setName("Vishal").setAge(24);
        User user = new User(userBuilder);
        System.out.println(user.toString() + " has been created.");
    }
}
