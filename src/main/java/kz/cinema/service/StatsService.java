package kz.cinema.service;
import kz.cinema.repository.BookingRepository;import java.util.*;
public class StatsService {private final BookingRepository repository=new BookingRepository();public List<Map<String,Object>> byScreening(){return repository.stats();}}
