package com.cinema.model;

import com.cinema.exception.SeatUnavailableException;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Jadwal tayang satu film pada satu studio; menyimpan kursi yang sudah terpesan.
 */
public class Showtime {
    private final String showtimeId;
    private final Movie movie;
    private final Studio studio;
    private final LocalDateTime startTime;
    private double basePrice;
    private final Set<String> bookedSeatCodes;

    public Showtime(String showtimeId, Movie movie, Studio studio, LocalDateTime startTime, double basePrice) {
        this.showtimeId = showtimeId;
        this.movie = movie;
        this.studio = studio;
        this.startTime = startTime;
        this.basePrice = basePrice;
        this.bookedSeatCodes = new HashSet<>();
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getShowtimeId() {
        return showtimeId;
    }

    public Movie getMovie() {
        return movie;
    }

    public Studio getStudio() {
        return studio;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public void setBasePrice(double basePrice) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean isSeatAvailable(Seat seat) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void reserveSeat(Seat seat) throws SeatUnavailableException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void releaseSeat(Seat seat) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean hasStarted() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean isWeekend() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Seat> getAvailableSeats() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
