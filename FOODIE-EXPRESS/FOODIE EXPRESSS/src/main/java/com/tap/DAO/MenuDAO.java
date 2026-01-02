package com.tap.DAO;

import java.util.List;

import com.tap.model.Menu;

public interface MenuDAO {
	void addMenu(Menu m);
	Menu getMenu(int menuId);
	void UpdateMenu(Menu u);
	void deleteMenu(int menuId);
	List<Menu> getAllMenu();
	List<Menu> getAllMenuByRestaurantId(int RestaurantId);
}
