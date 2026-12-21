public abstract class Notification{

    private CompressionStrategy compressionStrategy;
    private EncryptionStrategy encryptionStrategy;
    Notification(CompressionStrategy compressionStrategy, EncryptionStrategy encryptionStrategy){
        this.compressionStrategy = compressionStrategy;
        this.encryptionStrategy = encryptionStrategy;
    }
    abstract void send();

    void compress(){
        compressionStrategy.compress();
    }

    void encrypt(){
        encryptionStrategy.encrypt();
    }
}
