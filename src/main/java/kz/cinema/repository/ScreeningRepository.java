package kz.cinema.repository;

import kz.cinema.database.DatabaseManager;
import kz.cinema.exception.CinemaException;
import kz.cinema.model.Screening;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/** JDBC persistence for showtimes. */
public class ScreeningRepository {
    public List<Screening> findAll() {
        List<Screening> screenings = new ArrayList<>();
        String sql = "SELECT * FROM screenings ORDER BY starts_at";
        try (Connection connection = DatabaseManager.connect();
             Statement statement = connection.createStatement();
             ResultSet rows = statement.executeQuery(sql)) {
            while (rows.next()) {
                screenings.add(new Screening(
                        rows.getLong("id"),
                        rows.getLong("movie_id"),
                        rows.getInt("hall"),
                        LocalDateTime.parse(rows.getString("starts_at"))));
            }
            return screenings;
        } catch (SQLException exception) {
            throw new IllegalStateException("Сеанстарды оқу мүмкін болмады", exception);
        }
    }

    public void save(long id, long movieId, int hall, LocalDateTime startsAt) {
        String sql = id == 0
                ? "INSERT INTO screenings(movie_id,hall,starts_at) VALUES(?,?,?)"
                : "UPDATE screenings SET movie_id=?,hall=?,starts_at=? WHERE id=?";
        try (Connection connection = DatabaseManager.connect();
             PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setLong(1, movieId);
            statement.setInt(2, hall);
            statement.setString(3, startsAt.toString());
            if (id != 0) statement.setLong(4, id);
            int changed = statement.executeUpdate();
            if (id != 0 && changed == 0) throw new CinemaException("Сеанс табылмады");
        } catch (SQLException exception) {
            throw new IllegalStateException("Сеансты сақтау мүмкін болмады", exception);
        }
    }

    public void delete(long id) {
        try (Connection connection = DatabaseManager.connect();
             PreparedStatement statement = connection.prepareStatement(
                     "DELETE FROM screenings WHERE id=?")) {
            statement.setLong(1, id);
            if (statement.executeUpdate() == 0) throw new CinemaException("Сеанс табылмады");
        } catch (SQLException exception) {
            throw new CinemaException("Билеті сатылған сеансты жоюға болмайды", exception);
        }
    }
}
