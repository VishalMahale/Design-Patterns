package ispproblem;

public class DevOpsEngineer implements  Employee{
    @Override
    public void code() {
        throw new UnsupportedOperationException("DevOpsEngineer does not code.");
    }

    @Override
    public void test() {
        throw  new UnsupportedOperationException("DevOpsEngineer does not test.");
    }

    @Override
    public void deploy() {
        System.out.println("DevOpsEngineer deploy the code.");
    }
}
