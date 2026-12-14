package com.cinema.model;

/**
 * Kursi pasangan: satu unit memuat dua orang (kapasitas 2, pengali 1.8).
 */
public class CoupleSeat extends Seat {
    private final int secondSeatNumber;

    public CoupleSeat(String rowLabel, int seatNumber, int secondSeatNumber) {
        super(rowLabel, seatNumber);
        this.secondSeatNumber = secondSeatNumber;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public int getSecondSeatNumber() {
        return secondSeatNumber;
    }

    @Override
    public double getPriceMultiplier() {
        // TODO: 1.8
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getSeatCategory() {
        // TODO: COUPLE
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public int getCapacity() {
        // TODO: 2
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
