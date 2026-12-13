package kz.cinema.model;

import kz.cinema.exception.InvalidInputException;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

public class Hall {
    private int id;
    private String name;
    private final int rows;
    private final int seatsPerRow;
    private final Map<String, Seat> seats = new LinkedHashMap<>();

    public Hall(int id, String name, int rows, int seatsPerRow) {
        if (rows < 1 || rows > 26 || seatsPerRow < 1 || seatsPerRow > 30) {
            throw new InvalidInputException("Зал өлшемі дұрыс емес");
        }
        this.id = id;
        this.name = name;
        this.rows = rows;
        this.seatsPerRow = seatsPerRow;
        generateSeats();
    }

    // Последние 2 ряда VIP, остальные стандартные
    private void generateSeats() {
        for (int r = 0; r < rows; r++) {
            char rowLetter = (char) ('A' + r);
            for (int n = 1; n <= seatsPerRow; n++) {
                Seat seat = (r >= rows - 2) ? new VipSeat(rowLetter, n) : new StandardSeat(rowLetter, n);
                seats.put(seat.getCode(), seat);
            }
        }
    }

    public Seat getSeat(String code) { return seats.get(code); }
    public Collection<Seat> getAllSeats() { return Collections.unmodifiableCollection(seats.values()); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public int getRows() { return rows; }
    public int getSeatsPerRow() { return seatsPerRow; }

    @Override
    public String toString() { return name; }
}