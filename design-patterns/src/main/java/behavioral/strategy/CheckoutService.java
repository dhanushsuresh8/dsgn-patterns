package behavioral.strategy;

public class CheckoutService {
    private PaymentStrategy strategy;

    CheckoutService(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    // switch the payment method at run time
    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public PaymentResult checkout(double amount) {
        System.out.println("Processing " + Money.format(amount) + " payment...");
        PaymentResult result = strategy.pay(amount);
        if (result.success()) {
            System.out.println("  OK: " + result.message() + " (ID: "
                    + result.transactionId() + ")");
        } else {
            System.out.println("  FAILED: " + result.message());
        }
        return result;
    }
}
