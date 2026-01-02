package com.tap.DAO;
import java.util.List;

import com.tap.model.OrderItem;
public interface OrderItemDAO {
	void addOrderItem(OrderItem o);
	List getOrderItem(int orderId );
}
