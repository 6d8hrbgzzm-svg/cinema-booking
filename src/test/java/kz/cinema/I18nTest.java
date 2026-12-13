package kz.cinema;

import kz.cinema.model.Movie;
import kz.cinema.util.I18n;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import kz.cinema.exception.CinemaException;

class I18nTest {
    @AfterEach
    void restoreRussian() {
        I18n.setLanguage(I18n.Language.RU);
    }

    @Test
    void russianIsTheDefaultLanguage() {
        assertEquals("Вход в систему", I18n.tr("Жүйеге кіру"));
    }

    @Test
    void kazakhCanBeSelected() {
        I18n.setLanguage(I18n.Language.KK);
        assertEquals("Фильм атауы", I18n.tr("Название фильма"));
    }

    @Test
    void movieKeepsPosterAndTrailerLinks() {
        Movie movie = new Movie(0, "Тест", "Драма", 100, "12+", "Описание", "https://example.com/poster.jpg", "https://example.com/trailer");
        assertEquals("https://example.com/poster.jpg", movie.getPosterUrl());
        assertEquals("https://example.com/trailer", movie.getTrailerUrl());
    }

    @Test
    void movieRejectsNonWebArtworkLinks() {
        assertThrows(CinemaException.class,
                () -> new Movie(0, "Тест", "Драма", 100, "12+", "Описание", "file:///private/file", ""));
    }
}
