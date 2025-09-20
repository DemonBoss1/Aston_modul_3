package org.example.strategy;

class CryptoPayment implements PaymentStrategy {
    private String walletAddress;
    private String cryptocurrency;

    public CryptoPayment(String walletAddress, String cryptocurrency) {
        this.walletAddress = walletAddress;
        this.cryptocurrency = cryptocurrency;
    }

    @Override
    public void pay(double amount) {
        System.out.println("Оплата " + amount + " руб. криптовалютой " + cryptocurrency +
                " на кошелек: " + maskWalletAddress(walletAddress));
    }

    @Override
    public String getPaymentMethod() {
        return cryptocurrency + " (криптовалюта)";
    }

    private String maskWalletAddress(String address) {
        return address.substring(0, 6) + "..." + address.substring(address.length() - 4);
    }
}
