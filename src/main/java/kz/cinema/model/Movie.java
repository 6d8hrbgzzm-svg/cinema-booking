package kz.cinema.model;
import kz.cinema.exception.CinemaException;
import java.net.URI;
public class Movie extends BaseEntity {
    private String title, genre, synopsis, posterUrl, trailerUrl; private int durationMinutes; private String rating;
    public Movie(long id,String title,String genre,int durationMinutes,String rating,String synopsis){this(id,title,genre,durationMinutes,rating,synopsis,"","");}
    public Movie(long id,String title,String genre,int durationMinutes,String rating,String synopsis,String posterUrl,String trailerUrl){super(id);update(title,genre,durationMinutes,rating,synopsis,posterUrl,trailerUrl);}
    public void update(String title,String genre,int duration,String rating,String synopsis){update(title,genre,duration,rating,synopsis,posterUrl,trailerUrl);}
    public void update(String title,String genre,int duration,String rating,String synopsis,String posterUrl,String trailerUrl){if(title==null||title.isBlank())throw new CinemaException("Название фильма не может быть пустым");if(duration<1)throw new CinemaException("Длительность должна быть положительной");validateMediaUrl(posterUrl);validateMediaUrl(trailerUrl);this.title=title.trim();this.genre=genre==null?"Драма":genre.trim();this.durationMinutes=duration;this.rating=rating==null?"12+":rating;this.synopsis=synopsis==null?"":synopsis;this.posterUrl=posterUrl==null?"":posterUrl.trim();this.trailerUrl=trailerUrl==null?"":trailerUrl.trim();}
    private void validateMediaUrl(String value){if(value==null||value.isBlank())return;try{URI uri=URI.create(value.trim());if(!("https".equalsIgnoreCase(uri.getScheme())||"http".equalsIgnoreCase(uri.getScheme()))||uri.getHost()==null)throw new IllegalArgumentException();}catch(IllegalArgumentException exception){throw new CinemaException("Ссылки на постер и трейлер должны быть HTTP или HTTPS адресами");}}
    public String getTitle(){return title;} public String getGenre(){return genre;} public int getDurationMinutes(){return durationMinutes;} public String getRating(){return rating;} public String getSynopsis(){return synopsis;} public String getPosterUrl(){return posterUrl;} public String getTrailerUrl(){return trailerUrl;}
    @Override public String toString(){return title+" · "+durationMinutes+" мин · "+rating;}
}
