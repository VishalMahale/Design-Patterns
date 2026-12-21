//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Suppose there is one interface 'Notification' which has below 3 methods:
        //1. send()
        //2. compress()
        //3. encrypt()
        //There are 3 child classes
        //1. SmsNotification
        //2. PushNotification
        //3. EmailNotification
        //Now, send method has different logic for each child class
        //But, SmsNotification and PushNotification have same encrypt logic of AES and EmailNotification has different encrypt logic RSA.
        //Here, we can think that we can use interface segregation example.
        //But, what will we do when SmsNotification and EmailNotification have same compress logic Zip but PushNotification has different compress logic GZIP.
        //So, Here we will use Strategy Pattern
        //Look at the implementation you will understand it.

        EmailNotification emailNotification = new EmailNotification(new ZipCompression(), new RSAEncryption());
        emailNotification.send();
        emailNotification.compress();
        emailNotification.encrypt();

        PushNotification pushNotification = new PushNotification(new GZipCompression(), new AESEncryption());
        pushNotification.send();
        pushNotification.compress();
        pushNotification.encrypt();

        SmsNotification smsNotification = new SmsNotification(new ZipCompression(), new AESEncryption());
        smsNotification.send();
        smsNotification.compress();
        smsNotification.encrypt();

    }
}