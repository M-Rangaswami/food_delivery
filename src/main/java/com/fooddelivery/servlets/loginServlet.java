package com.fooddelivery.servlets;

import java.io.IOException;

import org.mindrot.jbcrypt.BCrypt;

import com.fooddelivery.dao.impl.UserDAOImpl;
import com.fooddelivery.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class loginServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String password=req.getParameter("password");
		
		HttpSession session = req.getSession();
		
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		User user = userDAOImpl.getUserByName(name);
		String dbpassword = user.getPassword();
		
		if(BCrypt.checkpw(password, dbpassword)) {
			session.setAttribute("user", user);
			resp.sendRedirect("restaurant");
		}
		else {
			resp.sendRedirect("login.html");
		}
	}
}
