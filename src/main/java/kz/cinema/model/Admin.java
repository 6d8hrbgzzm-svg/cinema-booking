package kz.cinema.model;
public class Admin extends User { public Admin(String u,String p){super(u,p);} public String role(){return "Әкімші";} public boolean canManageMovies(){return true;} }
