package org.example.strategy;

// Контекст, который использует стратегию
class ShoppingCart {
    private PaymentStrategy paymentStrategy;

    public void setPaymentStrategy(PaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }

    public PaymentStrategy getPaymentStrategy() {
        return paymentStrategy;
    }

    public void checkout(double amount) {
        if (paymentStrategy == null) {
            System.out.println("Ошибка: не выбран способ оплаты!");
            return;
        }

        System.out.println("Обработка платежа через: " + paymentStrategy.getPaymentMethod());
        paymentStrategy.pay(amount);
        System.out.println("Платеж успешно обработан!\n");
    }
}
