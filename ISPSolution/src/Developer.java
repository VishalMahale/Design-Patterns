public class Developer implements Code,Test{
    @Override
    public void code() {
        System.out.println("Developer codes.");
    }

    @Override
    public void test() {
        System.out.println("Developer tests.");
    }
}
