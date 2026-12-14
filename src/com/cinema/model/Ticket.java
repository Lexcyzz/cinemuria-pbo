package com.cinema.model;

import com.cinema.capability.Printable;

/**
 * Tiket untuk satu kursi pada satu showtime; bagian dari Booking (Composition).
 */
public class Ticket implements Printable {
    private final String ticketId;
    private final Showtime showtime;
    private final Seat seat;
    private final double finalPrice;

    public Ticket(String ticketId, Showtime showtime, Seat seat, double finalPrice) {
        this.ticketId = ticketId;
        this.showtime = showtime;
        this.seat = seat;
        this.finalPrice = finalPrice;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getTicketId() {
        return ticketId;
    }

    public Showtime getShowtime() {
        return showtime;
    }

    public Seat getSeat() {
        return seat;
    }

    public double getFinalPrice() {
        return finalPrice;
    }

    @Override
    public String generateReceipt() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
