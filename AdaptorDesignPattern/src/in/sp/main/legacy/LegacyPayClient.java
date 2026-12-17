package in.sp.main.legacy;

public class LegacyPayClient {

    public void makePayment(double amountInPaise, String currencyCode) {
        System.out.printf(
                "LegacyPayClient: Processing payment of %.2f paise in currency %s%n",
                amountInPaise,
                currencyCode
        );
    }
}
