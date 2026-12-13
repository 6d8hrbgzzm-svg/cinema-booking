package kz.cinema.model;
import kz.cinema.util.I18n;
public class Cashier extends User { public Cashier(String u,String p){super(u,p);} public String role(){return I18n.tr("Кассир");} public boolean canManageMovies(){return false;} }
