public class Calculator {
    int a;
    int b;
    //private static Calculator calculator  = new Calculator();  --Eager Loading Implementation
    private static Calculator calculator;  //Lazy Loading Approach
    private Calculator(){
        System.out.println("Instance Created.");
    }
    public int sum(){
        return a+b;
    }

    public static Calculator createInstance(){
        if(calculator == null){
            synchronized (Calculator.class){
                if(calculator == null){
                    calculator = new Calculator();
                }
            }
        }
        return calculator;
        //We have made this method Thread Safe. If multiple threads try to create instance at the same time, then it will still create one object only.
    }
}
