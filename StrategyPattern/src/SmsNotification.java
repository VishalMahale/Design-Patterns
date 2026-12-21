public class SmsNotification extends Notification{
    SmsNotification(CompressionStrategy compressionStrategy, EncryptionStrategy encryptionStrategy) {
        super(compressionStrategy, encryptionStrategy);
    }

    @Override
    void send() {
        System.out.println("SMS sent.");
    }
}
