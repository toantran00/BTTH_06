package vn.iotstar.dao;

import java.util.List;

import vn.iotstar.entity.Users;

public interface UserDao {
	 Users findByUsernameAndPassword(String username, String password);
	    Users findById(int id);
	    Users findByUsername(String username);
	    Users findByEmail(String email);
	    List<Users> findAll();
	    void insert(Users user);
	    void update(Users user);
	    void delete(int id);
}
