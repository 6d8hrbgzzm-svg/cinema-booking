package kz.cinema.model;
public abstract class User { private final String username; private final String password; protected User(String u,String p){username=u;password=p;} public String getUsername(){return username;} public boolean authenticate(String value){return password.equals(value);} public abstract String role(); public abstract boolean canManageMovies(); }
