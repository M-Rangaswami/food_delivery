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


@WebServlet("/register")
public class RegisterServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		String name = req.getParameter("name");
		String email = req.getParameter("email");
		String password = req.getParameter("password");
		String address = req.getParameter("address");
		String role = req.getParameter("role");
		
		String hashpw = BCrypt.hashpw(password, BCrypt.gensalt(12));
		
		User user = new User(name,hashpw,email,address,role);
		UserDAOImpl userDAOImpl = new UserDAOImpl();
		boolean b = userDAOImpl.addUser(user);
		
		if(b==true) {
			resp.sendRedirect("login.html");
		}
		else {
			resp.sendRedirect("register.html");
		}
	}

}
