package in.sp.main.observer;

public class SmsNotificationObserver implements Observer {

    private final String phoneNumber;

    public SmsNotificationObserver(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void sendNotification(String productName, String message) {
        System.out.println("[SMS to " + phoneNumber + "] Product: " + productName + " - " + message);
    }
}
