package com.cinema.model;

import com.cinema.capability.Refundable;
import com.cinema.exception.PaymentFailedException;

/**
 * Pembayaran dompet digital; mendukung refund otomatis.
 */
public class EWalletPayment extends Payment implements Refundable {
    private final String walletProvider;
    private final String accountNumber;

    public EWalletPayment(String paymentId, double amount, String walletProvider, String accountNumber) {
        super(paymentId, amount);
        this.walletProvider = walletProvider;
        this.accountNumber = accountNumber;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    @Override
    public void process() throws PaymentFailedException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        // TODO: EWALLET
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public void refund() throws PaymentFailedException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public double getRefundableAmount() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public String getMaskedAccount() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
