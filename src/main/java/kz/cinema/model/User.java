package kz.cinema.model;

import kz.cinema.exception.InvalidInputException;

public abstract class User {
    private int id;
    private String username;
    private String passwordHash;

    protected User(int id, String username, String passwordHash) {
        this.id = id;
        setUsername(username);
        this.passwordHash = passwordHash;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) {
        if (username == null || username.trim().length() < 3) {
            throw new InvalidInputException("Логин кемінде 3 таңбадан тұруы керек");
        }
        this.username = username.trim();
    }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public abstract Role getRole();
    public abstract boolean canManageMovies();
}