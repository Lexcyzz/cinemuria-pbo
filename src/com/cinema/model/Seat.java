package com.cinema.model;

/**
 * Superclass abstrak kursi studio. Ketersediaan kursi disimpan per Showtime, bukan di kelas ini.
 */
public abstract class Seat {
    private final String rowLabel;
    private final int seatNumber;

    public Seat(String rowLabel, int seatNumber) {
        this.rowLabel = rowLabel;
        this.seatNumber = seatNumber;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getRowLabel() {
        return rowLabel;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public String getSeatCode() {
        return rowLabel + seatNumber;
    }

    public int getCapacity() {
        return 1;
    }

    public abstract double getPriceMultiplier();
    public abstract String getSeatCategory();
}
