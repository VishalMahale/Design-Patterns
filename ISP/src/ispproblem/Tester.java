package ispproblem;

public class Tester implements Employee{
    @Override
    public void code() {
        throw  new UnsupportedOperationException("Tester does not code.");
    }

    @Override
    public void test() {
        System.out.println("Tester tests.");
    }

    @Override
    public void deploy() {
        throw new UnsupportedOperationException("Tester does not deploy.");
    }
}
