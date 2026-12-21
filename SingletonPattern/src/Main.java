//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


//        Calculator c1 = Calculator.createInstance();
//        c1.a = 5;
//        c1.b = 10;
//        Calculator c2 = Calculator.createInstance();
//        c2.a = 50;
//        c2.b = 15;
//        System.out.println(c1.sum());
//        System.out.println(c2.sum());

        Thread t1 = new Thread(()->{
            Calculator.createInstance();
        });
        Thread t2 = new Thread(()->{
            Calculator.createInstance();
        });
        t1.start();
        t2.start();
    }
}

//In this example we have done step by step implementation of Singleton Pattern
//1. Eager Loading - where we have created object of Calculator even before createInstance method was called.
//2. Lazy Loading - Here, we have just declared the object, but created it inside createInstance method.
//We have kept a null check pointer in createInstance method, so that the object is not created twice if it is already created. If it already created earlier then just return the object.
//3. Multithreading Issue: Suppose, two threads simultaneously call the createInstance method then two objects might get created, which will break the singleton pattern.
//To avoid that we can put synchronized keyword before the method, so that only one thread will acquire the lock at a time.
//So, if one thread is running the method at one time, then with the first thread object will be created.
//When second thread will run the method, first thread had already created object. So, the method will just return the already created object.
//4. Here , the catch is once the object is created, we do not want threads to wait while calling createInstance method.
//We wanted synchronization so that two object will not get created by two threads simultaneously. But, once we have created one object. The null check condition is never going to be true and object is never going to be created again after that.
//So, We have done changes in createInstance method, so that once the object is created we do not need synchronization. Because even if multiple threads call the createInstance method simultaneously, once the object is created, the method is going to return the already created object only.