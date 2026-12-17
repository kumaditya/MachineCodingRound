package in.sp.main.service;

import in.sp.main.payment.PaymentProcessor;

public class CheckOutService {

    private final PaymentProcessor payment;

    public CheckOutService(PaymentProcessor payment) {
        if (payment == null) {
            throw new IllegalArgumentException("PaymentProcessor must not be null");
        }
        this.payment = payment;
    }

    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than zero");
        }
        System.out.printf("CheckOutService: Initiating payment of Rs. %.2f%n", amount);
        payment.pay(amount);
    }
}
