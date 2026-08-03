package com.fooddelivery.dao;

import com.fooddelivery.model.Order;

import java.util.List;

public interface OrderDAO {

    boolean addOrder(Order order);

    boolean updateOrder(Order order);

    boolean deleteOrder(int orderID);

    Order getOrderById(int orderID);

    List<Order> getAllOrders();
}
