package creators;

import products.EmailNotification;

public interface NotificationFactory {
    EmailNotification createNotification();
}