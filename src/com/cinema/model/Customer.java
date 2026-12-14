package com.cinema.model;

/**
 * Pelanggan bioskop. Hash password tidak pernah diekspos lewat getter.
 */
public class Customer {
    private final String customerId;
    private String fullName;
    private String email;
    private final String passwordHash;
    private MembershipLevel membershipLevel;

    public Customer(String customerId, String fullName, String email, String passwordHash) {
        this.customerId = customerId;
        this.fullName = fullName;
        this.email = email;
        this.passwordHash = passwordHash;
        this.membershipLevel = MembershipLevel.NONE;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getEmail() {
        return email;
    }

    public MembershipLevel getMembershipLevel() {
        return membershipLevel;
    }

    public void setEmail(String email) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean verifyPassword(String rawPassword) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public void upgradeMembership(MembershipLevel newLevel) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
