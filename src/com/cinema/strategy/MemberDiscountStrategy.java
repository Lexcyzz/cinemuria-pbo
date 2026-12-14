package com.cinema.strategy;

import com.cinema.model.Customer;
import com.cinema.model.MembershipLevel;
import com.cinema.model.Seat;
import com.cinema.model.Showtime;

/**
 * Harga reguler dikurangi diskon sesuai MembershipLevel pelanggan.
 */
public class MemberDiscountStrategy implements PricingStrategy {
    @Override
    public double calculatePrice(double basePrice, Seat seat, Showtime showtime, Customer customer) {
        // TODO: SILVER 5%, GOLD 10%, NONE 0%
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    @Override
    public String getStrategyName() {
        // TODO: MEMBER_DISCOUNT
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
