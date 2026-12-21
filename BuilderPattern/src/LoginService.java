public class LoginService {
        public void loginUser(String name, String email){
            UserBuilder userBuilder = new UserBuilder().setName(name).setEmail(email);
            User user = new User(userBuilder);
            System.out.println(user + " has logged in.");
    }
}
