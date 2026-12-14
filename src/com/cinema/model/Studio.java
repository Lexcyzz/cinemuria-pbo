package com.cinema.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Ruang teater yang memiliki kumpulan kursi (Composition).
 */
public class Studio {
    private final String studioId;
    private String studioName;
    private final List<Seat> seats;

    public Studio(String studioId, String studioName) {
        this.studioId = studioId;
        this.studioName = studioName;
        this.seats = new ArrayList<>();
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getStudioId() {
        return studioId;
    }

    public String getStudioName() {
        return studioName;
    }

    public void setStudioName(String studioName) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void addSeat(Seat seat) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public Seat findSeatByCode(String seatCode) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Seat> getSeats() {
        return Collections.unmodifiableList(seats);
    }

    public int getTotalCapacity() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
