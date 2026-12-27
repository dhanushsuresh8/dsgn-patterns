package behavioral.strategy;

import java.util.Locale;

final class Money {
    private Money() {}

    static String format(double amount) {
        return String.format(Locale.ROOT,"%.2f", amount);
    }
}
