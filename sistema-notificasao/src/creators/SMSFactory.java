package creators;


import products.SMSNotification;

public class SMSFactory implements NotificationFactory {
    @Override
    public SMSNotification createNotification() {
        return new SMSNotification();
    }
}