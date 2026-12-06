package in.sp.main.observable;

import in.sp.main.observer.Observer;

import java.util.ArrayList;
import java.util.List;

public class ProductService implements Observable {

    private final List<Observer> observers = new ArrayList<>();

    @Override
    public void subscribe(Observer observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers(String productName, String message) {
        for (Observer observer : observers) {
            observer.sendNotification(productName, message);
        }
    }

    public void addProduct(String productName, double price) {
        System.out.println("ProductService: New product added -> " + productName + " ($" + price + ")");
        notifyObservers(productName, "New product launched at $" + price);
    }

    public void updateStock(String productName, int stockCount) {
        System.out.println("ProductService: Stock updated -> " + productName + " (qty: " + stockCount + ")");
        if (stockCount > 0) {
            notifyObservers(productName, "Back in stock! " + stockCount + " units available.");
        }
    }

    public void updatePrice(String productName, double newPrice) {
        System.out.println("ProductService: Price updated -> " + productName + " ($" + newPrice + ")");
        notifyObservers(productName, "Price updated to $" + newPrice);
    }
}
