package kz.cinema;
import kz.cinema.exception.CinemaException;import kz.cinema.model.*;import kz.cinema.service.*;import org.junit.jupiter.api.Test;import java.math.BigDecimal;import java.util.List;import static org.junit.jupiter.api.Assertions.*;
class BookingServiceTest {
 @Test void standardSeatPriceIsCorrect(){assertEquals(new BigDecimal("2500"),new BookingService().priceFor(SeatCategory.STANDARD));}
 @Test void comfortSeatPriceIsCorrect(){assertEquals(new BigDecimal("3500"),new BookingService().priceFor(SeatCategory.COMFORT));}
 @Test void vipSeatPriceIsCorrect(){assertEquals(new BigDecimal("5000"),new BookingService().priceFor(SeatCategory.VIP));}
 @Test void blankMovieTitleIsRejected(){assertThrows(CinemaException.class,()->new Movie(0," ","Drama",100,"PG",""));}
 @Test void invalidDurationIsRejected(){assertThrows(CinemaException.class,()->new Movie(0,"Film","Drama",0,"PG",""));}
 @Test void bookingRequiresAtLeastOneSeat(){assertThrows(CinemaException.class,()->new BookingService().book(1,"A",List.of()));}
 @Test void duplicateSeatInRequestIsRejected(){Seat seat=new Seat(1,1,SeatCategory.VIP);assertThrows(CinemaException.class,()->new BookingService().book(1,"A",List.of(seat,seat)));}
 @Test void adminCanManageMoviesButCashierCannot(){assertTrue(new Admin("a","p").canManageMovies());assertFalse(new Cashier("c","p").canManageMovies());}
}
