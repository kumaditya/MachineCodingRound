package in.sp.main.observer;

public class WhatsAppNotificationObserver implements Observer {

    private final String whatsAppNumber;

    public WhatsAppNotificationObserver(String whatsAppNumber) {
        this.whatsAppNumber = whatsAppNumber;
    }

    @Override
    public void sendNotification(String productName, String message) {
        System.out.println("[WhatsApp to " + whatsAppNumber + "] Product: " + productName + " - " + message);
    }
}
