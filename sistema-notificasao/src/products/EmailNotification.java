package products;



public class EmailNotification implements Notification {
    @Override
    public void send(String message) {
        System.out.println("[EMAIL] Enviando mensagem: " + message);
    }

    }