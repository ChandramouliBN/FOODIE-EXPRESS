package com.tap.main;

import java.io.IOException;

import com.tap.DAOImpl.MenuDAOImp;
import com.tap.model.Cart;
import com.tap.model.CartItems;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet{
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		HttpSession session = req.getSession();
		Cart cart = (Cart)session.getAttribute("cart");
		
		String restaurantIdStr = req.getParameter("restaurantId");
		if (restaurantIdStr != null) {
			int restaurantId = Integer.parseInt(restaurantIdStr);
			Integer oldRestaurantId = (Integer)session.getAttribute("oldRestaurantId");
			
			if(cart == null || oldRestaurantId == null || oldRestaurantId != restaurantId) {
				cart = new Cart();
				session.setAttribute("cart", cart);
				session.setAttribute("oldRestaurantId", restaurantId);
			}
		} else if (cart == null) {
			cart = new Cart();
			session.setAttribute("cart", cart);
		}

		String action = req.getParameter("action");
		if(action != null) {
			if(action.equals("add")) {
				addItemToCart(req, cart);
			} else if(action.equals("update")) {
				UpdateItemOfCart(req, cart);
			} else if(action.equals("delete")){
				deleteItemFromCart(req, cart);
			}
		}
		
		res.sendRedirect("cart.jsp");
	}
	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int itemId = Integer.parseInt(req.getParameter("itemId"));
		int quantity = Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAOImp menuDAOImp = new MenuDAOImp();
		Menu menu = menuDAOImp.getMenu(itemId);
		
		if (menu != null) {
			String itemName = menu.getItemName();
			int price = menu.getPrice();
			String imageurl = menu.getImageurl();
			CartItems cartItem = new CartItems(itemId, itemName, quantity, price,imageurl);
			cart.addItem(cartItem);
		}
	}
	
	
	
	
	
	
	
	private void UpdateItemOfCart(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int itemId =Integer.parseInt(req.getParameter("itemId")) ;
		int quantity =Integer.parseInt(req.getParameter("quantity")) ;
		cart.updateItem(itemId, quantity);
		
		
		
	}
	private void deleteItemFromCart(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int itemId =Integer.parseInt(req.getParameter("itemId")) ;
		cart.removeItem(itemId);
		
	}

	

	

	
	


}
