package com.cinema.capability;

/**
 * Kontrak can-do: objek yang dapat dicetak menjadi struk/tiket teks.
 */
public interface Printable {
    String generateReceipt();
}
