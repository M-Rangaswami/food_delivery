package com.fooddelivery.test;

import com.fooddelivery.dao.OrderItemDAO;
import com.fooddelivery.dao.impl.OrderItemDAOImpl;
import com.fooddelivery.model.OrderItem;

import java.math.BigDecimal;
import java.util.List;

public class OrderItemDAOTest {

    // NOTE: Update these to existing OrderID / MenuID values in your DB before running.
    private static final int SAMPLE_ORDER_ID = 1;
    private static final int SAMPLE_MENU_ID = 1;

    public static void main(String[] args) {
        OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

        // 1. ADD
//        OrderItem newOrderItem = new OrderItem(SAMPLE_ORDER_ID, SAMPLE_MENU_ID, 3, new BigDecimal("940.00"));
//        boolean added = orderItemDAO.addOrderItem(newOrderItem);
//        System.out.println("Add Order Item: " + (added ? "SUCCESS" : "FAILED"));

        // 2. GET ALL
//        List<OrderItem> allOrderItems = orderItemDAO.getAllOrderItems();
//        System.out.println("\nAll Order Items (" + allOrderItems.size() + "):");
//        allOrderItems.forEach(System.out::println);
//
//        if (allOrderItems.isEmpty()) {
//            System.out.println("No order items found, stopping test.");
//            return;
//        }
//
//        int testOrderItemID = allOrderItems.get(allOrderItems.size() - 1).getOrderItemID();

//        // 3. GET BY ID
//        OrderItem fetched = orderItemDAO.getOrderItemById(testOrderItemID);
//        System.out.println("\nGet Order Item By ID (" + testOrderItemID + "): " + fetched);
//
//        // 4. UPDATE
//        if (fetched != null) {
//            fetched.setQuantity(3);
//            fetched.setItemTotal(new BigDecimal("660.00"));
//            boolean updated = orderItemDAO.updateOrderItem(fetched);
//            System.out.println("\nUpdate Order Item: " + (updated ? "SUCCESS" : "FAILED"));
//            System.out.println("Updated Order Item: " + orderItemDAO.getOrderItemById(testOrderItemID));
//        }
//
//        // 5. DELETE
//        boolean deleted = orderItemDAO.deleteOrderItem(testOrderItemID);
//        System.out.println("\nDelete Order Item: " + (deleted ? "SUCCESS" : "FAILED"));
//        System.out.println("Verify Deletion: " + orderItemDAO.getOrderItemById(testOrderItemID));
    }
}
