package org.example.strategy;

// Интерфейс стратегии
interface PaymentStrategy {
    void pay(double amount);

    String getPaymentMethod();
}
