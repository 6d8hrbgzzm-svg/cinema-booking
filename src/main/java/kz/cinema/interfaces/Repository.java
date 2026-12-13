package kz.cinema.interfaces;

import java.util.List;
import java.util.Optional;

public interface Repository<T> {
    T save(T entity);            // Create
    Optional<T> findById(int id); // Read одного
    List<T> findAll();           // Read всех
    void update(T entity);       // Update
    void delete(int id);         // Delete
}