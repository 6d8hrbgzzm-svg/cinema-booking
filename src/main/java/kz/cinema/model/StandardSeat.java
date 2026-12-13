package kz.cinema.model;

public class StandardSeat extends Seat {
    public StandardSeat(char row, int number) { super(row, number); }

    @Override
    public String getCategory() { return "Стандарт"; }

    @Override
    public double calculatePrice(double basePrice) { return basePrice; }
}