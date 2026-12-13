package kz.cinema.model;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private final int sessionId;
    private final String seatCode;
    private final String username;
    private final double price;
    private final LocalDateTime purchasedAt;

    public Ticket(int id, int sessionId, String seatCode, String username,
                  double price, LocalDateTime purchasedAt) {
        this.id = id;
        this.sessionId = sessionId;
        this.seatCode = seatCode;
        this.username = username;
        this.price = price;
        this.purchasedAt = purchasedAt;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getSessionId() { return sessionId; }
    public String getSeatCode() { return seatCode; }
    public String getUsername() { return username; }
    public double getPrice() { return price; }
    public LocalDateTime getPurchasedAt() { return purchasedAt; }
}