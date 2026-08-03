package com.fooddelivery.servlets;

import java.io.IOException;

import com.fooddelivery.dao.impl.MenuDAOImpl;
import com.fooddelivery.model.Cart;
import com.fooddelivery.model.CartItem;
import com.fooddelivery.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cartServlet")
public class CartServlet extends HttpServlet{
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		
		HttpSession session = req.getSession();
		Cart cart =(Cart) session.getAttribute("cart");
		int  newrestaurantID = Integer.parseInt(req.getParameter("restaurantID"));
		Integer restaurantID = (Integer)session.getAttribute("restaurantID");
		
		
		if(cart==null || restaurantID != newrestaurantID) {
			
			cart=new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantID", newrestaurantID);
		}
		
		
		String action=req.getParameter("action");
		
		if(action.equals("add")) {
			addItemToCart(req,cart);
		}
		else if(action.equals("update")) {
			updateItemToCart(req,cart);
		}
		else if(action.equals("remove")){
			removeItemToCart(req,cart);
		}
		
		RequestDispatcher rd = req.getRequestDispatcher("cart.jsp");
		rd.forward(req, resp);
	}

	private void removeItemToCart(HttpServletRequest req, Cart cart) {
		// TODO Auto-generated method stub
		int menuID=Integer.parseInt(req.getParameter("menuID"));
		cart.remove(menuID);
	}

	private void updateItemToCart(HttpServletRequest req, Cart cart) {
		int menuID=Integer.parseInt(req.getParameter("menuID"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		
		cart.updateItem(menuID,quantity);
		
	}

	private void addItemToCart(HttpServletRequest req, Cart cart) {
		int menuID = Integer.parseInt(req.getParameter("menuID"));
		int qty = Integer.parseInt(req.getParameter("qty"));
		
		MenuDAOImpl menuDAOImpl = new MenuDAOImpl();
		Menu menu = menuDAOImpl.getMenuById(menuID);
		
		HttpSession session = req.getSession();
		session.setAttribute("restaurantID",menu.getRestaurantID());
		
		CartItem cartItem = new CartItem(menu.getMenuID(), menu.getRestaurantID(),
			menu.getItemName(), menu.getPrice(), qty);
		
		cart.addItem(cartItem);
		
		
	}

	

}
