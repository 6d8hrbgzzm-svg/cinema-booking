package kz.cinema.model;
import kz.cinema.exception.CinemaException;
public class Movie extends BaseEntity {
    private String title, genre, synopsis; private int durationMinutes; private String rating;
    public Movie(long id,String title,String genre,int durationMinutes,String rating,String synopsis){super(id);update(title,genre,durationMinutes,rating,synopsis);}
    public void update(String title,String genre,int duration,String rating,String synopsis){if(title==null||title.isBlank())throw new CinemaException("Фильм атауы бос болмауы керек");if(duration<1)throw new CinemaException("Ұзақтығы дұрыс емес");this.title=title.trim();this.genre=genre==null?"Drama":genre.trim();this.durationMinutes=duration;this.rating=rating==null?"PG-13":rating;this.synopsis=synopsis==null?"":synopsis;}
    public String getTitle(){return title;} public String getGenre(){return genre;} public int getDurationMinutes(){return durationMinutes;} public String getRating(){return rating;} public String getSynopsis(){return synopsis;}
    @Override public String toString(){return title+" · "+durationMinutes+" мин · "+rating;}
}
