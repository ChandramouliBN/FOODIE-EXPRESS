package com.tap.DAO;

import java.util.List;

import com.tap.model.Restaurant;

public interface RestaurantDAO {
	void addRestaurant(Restaurant r);
	Restaurant getRestaurant(int restaurantId);
	void UpdateRestaurant(Restaurant u);
	void deleteRestaurant(int restaurantId);
	List<Restaurant> getAllRestaurant();
	
}