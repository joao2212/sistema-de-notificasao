package products;

public class PushNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("[PUSH] Enviando mensagem: " + message);
    }
}