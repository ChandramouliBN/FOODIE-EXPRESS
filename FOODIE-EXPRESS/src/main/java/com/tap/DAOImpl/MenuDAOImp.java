package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.DAO.MenuDAO;
import com.tap.model.Menu;
import com.tap.utility.DBConnection;

public class MenuDAOImp implements MenuDAO {

	@Override
	public void addMenu(Menu m) {
		// TODO Auto-generated method stub

	}

	@Override
	public Menu getMenu(int menuId) {
		String GET_MENU="SELECT * FROM `menu` WHERE `menuId` = ?";
		Connection connection = DBConnection.getConnection();
		Menu menu = null;
		try {
			PreparedStatement statement = connection.prepareStatement(GET_MENU);
			statement.setInt(1, menuId);
			ResultSet executeQuery = statement.executeQuery();
			
				
			while(executeQuery.next()) {
				int restaurantId =executeQuery.getInt("restaurantId");
				String itemname =executeQuery.getString("itemname");
				String discription =executeQuery.getString("description");
				int price =executeQuery.getInt("price");
				boolean isavailable = executeQuery.getBoolean("isavailable");
				String imageurl =executeQuery.getString("imageurl");
				menu = new Menu(menuId,restaurantId,itemname,discription,price,isavailable,imageurl);
			}
				
				
				
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return menu;
	}

	@Override
	public void UpdateMenu(Menu u) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteMenu(int menuId) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Menu> getAllMenu() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Menu> getAllMenuByRestaurantId(int RestaurantId) {
		String getMenuById="SELECT * FROM `menu` WHERE `restaurantId` = ?";
		Connection connection = DBConnection.getConnection();
		ArrayList<Menu> list = null;
		try {
			list = new ArrayList<Menu>();
			PreparedStatement statement = connection.prepareStatement(getMenuById);
			statement.setInt(1,RestaurantId);
			ResultSet executeQuery = statement.executeQuery();
			while(executeQuery.next()) {
				int menuId =executeQuery.getInt("menuId");
				int restaurantId =executeQuery.getInt("restaurantId");
				String itemname =executeQuery.getString("itemname");
				String discription =executeQuery.getString("description");
				int price =executeQuery.getInt("price");
				boolean isavailable = executeQuery.getBoolean("isavailable");
				String imageurl =executeQuery.getString("imageurl");
				Menu menu = new Menu(menuId,restaurantId,itemname,discription,price,isavailable,imageurl);
				list.add(menu);
			}
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
	}

}
