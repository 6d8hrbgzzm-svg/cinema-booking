package kz.cinema.exception;

public class SeatAlreadyBookedException extends Exception {
    public SeatAlreadyBookedException(String seatCode) {
        super("Бұл орын бос емес: " + seatCode);
    }
}