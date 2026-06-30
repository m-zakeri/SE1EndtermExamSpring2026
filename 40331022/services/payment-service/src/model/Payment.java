package models;

public abstract class Payment {
    protected double amount;
    protected String status;

    public abstract void processPayment();
}