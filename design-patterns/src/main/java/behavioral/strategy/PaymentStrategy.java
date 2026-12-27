package behavioral.strategy;

public interface PaymentStrategy {
    PaymentResult pay(double amount);
}
