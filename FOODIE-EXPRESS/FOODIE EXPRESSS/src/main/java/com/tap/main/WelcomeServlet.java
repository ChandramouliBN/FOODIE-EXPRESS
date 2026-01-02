package com.tap.main;

import java.io.IOException;
import java.util.List;

import com.tap.DAOImpl.RestaurantDAOImp;
import com.tap.model.Restaurant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/rest")
public class WelcomeServlet extends HttpServlet {
    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        RestaurantDAOImp restaurantDAO = new RestaurantDAOImp();
        List<Restaurant> allRestaurants = restaurantDAO.getAllRestaurant();
        
        req.setAttribute("allRestaurant", allRestaurants);
        RequestDispatcher requestDispatcher = req.getRequestDispatcher("Restaurant.jsp");
        requestDispatcher.forward(req, res);
    }
}
