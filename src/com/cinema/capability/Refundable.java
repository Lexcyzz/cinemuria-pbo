package com.cinema.capability;

import com.cinema.exception.PaymentFailedException;

/**
 * Kontrak can-do: metode pembayaran yang mendukung pengembalian dana otomatis.
 */
public interface Refundable {
    void refund() throws PaymentFailedException;
    double getRefundableAmount();
}
