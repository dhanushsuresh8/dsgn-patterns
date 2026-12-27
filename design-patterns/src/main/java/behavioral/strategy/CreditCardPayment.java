package behavioral.strategy;

public class CreditCardPayment implements PaymentStrategy{
    private final String cardNumber;
    private final String expiry;
    private final String cvv;
    private int payments = 0;

    CreditCardPayment(String cardNumber, String expiry, String cvv) {
        this.cardNumber = cardNumber;
        this.expiry = expiry;
        this.cvv = cvv;
    }


    // 16 digits, an expiry MM/YY with a month from 01 to 12, a 3-digit CVV
    private boolean validate() {
        if (!cardNumber.matches("[0-9]{16}") || !cvv.matches("[0-9]{3}")
                || !expiry.matches("[0-9]{2}/[0-9]{2}")) {
            return false;
        }
        int month = Integer.parseInt(expiry.substring(0, 2));
        return month >= 1 && month <= 12;
    }


    @Override
    public PaymentResult pay(double amount) {
        if (!validate()) {
            return new PaymentResult(false, "", "Invalid card details");
        }
        // a real system would call a payment gateway here
        payments++;
        return new PaymentResult(true, "CC-" + payments, "Charged "
                + Money.format(amount) + " to card ending " + cardNumber.substring(12));
    }
}
