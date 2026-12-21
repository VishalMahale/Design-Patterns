package ispproblem;

public class Developer implements Employee{

    @Override
    public void code() {
        System.out.println("Developer codes.");
    }

    @Override
    public void test() {
        System.out.println("Developer tests.");
    }

    @Override
    public void deploy() {
        throw new UnsupportedOperationException("Developer does not deploy.");
    }
}
