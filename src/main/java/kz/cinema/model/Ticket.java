package kz.cinema.model;
import java.math.BigDecimal;
public class Ticket { private final long screeningId; private final Seat seat; private final BigDecimal price; public Ticket(long s,Seat seat,BigDecimal price){this.screeningId=s;this.seat=seat;this.price=price;} public long getScreeningId(){return screeningId;} public Seat getSeat(){return seat;} public BigDecimal getPrice(){return price;} }
