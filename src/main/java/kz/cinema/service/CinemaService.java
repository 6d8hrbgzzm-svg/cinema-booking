package kz.cinema.service;

import kz.cinema.exception.CinemaException;
import kz.cinema.model.Movie;
import kz.cinema.model.Screening;
import kz.cinema.repository.MovieRepository;
import kz.cinema.repository.ScreeningRepository;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CinemaService {
    private final MovieRepository movies = new MovieRepository();
    private final ScreeningRepository screenings = new ScreeningRepository();

    public List<Movie> movies() {
        return movies.findAll();
    }

    public List<Movie> search(String query) {
        return query == null || query.isBlank() ? movies() : movies.search(query);
    }

    public List<Movie> searchAndSort(String query, String sort) {
        Comparator<Movie> order;
        if ("Длительность".equals(sort)) {
            order = Comparator.comparingInt(Movie::getDurationMinutes);
        } else if ("Жанр".equals(sort) || "Жанры".equals(sort)) {
            order = Comparator.comparing(Movie::getGenre, String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(Movie::getTitle, String.CASE_INSENSITIVE_ORDER);
        } else {
            order = Comparator.comparing(Movie::getTitle, String.CASE_INSENSITIVE_ORDER);
        }
        return search(query).stream().sorted(order).toList();
    }

    public void save(Movie movie) {
        movies.save(movie);
    }

    public void deleteMovie(long id) {
        movies.delete(id);
    }

    public List<Screening> screenings() {
        return screenings.findAll();
    }

    public void saveScreening(long id, long movieId, int hall, LocalDateTime startsAt) {
        if (movies.findById(movieId).isEmpty()) throw new CinemaException("Фильм не найден");
        if (hall < 1 || hall > 20) {
            throw new CinemaException("Номер зала должен быть от 1 до 20");
        }
        if (startsAt == null || startsAt.isBefore(LocalDateTime.now())) {
            throw new CinemaException("Время сеанса должно быть в будущем");
        }
        screenings.save(id, movieId, hall, startsAt);
    }

    public void deleteScreening(long id) {
        screenings.delete(id);
    }

    public Map<Long, Movie> movieMap() {
        Map<Long, Movie> result = new HashMap<>();
        movies().forEach(movie -> result.put(movie.getId(), movie));
        return result;
    }
}
