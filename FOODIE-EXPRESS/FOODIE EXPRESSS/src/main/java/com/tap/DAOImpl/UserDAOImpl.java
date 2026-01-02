package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.UserDAO;
import com.tap.model.User;
import com.tap.utility.DBConnection;

public class UserDAOImpl implements UserDAO{

	
	
	

	@Override
	public void addUser(User u) {
		Connection connection = DBConnection.getConnection();
		String ADD_USER = "INSERT INTO `user` (`username`,`password`,`email`,`address`,`role`,`createdDate`,`lastLoginDate`)"
				+ "values(?,?,?,?,?,?,?)";
		
		try {
			PreparedStatement statement = connection.prepareStatement(ADD_USER);
			statement.setString(1, u.getUserName());
			statement.setString(2, u.getPassword());
			statement.setString(3, u.getEmail());
			statement.setString(4, u.getAddress());
			statement.setString(5,u.getRole());
			statement.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			statement.setTimestamp(7, new Timestamp(System.currentTimeMillis()));
			statement.executeUpdate();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		
	}

	@Override
	public User getUser(int userId) {
		String GET_USER = "SELECT * FROM `user` WHERE `userid` = ?";
		Connection connection = DBConnection.getConnection();
		User u = null;
		try {
			PreparedStatement statement = connection.prepareStatement(GET_USER);
			statement.setInt(1, userId);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next()) {
				int userid = executeQuery.getInt("userid");
				String username = executeQuery.getString("username");
				String password = executeQuery.getString("password");
				String email = executeQuery.getString("email");
				String address = executeQuery.getString("address");
				String role = executeQuery.getString("role");
				u = new User(userid ,username,password,email,address,role);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return u;
	}
	public User getUser(String emailId) {
		String GET_USER = "SELECT * FROM `user` WHERE `email` = ?";
		Connection connection = DBConnection.getConnection();
		User u = null;
		try {
			PreparedStatement statement = connection.prepareStatement(GET_USER);
			statement.setString(1, emailId);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next()) {
				int userid = executeQuery.getInt("userid");
				String username = executeQuery.getString("username");
				String password = executeQuery.getString("password");
				String email = executeQuery.getString("email");
				String address = executeQuery.getString("address");
				String role = executeQuery.getString("role");
				u = new User(userid ,username,password,email,address,role);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return u;
	}

	@Override
	public void UpdateUser(User u) {
		String UPDATE_USER = "UPDATE `user` SET `password` = ? ,`email`=? , `address` = ? , `role` = ? WHERE "
				+ "`userid` = ?"  ;
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(UPDATE_USER);
			
			statement.setString(1, u.getPassword());
			statement.setString(2, u.getEmail());
			statement.setString(3, u.getAddress());
			statement.setString(4,u.getRole());
			statement.setInt(5, u.getUserId());
			statement.executeUpdate();
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			
		}
		
	}

	@Override
	public void deleteUser(int userid) {
		String DELETE_USER = "DELETE FROM `user` WHERE `userid` = ?";
		try  {
			Connection connection = DBConnection.getConnection();
			PreparedStatement statement = connection.prepareStatement(DELETE_USER);
			statement.setInt(1, userid);
			statement.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public List<User> getAllUser() {
		String getAllUser = "SELECT * FROM `user`";
		Connection connection = DBConnection.getConnection();
		ArrayList<User> userList = null;
		try {
			userList = new ArrayList<User>();
			Statement statement = connection.createStatement();
			ResultSet executeQuery = statement.executeQuery(getAllUser);
			while(executeQuery.next()) {
				User user = new User();
				user.setUserId(executeQuery.getInt(1));
				user.setUserName(executeQuery.getString(2));
				user.setPassword(executeQuery.getString(3));
				user.setAddress(executeQuery.getString(4));
				user.setRole(executeQuery.getString(4));
				userList.add(user);
				
				
				
				
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
		return userList;
	}
	
	public String getPassword(String email) {
		String getPassword = "select `password` from `user` where `email` = ?";
		Connection connection = DBConnection.getConnection();
		 String password="";
		try {
			 PreparedStatement statement = connection.prepareStatement(getPassword);
			 statement.setString(1,email);
			 ResultSet executeQuery = statement.executeQuery();
			 while(executeQuery.next()) {
				 password=executeQuery.getString("password");
			 }
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return password;
		
	}

	
}
