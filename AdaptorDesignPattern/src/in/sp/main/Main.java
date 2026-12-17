package in.sp.main;

import in.sp.main.adapter.INRPaymentProcessor;
import in.sp.main.legacy.LegacyPayClient;
import in.sp.main.payment.PaymentProcessor;
import in.sp.main.service.CheckOutService;

public class Main {

    public static void main(String[] args) {
        LegacyPayClient legacyPayClient = new LegacyPayClient();
        PaymentProcessor inrPaymentProcessor = new INRPaymentProcessor(legacyPayClient);
        CheckOutService checkOutService = new CheckOutService(inrPaymentProcessor);

        checkOutService.pay(499.50);
        checkOutService.pay(1250.00);
    }
}
