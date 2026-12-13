package kz.cinema.model;

public class VipSeat extends Seat {
    public VipSeat(char row, int number) { super(row, number); }

    @Override
    public String getCategory() { return "VIP"; }

    @Override
    public double calculatePrice(double basePrice) { return basePrice * 1.5; }
}