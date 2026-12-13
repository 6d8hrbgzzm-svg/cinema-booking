package kz.cinema.service;
import kz.cinema.model.*; import java.util.*;
public class AuthService {private final Map<String,User> users=new HashMap<>();public AuthService(){users.put("admin",new Admin("admin","admin123"));users.put("cashier",new Cashier("cashier","cashier123"));}public Optional<User> login(String username,String password){User u=users.get(username==null?"":username.trim());return u!=null&&u.authenticate(password)?Optional.of(u):Optional.empty();}}
