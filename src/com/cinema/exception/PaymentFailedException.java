package com.cinema.exception;

/**
 * Dilempar saat pembayaran gagal (uang tunai/saldo kurang, akun tidak valid) atau refund tidak dapat diproses.
 */
public class PaymentFailedException extends Exception {
    private static final long serialVersionUID = 1L;

    public PaymentFailedException(String message) {
        super(message);
    }
}
