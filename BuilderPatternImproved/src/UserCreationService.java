public class UserCreationService {

    public void createUser(){

        User user = new User.UserBuilder().setName("Vishal").setAge(22).setEmail("xyz@gmail.com").build();
        System.out.println(user.toString() + " has been created.");
    }
}
