package com.cinema.model;

/**
 * Kursi VIP/recliner (pengali harga 1.5).
 */
public class VipSeat extends Seat {
    private final boolean reclinerAvailable;

    public VipSeat(String rowLabel, int seatNumber, boolean reclinerAvailable) {
        super(rowLabel, seatNumber);
        this.reclinerAvailable = reclinerAvailable;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public boolean isReclinerAvailable() {
        return reclinerAvailable;
    }

    @Override
    public double getPriceMultiplier() {
        // TODO: 1.5
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getSeatCategory() {
        // TODO: VIP
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
