package kz.cinema.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.List;

public final class DatabaseManager {
    private static final String URL = "jdbc:sqlite:cinema.db";
    private DatabaseManager() {}

    private record Film(String title, String genre, int minutes, String rating, String summary,
                        String poster, String trailer) {}

    private static final List<Film> CATALOG = List.of(
        new Film("Интерстеллар", "Фантастика", 169, "12+", "Путешествие сквозь червоточину ради будущего человечества.", "gEU2QniE6E77NI6lCU6MxlNBvIx.jpg", "zSWdZVtXT7E"),
        new Film("Отель «Гранд Будапешт»", "Комедия", 99, "16+", "Приключения легендарного консьержа в роскошном отеле.", "eWdyYQreja6JGCzqHWXpWHDrrPo.jpg", "1Fg5iWmQjwk"),
        new Film("Дюна: Часть вторая", "Фантастика", 166, "12+", "Пол Атрейдес объединяется с фременами на пустынной Арракис.", "1pdfLvkbY9ohJlCjQH2CZjjYVvJ.jpg", "Way9Dexny3w"),
        new Film("Оппенгеймер", "Драма", 180, "16+", "История учёного, возглавившего Манхэттенский проект.", "ptpr0kGAckfQkJeJIt8st5dglvd.jpg", "uYPbbksJxIg"),
        new Film("Головоломка 2", "Анимация", 96, "6+", "Новые эмоции появляются в сознании повзрослевшей Райли.", "vpn4tQhqTxzpyjT1h4p5m9t0Vr.jpg", "LEjhY15eCx0"),
        new Film("Человек-паук: Нет пути домой", "Приключения", 148, "12+", "Питер Паркер сталкивается с последствиями раскрытия своей личности.", "1g0dhYtq4irTY1GPXvft6k4YLjm.jpg", "JfVOs4VSpmA"),
        new Film("Бэтмен", "Боевик", 176, "16+", "Брюс Уэйн расследует серию преступлений в Готэме.", "74xTEgt7R36Fpooo50r9T25onhq.jpg", "mqqft2x_Aa4"),
        new Film("Аватар: Путь воды", "Фантастика", 192, "12+", "Семья Джейка Салли ищет убежище среди океанических кланов Пандоры.", "t6HIqrRAclMCA60NsSmeqe9RmNV.jpg", "d9MyW72ELq0"),
        new Film("Барби", "Комедия", 114, "12+", "Барби отправляется из Барбиленда в большой реальный мир.", "iuFNMS8U5cb6xfzi51Dbkovj7vM.jpg", "pBk4NYhWNMM"),
        new Film("Бедные-несчастные", "Фантастика", 141, "18+", "Белла Бакстер открывает для себя мир и собственную свободу.", "kCGlIMHnOm8JPXq3rXM6c5wMxcT.jpg", "RlbR5N6veqw"),
        new Film("Гладиатор 2", "Боевик", 148, "18+", "Луций возвращается на арену, чтобы изменить судьбу Рима.", "2cxhvwyEwRlysAmRH4iodkvo0z5.jpg", "4rgYUipGJNo"),
        new Film("Вонка", "Семейный", 116, "6+", "Молодой шоколатье мечтает открыть свой магазин сладостей.", "qhb1qOilapbapxWQn9jtRCMwXJF.jpg", "otNh9bTjXWg")
    );

    public static Connection connect() throws SQLException {
        Connection connection = DriverManager.getConnection(URL);
        try (Statement statement = connection.createStatement()) {
            statement.execute("PRAGMA foreign_keys=ON");
            statement.execute("PRAGMA busy_timeout=5000");
        }
        return connection;
    }

    public static void initialize() {
        try (Connection connection = connect(); Statement statement = connection.createStatement()) {
            statement.execute("CREATE TABLE IF NOT EXISTS movies(id INTEGER PRIMARY KEY AUTOINCREMENT,title TEXT NOT NULL,genre TEXT,duration INTEGER,rating TEXT,synopsis TEXT)");
            ensureColumn(connection, "movies", "poster_url", "TEXT NOT NULL DEFAULT ''");
            ensureColumn(connection, "movies", "trailer_url", "TEXT NOT NULL DEFAULT ''");
            statement.execute("CREATE TABLE IF NOT EXISTS screenings(id INTEGER PRIMARY KEY AUTOINCREMENT,movie_id INTEGER NOT NULL,hall INTEGER NOT NULL,starts_at TEXT NOT NULL,FOREIGN KEY(movie_id) REFERENCES movies(id) ON DELETE CASCADE)");
            statement.execute("CREATE TABLE IF NOT EXISTS bookings(id INTEGER PRIMARY KEY AUTOINCREMENT,screening_id INTEGER NOT NULL,customer TEXT NOT NULL,created_at TEXT NOT NULL,FOREIGN KEY(screening_id) REFERENCES screenings(id))");
            statement.execute("CREATE TABLE IF NOT EXISTS tickets(id INTEGER PRIMARY KEY AUTOINCREMENT,booking_id INTEGER NOT NULL,screening_id INTEGER NOT NULL,row_no INTEGER NOT NULL,seat_no INTEGER NOT NULL,category TEXT NOT NULL,price REAL NOT NULL,UNIQUE(screening_id,row_no,seat_no),FOREIGN KEY(booking_id) REFERENCES bookings(id) ON DELETE CASCADE)");
            seedCatalog(connection);
            seedScreenings(connection);
        } catch (SQLException exception) {
            throw new IllegalStateException("Не удалось открыть базу данных кинотеатра", exception);
        }
    }

    private static void ensureColumn(Connection connection, String table, String column, String definition) throws SQLException {
        try (Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery("PRAGMA table_info(" + table + ")")) {
            while (rows.next()) if (column.equals(rows.getString("name"))) return;
        }
        try (Statement statement = connection.createStatement()) {
            statement.execute("ALTER TABLE " + table + " ADD COLUMN " + column + " " + definition);
        }
    }

    private static void seedCatalog(Connection connection) throws SQLException {
        String find = "SELECT id FROM movies WHERE title=?";
        String insert = "INSERT INTO movies(title,genre,duration,rating,synopsis,poster_url,trailer_url) VALUES(?,?,?,?,?,?,?)";
        String update = "UPDATE movies SET genre=?,duration=?,rating=?,synopsis=?,poster_url=?,trailer_url=? WHERE id=?";
        try (PreparedStatement lookup = connection.prepareStatement(find);
             PreparedStatement add = connection.prepareStatement(insert);
             PreparedStatement edit = connection.prepareStatement(update)) {
            for (int index = 0; index < CATALOG.size(); index++) {
                Film film = CATALOG.get(index);
                lookup.setString(1, film.title());
                try (ResultSet row = lookup.executeQuery()) {
                    if (row.next()) {
                        try (PreparedStatement artwork = connection.prepareStatement(
                                "UPDATE movies SET poster_url=?,trailer_url=? WHERE id=? AND (poster_url='' OR trailer_url='')")) {
                            artwork.setString(1, "https://image.tmdb.org/t/p/w500/" + film.poster());
                            artwork.setString(2, "https://www.youtube.com/watch?v=" + film.trailer());
                            artwork.setLong(3, row.getLong(1));
                            artwork.executeUpdate();
                        }
                        continue;
                    }
                }
                // Upgrade the three original demo entries in-place, retaining their IDs and ticket links.
                String oldTitle = switch (index) {
                    case 0 -> "Interstellar";
                    case 1 -> "The Grand Budapest Hotel";
                    case 2 -> "Dune: Part Two";
                    default -> null;
                };
                if (oldTitle != null) {
                    lookup.setString(1, oldTitle);
                    try (ResultSet row = lookup.executeQuery()) {
                        if (row.next()) {
                            long existingId = row.getLong(1);
                            bindFilmUpdate(edit, film, existingId);
                            edit.executeUpdate();
                            try (PreparedStatement rename = connection.prepareStatement("UPDATE movies SET title=? WHERE id=?")) {
                                rename.setString(1, film.title()); rename.setLong(2, existingId); rename.executeUpdate();
                            }
                            continue;
                        }
                    }
                }
                bindFilm(add, film, 1);
                add.executeUpdate();
            }
        }
    }

    private static void bindFilm(PreparedStatement statement, Film film, int start) throws SQLException {
        statement.setString(start, film.title());
        statement.setString(start + 1, film.genre());
        statement.setInt(start + 2, film.minutes());
        statement.setString(start + 3, film.rating());
        statement.setString(start + 4, film.summary());
        statement.setString(start + 5, "https://image.tmdb.org/t/p/w500/" + film.poster());
        statement.setString(start + 6, "https://www.youtube.com/watch?v=" + film.trailer());
    }

    private static void bindFilmUpdate(PreparedStatement statement, Film film, long id) throws SQLException {
        statement.setString(1, film.genre());
        statement.setInt(2, film.minutes());
        statement.setString(3, film.rating());
        statement.setString(4, film.summary());
        statement.setString(5, "https://image.tmdb.org/t/p/w500/" + film.poster());
        statement.setString(6, "https://www.youtube.com/watch?v=" + film.trailer());
        statement.setLong(7, id);
    }

    private static void seedScreenings(Connection connection) throws SQLException {
        String sql = "SELECT id FROM movies WHERE NOT EXISTS(SELECT 1 FROM screenings WHERE screenings.movie_id=movies.id)";
        try (Statement statement = connection.createStatement(); ResultSet rows = statement.executeQuery(sql);
             PreparedStatement insert = connection.prepareStatement("INSERT INTO screenings(movie_id,hall,starts_at) VALUES(?,?,?)")) {
            int index = 0;
            while (rows.next()) {
                insert.setLong(1, rows.getLong(1));
                insert.setInt(2, index % 3 + 1);
                insert.setString(3, LocalDateTime.now().plusHours(3L + index * 2L).withSecond(0).withNano(0).toString());
                insert.executeUpdate();
                index++;
            }
        }
    }
}
