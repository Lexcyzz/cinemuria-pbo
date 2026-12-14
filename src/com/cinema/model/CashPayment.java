package com.cinema.model;

import com.cinema.capability.Refundable;
import com.cinema.exception.PaymentFailedException;

/**
 * Pembayaran tunai di loket kasir. Tidak mendukung Refundable (refund manual).
 */
public class CashPayment extends Payment {
    private double cashReceived;

    public CashPayment(String paymentId, double amount, double cashReceived) {
        super(paymentId, amount);
        this.cashReceived = cashReceived;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    @Override
    public void process() throws PaymentFailedException {
        // TODO: gagal jika cashReceived < amount
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getMethodName() {
        // TODO: CASH
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double getChange() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
