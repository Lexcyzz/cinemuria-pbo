package com.cinema.model;

import com.cinema.capability.Printable;
import com.cinema.exception.BookingRuleViolationException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Pesanan pelanggan yang berisi satu atau lebih Ticket (Composition).
 */
public class Booking implements Printable {
    public static final int MAX_TICKETS = 6;
    private final String bookingId;
    private final Customer customer;
    private final List<Ticket> tickets;
    private Payment payment;
    private BookingStatus status;
    private final LocalDateTime createdAt;

    public Booking(String bookingId, Customer customer) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.tickets = new ArrayList<>();
        this.status = BookingStatus.PENDING;
        this.createdAt = LocalDateTime.now();
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getBookingId() {
        return bookingId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Payment getPayment() {
        return payment;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public List<Ticket> getTickets() {
        return Collections.unmodifiableList(tickets);
    }

    public void addTicket(Ticket ticket) throws BookingRuleViolationException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public double calculateTotal() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void attachPayment(Payment payment) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void markPaid() throws BookingRuleViolationException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void cancel() throws BookingRuleViolationException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String generateReceipt() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
