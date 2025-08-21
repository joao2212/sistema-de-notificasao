
import creators.EmailFactory;
import creators.NotificationFactory;
import creators.PushFactory;
import creators.SMSFactory;
import products.EmailNotification;
import products.SMSNotification;

public class Main {
    public static void main(String[] args) {
        NotificationFactory emailFactory = new EmailFactory();
        EmailNotification email = emailFactory.createNotification();
        email.send("Bem-vindo ao sistema por Email!");

        NotificationFactory smsFactory = new SMSFactory();
        EmailNotification sms = smsFactory.createNotification();
        sms.send("Seu código SMS é 1234.");

        NotificationFactory pushFactory = new PushFactory();
        EmailNotification push = pushFactory.createNotification();
        push.send("Você tem uma nova notificação push!");
    }
}