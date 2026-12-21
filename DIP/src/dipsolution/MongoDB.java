package dipsolution;

public class MongoDB implements Database{
    @Override
    public void save(String user) {
        System.out.println("User " + user + " saved in MongoDB.");
    }
}
