package in.sp.main;

import in.sp.main.observable.ProductService;
import in.sp.main.observer.EmailNotificationObserver;
import in.sp.main.observer.Observer;
import in.sp.main.observer.SmsNotificationObserver;
import in.sp.main.observer.WhatsAppNotificationObserver;

public class Main {

    public static void main(String[] args) {
        ProductService productService = new ProductService();

        Observer smsObserver = new SmsNotificationObserver("+91-9876543210");
        Observer emailObserver = new EmailNotificationObserver("customer@example.com");
        Observer whatsAppObserver = new WhatsAppNotificationObserver("+91-9876543210");

        productService.subscribe(smsObserver);
        productService.subscribe(emailObserver);
        productService.subscribe(whatsAppObserver);

        productService.addProduct("iPhone 17 Pro", 1199.99);
        System.out.println();

        productService.updateStock("iPhone 17 Pro", 25);
        System.out.println();

        // Unsubscribe SMS notifications and trigger another update
        productService.unsubscribe(smsObserver);
        productService.updatePrice("iPhone 17 Pro", 1099.99);
    }
}
