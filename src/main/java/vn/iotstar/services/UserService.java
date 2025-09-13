package vn.iotstar.services;

import java.util.List;
import vn.iotstar.entity.Users;

public interface UserService {
    Users findByUsernameAndPassword(String username, String password);
    Users findById(int id);
    Users findByUsername(String username);
    Users findByEmail(String email);
    List<Users> findAll();
    void register(Users user);
    void update(Users user);
    void delete(int id);
}