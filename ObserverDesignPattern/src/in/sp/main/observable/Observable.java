package in.sp.main.observable;

import in.sp.main.observer.Observer;

public interface Observable {
    void subscribe(Observer observer);

    void unsubscribe(Observer observer);

    void notifyObservers(String productName, String message);
}
