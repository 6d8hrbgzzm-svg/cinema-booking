package kz.cinema.model;

public class Customer extends User {
    public Customer(int id, String username, String passwordHash) {
        super(id, username, passwordHash);
    }

    @Override
    public Role getRole() { return Role.CUSTOMER; }

    @Override
    public boolean canManageMovies() { return false; }
}