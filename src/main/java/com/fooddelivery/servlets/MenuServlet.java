package com.fooddelivery.servlets;

import java.io.IOException;
import java.util.List;

import com.fooddelivery.dao.impl.MenuDAOImpl;
import com.fooddelivery.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet{
	
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		
		  int restaurantID = Integer.parseInt(req.getParameter("RestaurantID"));

		     MenuDAOImpl menuDAOImpl = new MenuDAOImpl();

		    List<Menu> menuList = (List<Menu>)menuDAOImpl.getMenusByRestaurantId(restaurantID);

		    req.setAttribute("menuList", menuList);

		    RequestDispatcher rd = req.getRequestDispatcher("menu.jsp");
		    rd.forward(req, resp);
	}

}
