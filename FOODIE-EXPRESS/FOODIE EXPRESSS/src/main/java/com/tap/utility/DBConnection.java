package com.tap.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	private static String PASSWORD = "root";
	private static String USERNAME = "root";
	private static String URL = "jdbc:mysql://localhost:3306/TAPPROJECT";
	private static Connection connection = null;
	public static Connection getConnection() {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			 connection = DriverManager.getConnection(URL , USERNAME , PASSWORD);
			 
			
		} catch (ClassNotFoundException e) {
			 	
			e.printStackTrace();
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		return connection;
	}
}
