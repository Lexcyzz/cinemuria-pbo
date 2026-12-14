package com.cinema.model;

import com.cinema.capability.Refundable;
import com.cinema.exception.PaymentFailedException;

/**
 * Pembayaran transfer bank (virtual account); mendukung refund otomatis.
 */
public class BankTransferPayment extends Payment implements Refundable {
    private final String bankName;
    private final String virtualAccountNumber;

    public BankTransferPayment(String paymentId, double amount, String bankName, String virtualAccountNumber) {
        super(paymentId, amount);
        this.bankName = bankName;
        this.virtualAccountNumber = virtualAccountNumber;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    @Override
    public void process() throws PaymentFailedException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        // TODO: BANK_TRANSFER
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
