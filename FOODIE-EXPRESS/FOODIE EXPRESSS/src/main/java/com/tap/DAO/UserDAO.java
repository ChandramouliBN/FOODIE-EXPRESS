package com.tap.DAO;

import java.util.List;

import com.tap.model.User;

public interface UserDAO {
	void addUser(User u);
	User getUser(int userId);
	void UpdateUser(User u);
	void deleteUser(int userid);
	List<User> getAllUser();
	
	
}
