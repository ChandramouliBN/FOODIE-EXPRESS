package com.tap.main;

import java.io.IOException;
import java.io.PrintWriter;

import com.tap.DAOImpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/callLoginServlet")
public class LoginServlet extends HttpServlet {
	int count = 3;
	@Override
	
	protected void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
		String email =req.getParameter("email");
		String password = req.getParameter("password");
		
		PrintWriter out = res.getWriter();
		res.setContentType("text/html");
		 UserDAOImpl userDAOImpl = new UserDAOImpl();
		 String ogpassword=userDAOImpl.getPassword(email);
		
		if(password.equals(ogpassword)) {
			out.print("Welcome "+email+" your Login is successful");
			HttpSession session = req.getSession();
			User user = userDAOImpl.getUser(email);
			
			session.setAttribute("user", user);
			
		}
		else if(ogpassword == "") {
			out.print("error, This email is not registered. Please sign up.");
//	        RequestDispatcher rd = req.getRequestDispatcher("index.html");
//	        rd.include(req, res);
//			res.sendRedirect("index.html");
	           
	        
		}
		else if(count > 0) {
			out.print("Invalid password. "+count+" chances remaining");
			count--;
//			RequestDispatcher rd = req.getRequestDispatcher("index.html");
//			rd.include(req, res);
			
		}
		else {
			out.print("Your account is blocked. Please contact admin.");
		}
		
	}
}
