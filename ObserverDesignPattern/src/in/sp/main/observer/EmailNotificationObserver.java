package in.sp.main.observer;

public class EmailNotificationObserver implements Observer {

    private final String email;

    public EmailNotificationObserver(String email) {
        this.email = email;
    }

    @Override
    public void sendNotification(String productName, String message) {
        System.out.println("[Email to " + email + "] Product: " + productName + " - " + message);
    }
}
