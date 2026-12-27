package behavioral.strategy;

public class CryptoPayment implements PaymentStrategy {
    private final String walletAddress;
    private final String currency;
    private int payments = 0;

    CryptoPayment(String walletAddress, String currency) {
        this.walletAddress = walletAddress;
        this.currency = currency;
    }

    private boolean validate() {
        return walletAddress.length() >= 26;
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!validate()) {
            return new PaymentResult(false, "", "Invalid wallet address");
        }
        payments++;
        return new PaymentResult(true, "CRYPTO-" + payments, "Sent "
                + Money.format(amount) + " in " + currency + " to wallet "
                + walletAddress.substring(0, 8));
    }
}
