package com.cinema.strategy;

import com.cinema.model.Customer;
import com.cinema.model.Seat;
import com.cinema.model.Showtime;

/**
 * Harga dasar dikalikan pengali kategori kursi.
 */
public class RegularPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice, Seat seat, Showtime showtime, Customer customer) {
        // TODO: basePrice x seat.getPriceMultiplier()
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getStrategyName() {
        // TODO: REGULAR
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
