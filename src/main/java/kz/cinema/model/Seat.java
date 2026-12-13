package kz.cinema.model;
public class Seat { private final int row, number; private final SeatCategory category; public Seat(int row,int number,SeatCategory category){this.row=row;this.number=number;this.category=category;} public int getRow(){return row;} public int getNumber(){return number;} public SeatCategory getCategory(){return category;} public String code(){return row+"-"+number;} }
