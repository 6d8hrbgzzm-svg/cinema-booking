package kz.cinema.model;

import kz.cinema.interfaces.PriceCalculator;

public abstract class Seat implements PriceCalculator {
    private final char row;
    private final int number;

    protected Seat(char row, int number) {
        this.row = row;
        this.number = number;
    }

    public char getRow() { return row; }
    public int getNumber() { return number; }

    public String getCode() { return "" + row + number; }

    public abstract String getCategory();
}