package creators;

import products.EmailNotification;

public class EmailFactory implements NotificationFactory {
    @Override
    public EmailNotification createNotification() {
        return new EmailNotification();
    }
}