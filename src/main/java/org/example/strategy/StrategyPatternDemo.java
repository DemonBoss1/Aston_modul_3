package org.example.strategy;

// Демонстрация работы паттерна Стратегия
public class StrategyPatternDemo {
    public static void main(String[] args) {
        ShoppingCart cart = new ShoppingCart();

        // Стратегия 1: Кредитная карта
        System.out.println("=== ОПЛАТА КРЕДИТНОЙ КАРТОЙ ===");
        cart.setPaymentStrategy(new CreditCardPayment("1234567812345678", "Иван Иванов"));
        cart.checkout(1500.50);

        // Стратегия 2: PayPal
        System.out.println("=== ОПЛАТА PAYPAL ===");
        cart.setPaymentStrategy(new PayPalPayment("ivanov@example.com"));
        cart.checkout(899.99);

        // Стратегия 3: Криптовалюта
        System.out.println("=== ОПЛАТА КРИПТОВАЛЮТОЙ ===");
        cart.setPaymentStrategy(new CryptoPayment("1A1zP1eP5QGefi2DMPTfTL5SLmv7DivfNa", "Bitcoin"));
        cart.checkout(2500.75);
    }
}
