package in.sp.main.adapter;

import in.sp.main.legacy.LegacyPayClient;
import in.sp.main.payment.PaymentProcessor;

public class INRPaymentProcessor implements PaymentProcessor {

    private final LegacyPayClient legacy;

    public INRPaymentProcessor(LegacyPayClient legacy) {
        if (legacy == null) {
            throw new IllegalArgumentException("LegacyPayClient must not be null");
        }
        this.legacy = legacy;
    }

    @Override
    public void pay(double amount) {
        double amountInPaise = amount * 100;
        legacy.makePayment(amountInPaise, "INR");
    }
}
