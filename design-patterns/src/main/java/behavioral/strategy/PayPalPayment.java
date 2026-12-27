package behavioral.strategy;

public class PayPalPayment implements PaymentStrategy {
    private final String email;
    private int payments = 0;

    PayPalPayment(String email) {
        this.email = email;
    }

    private boolean validate() {
        return email.contains("@") && email.contains(".");
    }

    @Override
    public PaymentResult pay(double amount) {
        if (!validate()) {
            return new PaymentResult(false, "", "Invalid PayPal email");
        }
        payments++;
        return new PaymentResult(true, "PP-" + payments, "Charged "
                + Money.format(amount) + " to PayPal account " + email);
    }
}
