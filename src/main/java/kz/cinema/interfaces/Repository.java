package kz.cinema.interfaces;
import java.util.List;
import java.util.Optional;
public interface Repository<T> { T save(T item); List<T> findAll(); Optional<T> findById(long id); void delete(long id); }
