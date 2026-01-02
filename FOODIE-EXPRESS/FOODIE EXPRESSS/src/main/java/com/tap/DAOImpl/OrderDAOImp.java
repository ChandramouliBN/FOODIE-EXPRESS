package com.tap.DAOImpl;
//import java.beans.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;

import com.tap.DAO.OrderDAO;
import com.tap.model.Order;
import com.tap.utility.DBConnection;

public class OrderDAOImp implements OrderDAO {

	@Override
	public int addOrder(Order o) {
		int orderId =0;
		// TODO Auto-generated method stub
		String ADD_ORDER="INSERT INTO `order` (`userId`,`restaurantId`,`address`,`payment_mode`,`status`,`order_date`,`total_amount`)"
				+ "values(?,?,?,?,?,?,?)";
		Connection connection = DBConnection.getConnection();
		try {
			PreparedStatement statement = connection.prepareStatement(ADD_ORDER, Statement.RETURN_GENERATED_KEYS);
			statement.setInt(1, o.getUserId());
			statement.setInt(2, o.getRestaurantId());
			statement.setString(3, o.getAddress());
			statement.setString(4, o.getPaymentMode());
			statement.setString(5, o.getStatus());
			statement.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
			statement.setInt(7, o.getTotal_amount());
			
			int executeUpdate = statement.executeUpdate();
			ResultSet keys = statement.getGeneratedKeys();
			if(keys.next()) {
				orderId = keys.getInt(1);
			}
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return orderId;
	}

	@Override
	public Order getOrder(int orderId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void UpdateOrder(Order u) {
		// TODO Auto-generated method stub

	}

	@Override
	public void deleteOrder(int orderId) {
		// TODO Auto-generated method stub

	}

	@Override
	public List<Order> getAllOrder() {
		// TODO Auto-generated method stub
		return null;
	}

}
