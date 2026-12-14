package com.cinema.capability;

import com.cinema.exception.PaymentFailedException;

/**
 * Kontrak can-do: objek yang dapat memproses pembayaran.
 */
public interface Payable {
    void process() throws PaymentFailedException;
    boolean isSuccessful();
}
