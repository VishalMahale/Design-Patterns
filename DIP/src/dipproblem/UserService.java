package dipproblem;

public class UserService {

    private final MongoDB mongoDB = new MongoDB();
    //Like this
    private final MySqlDB mySqlDB = new MySqlDB();

    public void saveUser(String username){
        mongoDB.save(username);
    }

    public void saveUserInMySql(String username){
        mySqlDB.save(username);
    }


}
//UserService directly depends on concrete database classes like MongoDB and MySqlDB.
//If we want to introduce another database, we need to modify UserService. It is tightly Coupled.
//We need to create and manage objects of different database implementations inside UserService.
//As the number of database implementations increases, the class becomes harder to maintain.
//Tight Coupling: When one class directly depends on specific implementations of another class, changes in those implementations can require changes in the dependent class.
//This violates DIP because the high-level module (UserService) depends directly on low-level modules (MongoDB, MySqlDB) instead of an abstraction.