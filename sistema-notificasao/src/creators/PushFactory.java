package creators;

import products.PushNotification;


public class PushFactory implements NotificationFactory {
    @Override
    public PushNotification createNotification() {
        return new PushNotification();
    }
}