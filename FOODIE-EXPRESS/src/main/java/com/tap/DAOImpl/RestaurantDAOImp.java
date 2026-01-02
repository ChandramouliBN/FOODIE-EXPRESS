package com.tap.DAOImpl;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.utility.DBConnection;

public class RestaurantDAOImp implements RestaurantDAO {

	@Override
	public void addRestaurant(Restaurant r) {
		 Connection connection = DBConnection.getConnection();
		 String ADD_RESTAURANT="INSERT INTO `restaurant` (`name`,`cuisineType`,`deliveryTime`,`address`,`adminUserId`,`rating`,`isActive`,`image`)"
		 		+ "values(?,?,?,?,?,?,?,?)";
		 try {
			PreparedStatement statement = connection.prepareStatement(ADD_RESTAURANT);
			statement.setString(1, r.getName());
			statement.setString(2, r.getCuisineType());
			statement.setString(3, r.getDeliveryTime());
			statement.setString(4, r.getAddress());
			statement.setInt(5, r.getAdminUserId());
			statement.setInt(6, r.getRating());
			statement.setBoolean(7, r.isActive());
			statement.setBlob(8, r.getImage());
			int executeUpdate = statement.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void UpdateRestaurant(Restaurant u) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Restaurant> getAllRestaurant() {
		String getAllRestaurant = "SELECT * FROM `restaurant`";
		ArrayList<Restaurant> Restaurants = null;
		Connection connection = DBConnection.getConnection();
		try {
			Restaurants = new ArrayList<Restaurant>();
			Statement statement = connection.createStatement();
			ResultSet executeQuery = statement.executeQuery(getAllRestaurant);
			while(executeQuery.next()) {
				
				Restaurant restaurant = new Restaurant();
				restaurant.setRestaurantId(executeQuery.getInt(1));
				restaurant.setName(executeQuery.getString("name"));
				restaurant.setCuisineType(executeQuery.getString("cuisineType"));
				restaurant.setDeliveryTime(executeQuery.getString("deliveryTime"));
				restaurant.setAddress(executeQuery.getString("address"));
				restaurant.setAdminUserId (Integer.parseInt(executeQuery.getString("adminUserId")));
				restaurant.setRating(Integer.parseInt(executeQuery.getString("rating")));
				restaurant.setActive(executeQuery.getBoolean("isActive"));
				restaurant.setImageurl(executeQuery.getString("imageurl"));
				Restaurants.add(restaurant);

			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return Restaurants;
	}

}
