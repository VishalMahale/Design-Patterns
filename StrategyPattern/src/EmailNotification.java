public class EmailNotification extends Notification{

    EmailNotification(CompressionStrategy compressionStrategy, EncryptionStrategy encryptionStrategy){
        super(compressionStrategy,encryptionStrategy);
    }
    @Override
    void send() {
        System.out.println("Email Sent.");
    }

}
