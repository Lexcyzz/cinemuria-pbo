package com.cinema.exception;

/**
 * Dilempar saat kursi sudah dipesan pada showtime yang sama, atau kursi tidak terdaftar pada studio.
 */
public class SeatUnavailableException extends Exception {
    private static final long serialVersionUID = 1L;

    public SeatUnavailableException(String message) {
        super(message);
    }
}
