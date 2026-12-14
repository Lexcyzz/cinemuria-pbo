package com.cinema.exception;

/**
 * Dilempar saat aturan bisnis pemesanan dilanggar (lebih dari 6 tiket, showtime sudah mulai, status booking tidak valid).
 */
public class BookingRuleViolationException extends Exception {
    private static final long serialVersionUID = 1L;

    public BookingRuleViolationException(String message) {
        super(message);
    }
}
