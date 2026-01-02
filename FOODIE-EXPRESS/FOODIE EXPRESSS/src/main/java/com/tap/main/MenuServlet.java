package com.tap.main;


import java.io.IOException;
import java.util.List;
import com.tap.DAOImpl.MenuDAOImp;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@WebServlet("/menuServlet")
public class MenuServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		MenuDAOImp menuDAOImp = new MenuDAOImp();
		List<Menu> menuList = menuDAOImp.getAllMenuByRestaurantId(Integer.parseInt(req.getParameter("restaurantId")));
		req.setAttribute("menuList", menuList);
		RequestDispatcher requestDispatcher = req.getRequestDispatcher("menu.jsp");
		requestDispatcher.forward(req, resp);
	}
}
