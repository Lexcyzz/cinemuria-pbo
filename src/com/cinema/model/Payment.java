package com.cinema.model;

import com.cinema.capability.Payable;

/**
 * Superclass abstrak pembayaran; subclass menentukan cara process().
 */
public abstract class Payment implements Payable {
    private final String paymentId;
    private final double amount;
    private boolean successful;

    public Payment(String paymentId, double amount) {
        this.paymentId = paymentId;
        this.amount = amount;
        this.successful = false;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getPaymentId() {
        return paymentId;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public boolean isSuccessful() {
        return successful;
    }

    protected void markSuccessful() {
        this.successful = true;
    }

    public abstract String getMethodName();
}
