package com.cinema.model;

/**
 * Film yang ditayangkan.
 */
public class Movie {
    private final String movieId;
    private String title;
    private String genre;
    private int durationMinutes;
    private int minAge;

    public Movie(String movieId, String title, String genre, int durationMinutes, int minAge) {
        this.movieId = movieId;
        this.title = title;
        this.genre = genre;
        this.durationMinutes = durationMinutes;
        this.minAge = minAge;
        // TODO Praktikum: validasi parameter sesuai Kamus Atribut (Bab II)
    }

    public String getMovieId() {
        return movieId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getMinAge() {
        return minAge;
    }

    public void setDurationMinutes(int durationMinutes) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }

    public boolean isSuitableFor(int age) {
        throw new UnsupportedOperationException("TODO: Implementasi di Praktikum");
    }
}
