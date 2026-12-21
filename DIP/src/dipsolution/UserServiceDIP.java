package dipsolution;

public class UserServiceDIP {

    private final Database database;

    UserServiceDIP(Database database){
        this.database = database;
    }

    public void saveUser(String user){
        database.save(user);
    }
}
//Here, if number of databases increase then we do not need to modify this class UserServiceDIP. As it is loosely coupled now.
//Whatever child class object of Database interface is passed in constructor, its method will be called. we can create as many classes for multiple databases and pass its objects in UserServiceDIP constrcutor. We do not need to change the UserServiceDIP Class.
