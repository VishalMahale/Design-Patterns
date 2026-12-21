public class LoginService {
        public void loginUser(String name, String email){
            User user = new User.UserBuilder().setName("name").setEmail(email).build();
            System.out.println(user + " has logged in.");
    }
}
