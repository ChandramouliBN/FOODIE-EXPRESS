package com.tap.DAOImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import com.tap.DAO.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImp implements OrderItemDAO {

	@Override
	public void addOrderItem(OrderItem o) {
		String ADD = "INSERT INTO `order_item` (`orderId` ,`quantity`,`total_price`)"
				+ "values(?,?,?)";
		Connection connection = DBConnection.getConnection();
		PreparedStatement statement;
		try {
			statement = connection.prepareStatement(ADD);
			System.out.println(connection.getCatalog());

			statement.setInt(1, o.getOrderId());
			statement.setInt(2, o.getQuantity());
			
			statement.setInt(3, o.getTotalAmount());
			
			statement.executeUpdate();
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		

	}

	@Override
	public List getOrderItem(int orderId) {
		// TODO Auto-generated method stub
		return null;
	}

}
