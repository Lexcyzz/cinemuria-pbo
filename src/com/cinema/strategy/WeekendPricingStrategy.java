package com.cinema.strategy;

import com.cinema.model.Customer;
import com.cinema.model.Seat;
import com.cinema.model.Showtime;

/**
 * Harga reguler ditambah surcharge 20% pada Sabtu/Minggu.
 */
public class WeekendPricingStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice, Seat seat, Showtime showtime, Customer customer) {
        // TODO: harga reguler x 1.2 jika showtime.isWeekend()
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getStrategyName() {
        // TODO: WEEKEND
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
