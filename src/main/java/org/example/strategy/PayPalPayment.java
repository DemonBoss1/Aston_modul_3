package org.example.strategy;

class PayPalPayment implements PaymentStrategy {
    private String email;

    public PayPalPayment(String email) {
        this.email = email;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + " руб. через PayPal: " + email);
    }

    @Override
    public String getPaymentMethod() {
        return "PayPal";
    }
}
