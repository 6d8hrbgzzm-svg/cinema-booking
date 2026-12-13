package kz.cinema.model;
import java.time.LocalDateTime;
import kz.cinema.exception.CinemaException;
public class Screening extends BaseEntity {
    private final long movieId; private final int hall; private final LocalDateTime startsAt;
    public Screening(long id,long movieId,int hall,LocalDateTime startsAt){super(id);if(movieId<1||hall<1||startsAt==null)throw new CinemaException("Данные сеанса некорректны");this.movieId=movieId;this.hall=hall;this.startsAt=startsAt;}
    public long getMovieId(){return movieId;} public int getHall(){return hall;} public LocalDateTime getStartsAt(){return startsAt;}
}
