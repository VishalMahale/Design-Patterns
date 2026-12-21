public class User {
    private String name;
    private int age;
    private String email;

    public User(UserBuilder userBuilder){
        this.name = userBuilder.name;
        this.age = userBuilder.age;
        this.email = userBuilder.email;
    }

    @Override
    public String toString(){
        return "User{name - " + name + " age - " + age + " email - " + email + "}";
    }
}
