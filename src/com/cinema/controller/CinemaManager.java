package com.cinema.controller;

import com.cinema.exception.BookingRuleViolationException;
import com.cinema.exception.PaymentFailedException;
import com.cinema.exception.SeatUnavailableException;
import com.cinema.model.Booking;
import com.cinema.model.Customer;
import com.cinema.model.Movie;
import com.cinema.model.Payment;
import com.cinema.model.Seat;
import com.cinema.model.Showtime;
import com.cinema.model.Studio;
import com.cinema.strategy.PricingStrategy;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Pengendali: mengelola film, studio, jadwal, pemesanan; mengorkestrasi polimorfisme dan Strategy.
 */
public class CinemaManager {
    private final String cinemaName;
    private final List<Movie> movies;
    private final List<Studio> studios;
    private final List<Showtime> showtimes;
    private final List<Booking> bookings;
    private PricingStrategy pricingStrategy;

    public CinemaManager(String cinemaName, PricingStrategy pricingStrategy) {
        this.cinemaName = cinemaName;
        this.movies = new ArrayList<>();
        this.studios = new ArrayList<>();
        this.showtimes = new ArrayList<>();
        this.bookings = new ArrayList<>();
        this.pricingStrategy = pricingStrategy;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public void addMovie(Movie movie) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void addStudio(Studio studio) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public Showtime scheduleShowtime(Movie movie, Studio studio, LocalDateTime startTime, double basePrice) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void setPricingStrategy(PricingStrategy strategy) {
        this.pricingStrategy = strategy;
    }

    public List<Showtime> findShowtimes(Movie movie) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<Showtime> findShowtimes(LocalDate date) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public Booking createBooking(Customer customer, Showtime showtime, List<Seat> seats) throws SeatUnavailableException, BookingRuleViolationException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void checkout(Booking booking, Payment payment) throws PaymentFailedException, BookingRuleViolationException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void cancelBooking(Booking booking) throws BookingRuleViolationException, PaymentFailedException {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public List<String> printAllReceipts() {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    private String generateId(String prefix) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
