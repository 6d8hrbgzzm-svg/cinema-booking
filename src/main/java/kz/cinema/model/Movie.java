package kz.cinema.model;

import kz.cinema.exception.InvalidInputException;

public class Movie {
    private int id;
    private String title;
    private String genre;
    private int durationMinutes;

    public Movie(int id, String title, String genre, int durationMinutes) {
        this.id = id;
        setTitle(title);
        setGenre(genre);
        setDurationMinutes(durationMinutes);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new InvalidInputException("Фильм атауы бос болмауы керек");
        }
        this.title = title.trim();
    }

    public String getGenre() { return genre; }
    public void setGenre(String genre) {
        if (genre == null || genre.isBlank()) {
            throw new InvalidInputException("Жанр бос болмауы керек");
        }
        this.genre = genre.trim();
    }

    public int getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(int durationMinutes) {
        if (durationMinutes <= 0 || durationMinutes > 400) {
            throw new InvalidInputException("Ұзақтығы 1-400 минут аралығында болуы керек");
        }
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String toString() { return title; }
}