package kz.cinema.interfaces;
import kz.cinema.model.SeatCategory;
import java.math.BigDecimal;
public interface PricePolicy { BigDecimal priceFor(SeatCategory category); }
