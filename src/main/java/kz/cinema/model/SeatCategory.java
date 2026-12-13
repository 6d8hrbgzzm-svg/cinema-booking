package kz.cinema.model;
import java.math.BigDecimal;
public enum SeatCategory { STANDARD(new BigDecimal("2500")), COMFORT(new BigDecimal("3500")), VIP(new BigDecimal("5000")); private final BigDecimal price; SeatCategory(BigDecimal p){price=p;} public BigDecimal getBasePrice(){return price;} }
