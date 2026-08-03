package com.fooddelivery.dao;

import com.fooddelivery.model.OrderItem;

import java.util.List;

public interface OrderItemDAO {

    boolean addOrderItem(OrderItem orderItem);

    boolean updateOrderItem(OrderItem orderItem);

    boolean deleteOrderItem(int orderItemID);

    OrderItem getOrderItemById(int orderItemID);

    List<OrderItem> getAllOrderItems();
}
