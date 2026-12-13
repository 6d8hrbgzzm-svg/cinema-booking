package kz.cinema;

import kz.cinema.exception.SeatAlreadyBookedException;
import kz.cinema.model.*;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        Movie movie = new Movie(1, "Көшпенділер", "Тарихи", 120);
        Hall hall = new Hall(1, "Зал 1", 6, 8);
        Session session = new Session(1, movie, hall, LocalDateTime.of(2026, 12, 20, 19, 0), 2000);

        System.out.println("A1 бағасы: " + session.getPriceFor("A1"));
        System.out.println("F1 бағасы: " + session.getPriceFor("F1"));

        try {
            session.bookSeat("C4");
            System.out.println("C4 брондалды");
            session.bookSeat("C4"); // специально повторно
        } catch (SeatAlreadyBookedException e) {
            System.out.println("Қате: " + e.getMessage());
        }

        System.out.println("Бос орындар: " + session.getFreeSeatsCount());
    }
}