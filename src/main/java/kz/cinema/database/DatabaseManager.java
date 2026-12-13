package kz.cinema.database;
import java.sql.*; import java.time.LocalDateTime;
public final class DatabaseManager {
 private static final String URL="jdbc:sqlite:cinema.db";
 private DatabaseManager(){}
 public static Connection connect() throws SQLException {Connection c=DriverManager.getConnection(URL);try(Statement s=c.createStatement()){s.execute("PRAGMA foreign_keys=ON");}return c;}
 public static void initialize(){try(Connection c=connect();Statement s=c.createStatement()){
 s.execute("CREATE TABLE IF NOT EXISTS movies(id INTEGER PRIMARY KEY AUTOINCREMENT,title TEXT NOT NULL,genre TEXT,duration INTEGER,rating TEXT,synopsis TEXT)");
 s.execute("CREATE TABLE IF NOT EXISTS screenings(id INTEGER PRIMARY KEY AUTOINCREMENT,movie_id INTEGER NOT NULL,hall INTEGER NOT NULL,starts_at TEXT NOT NULL,FOREIGN KEY(movie_id) REFERENCES movies(id) ON DELETE CASCADE)");
 s.execute("CREATE TABLE IF NOT EXISTS bookings(id INTEGER PRIMARY KEY AUTOINCREMENT,screening_id INTEGER NOT NULL,customer TEXT NOT NULL,created_at TEXT NOT NULL,FOREIGN KEY(screening_id) REFERENCES screenings(id))");
 s.execute("CREATE TABLE IF NOT EXISTS tickets(id INTEGER PRIMARY KEY AUTOINCREMENT,booking_id INTEGER NOT NULL,screening_id INTEGER NOT NULL,row_no INTEGER NOT NULL,seat_no INTEGER NOT NULL,category TEXT NOT NULL,price REAL NOT NULL,UNIQUE(screening_id,row_no,seat_no),FOREIGN KEY(booking_id) REFERENCES bookings(id) ON DELETE CASCADE)");
 try(ResultSet r=s.executeQuery("SELECT COUNT(*) FROM movies")){if(r.next()&&r.getInt(1)==0){s.executeUpdate("INSERT INTO movies(title,genre,duration,rating,synopsis) VALUES ('Interstellar','Sci-Fi',169,'PG-13','A journey beyond the stars'),('The Grand Budapest Hotel','Comedy',99,'R','A legendary hotel and its concierge'),('Dune: Part Two','Sci-Fi',166,'PG-13','The desert planet awaits')");s.executeUpdate("INSERT INTO screenings(movie_id,hall,starts_at) VALUES (1,1,'"+LocalDateTime.now().plusHours(2).withSecond(0).withNano(0)+"'),(2,2,'"+LocalDateTime.now().plusHours(4).withSecond(0).withNano(0)+"'),(3,1,'"+LocalDateTime.now().plusDays(1).withHour(19).withMinute(30).withSecond(0).withNano(0)+"')");}}
 }catch(SQLException e){throw new IllegalStateException("Дерекқорды іске қосу мүмкін болмады",e);}}
}
