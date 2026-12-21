public class PushNotification extends Notification{

    PushNotification(CompressionStrategy compressionStrategy, EncryptionStrategy encryptionStrategy){
        super(compressionStrategy,encryptionStrategy);
    }
    @Override
    void send() {
        System.out.println("Notification Pushed.");
    }
}
