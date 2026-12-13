package kz.cinema.model;

import kz.cinema.exception.InvalidInputException;
import kz.cinema.exception.SeatAlreadyBookedException;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class Session {
    private int id;
    private Movie movie;
    private Hall hall;
    private LocalDateTime startTime;
    private double basePrice;
    private final Set<String> bookedSeats = new HashSet<>();

    public Session(int id, Movie movie, Hall hall, LocalDateTime startTime, double basePrice) {
        this.id = id;
        this.movie = movie;
        this.hall = hall;
        this.startTime = startTime;
        setBasePrice(basePrice);
    }

    public void bookSeat(String code) throws SeatAlreadyBookedException {
        if (hall.getSeat(code) == null) {
            throw new InvalidInputException("Мұндай орын жоқ: " + code);
        }
        if (!bookedSeats.add(code)) {
            throw new SeatAlreadyBookedException(code);
        }
    }

    public boolean isSeatBooked(String code) { return bookedSeats.contains(code); }

    public double getPriceFor(String code) {
        Seat seat = hall.getSeat(code);
        if (seat == null) throw new InvalidInputException("Мұндай орын жоқ: " + code);
        return seat.calculatePrice(basePrice);
    }

    public int getFreeSeatsCount() { return hall.getAllSeats().size() - bookedSeats.size(); }
    public Set<String> getBookedSeats() { return Collections.unmodifiableSet(bookedSeats); }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public Movie getMovie() { return movie; }
    public Hall getHall() { return hall; }
    public LocalDateTime getStartTime() { return startTime; }
    public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }

    public double getBasePrice() { return basePrice; }
    public void setBasePrice(double basePrice) {
        if (basePrice <= 0) throw new InvalidInputException("Баға 0-ден үлкен болуы керек");
        this.basePrice = basePrice;
    }
}