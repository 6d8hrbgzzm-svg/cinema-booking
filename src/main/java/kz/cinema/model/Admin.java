package kz.cinema.model;

public class Admin extends User {
    public Admin(int id, String username, String passwordHash) {
        super(id, username, passwordHash);
    }

    @Override
    public Role getRole() { return Role.ADMIN; }

    @Override
    public boolean canManageMovies() { return true; }
}