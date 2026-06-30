package models;

public class CryptoPayment extends Payment {
    private String walletAddress;
    private String txHash;

    @Override
    public void processPayment() {
        // Stub: پرداخت از طریق بلاکچین
    }
}