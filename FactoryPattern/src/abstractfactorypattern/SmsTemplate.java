package abstractfactorypattern;

public class SmsTemplate implements Template{
    @Override
    public void format() {
        System.out.println("SMS Formatted.");
    }
}
