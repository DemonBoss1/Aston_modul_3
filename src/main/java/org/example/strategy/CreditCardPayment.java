package org.example.strategy;

class CreditCardPayment implements PaymentStrategy {
    private String cardNumber;
    private String cardHolder;

    public CreditCardPayment(String cardNumber, String cardHolder) {
        this.cardNumber = cardNumber;
        this.cardHolder = cardHolder;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + " руб. кредитной картой " +
                maskCardNumber(cardNumber) + " (владелец: " + cardHolder + ")");
    }

    @Override
    public String getPaymentMethod() {
        return "Кредитная карта";
    }

    private String maskCardNumber(String cardNumber) {
        return "****-****-****-" + cardNumber.substring(cardNumber.length() - 4);
    }
}
