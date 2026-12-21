package dipsolution;

public class MySqlDB implements Database{
    @Override
    public void save(String user) {
        System.out.println("User " + user + " saved in MySqlDB.");
    }
}
