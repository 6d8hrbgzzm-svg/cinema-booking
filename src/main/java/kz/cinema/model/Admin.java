package kz.cinema.model;
import kz.cinema.util.I18n;
public class Admin extends User { public Admin(String u,String p){super(u,p);} public String role(){return I18n.tr("Администратор");} public boolean canManageMovies(){return true;} }
