package kz.cinema.model;
public class Cashier extends User { public Cashier(String u,String p){super(u,p);} public String role(){return "Кассир";} public boolean canManageMovies(){return false;} }
