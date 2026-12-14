package com.cinema.model;

/**
 * Kursi reguler (pengali harga 1.0).
 */
public class RegularSeat extends Seat {
    public RegularSeat(String rowLabel, int seatNumber) {
        super(rowLabel, seatNumber);
    }

    @Override
    public double getPriceMultiplier() {
        // TODO: 1.0
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getSeatCategory() {
        // TODO: REGULAR
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
