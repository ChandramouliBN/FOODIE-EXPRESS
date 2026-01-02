package com.tap.DAO;

import java.util.List;

import com.tap.model.Order;

public interface OrderDAO {
	int addOrder(Order o);
	Order getOrder(int orderId);
	void UpdateOrder(Order u);
	void deleteOrder(int orderId);
	List<Order> getAllOrder();
}
