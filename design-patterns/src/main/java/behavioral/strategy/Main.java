package behavioral.strategy;

public class Main {
    public static void main(String[] args) {
        PaymentStrategy card =
                new CreditCardPayment("4111111111111111", "12/26", "123");
        PaymentStrategy paypal = new PayPalPayment("user@example.com");
        PaymentStrategy crypto =
                new CryptoPayment("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "BTC");

        CheckoutService service = new CheckoutService(card);
        service.checkout(99.99);

        // switch to PayPal at run time: CheckoutService does not change
        service.setPaymentStrategy(paypal);
        service.checkout(49.50);

        service.setPaymentStrategy(crypto);
        service.checkout(250.00);

        // a card whose expiry month is 13 is refused before any charge
        service.setPaymentStrategy(
                new CreditCardPayment("4111111111111111", "13/26", "123"));
        service.checkout(15.00);
    }
}
