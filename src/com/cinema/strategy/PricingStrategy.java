package com.cinema.strategy;

import com.cinema.model.Customer;
import com.cinema.model.Seat;
import com.cinema.model.Showtime;

/**
 * Strategy Pattern: kebijakan penentuan harga tiket yang dapat ditukar saat runtime.
 */
public interface PricingStrategy {
    double calculatePrice(double basePrice, Seat seat, Showtime showtime, Customer customer);
    String getStrategyName();
}
