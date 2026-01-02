package com.tap.main;

import java.io.IOException;

import com.tap.DAO.OrderDAO;
import com.tap.DAO.OrderItemDAO;
import com.tap.DAOImpl.OrderDAOImp;
import com.tap.DAOImpl.OrderItemDAOImp;
import com.tap.model.Cart;
import com.tap.model.CartItems;
import com.tap.model.Order;
import com.tap.model.OrderItem;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
@WebServlet("/checkoutServlet")
public class CheckOutServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
	HttpSession session = req.getSession(); 
	Cart cart = (Cart)session.getAttribute("cart");
	Integer restaurantId = (Integer)session.getAttribute("oldRestaurantId");
	User user = (User)session.getAttribute("user");
	if(user == null) {
		RequestDispatcher rd = req.getRequestDispatcher("login.html");
		rd.forward(req, resp);
	}
	if(cart != null && user != null && !cart.getItems().isEmpty()) {
		int userId = user.getUserId();
		int rId = restaurantId;
		String address = req.getParameter("address");
		String pm =req.getParameter("paymentMethod");
		String status = "pending";
		int totalamount = 0;
		for(CartItems item :cart.getItems().values()) {
			totalamount+= item.getQuantity() * item.getPrice();
			
		}
		Order order = new Order(userId,rId,address,pm,status,totalamount);
		OrderDAO orderDAO = new OrderDAOImp();
		int orderId = orderDAO.addOrder(order);
		
		for(CartItems item :cart.getItems().values()) {
			int quantity = item.getQuantity();
			int total_amount = item.getTotalPrice();
			OrderItem orderItem = new OrderItem(orderId,quantity,total_amount);
			System.out.println(orderItem);
			OrderItemDAO orderItemDAO = new OrderItemDAOImp();
			orderItemDAO.addOrderItem(orderItem);
		}
		session.removeAttribute("cart");
		session.removeAttribute("oldRestaurantId");
		
		resp.sendRedirect("ordersuccess.jsp");
		
	}
	}
}
