package com.fooddelivery.test;

import com.fooddelivery.dao.OrderDAO;
import com.fooddelivery.dao.impl.OrderDAOImpl;
import com.fooddelivery.model.Order;

import java.math.BigDecimal;
import java.util.List;

public class OrderDAOTest {

    // NOTE: Update these to existing UserID / RestaurantID values in your DB before running.
    private static final int SAMPLE_USER_ID = 1;
    private static final int SAMPLE_RESTAURANT_ID = 1;

    public static void main(String[] args) {
        OrderDAO orderDAO = new OrderDAOImpl();

        // 1. ADD
//        Order newOrder = new Order(SAMPLE_USER_ID, new BigDecimal("560.00"),
//                "PENDING", "UPI", SAMPLE_RESTAURANT_ID);
//        boolean added = orderDAO.addOrder(newOrder);
//        System.out.println("Add Order: " + (added ? "SUCCESS" : "FAILED"));

        // 2. GET ALL
//        List<Order> allOrders = orderDAO.getAllOrders();
//        System.out.println("\nAll Orders (" + allOrders.size() + "):");
//        allOrders.forEach(System.out::println);
//
//        if (allOrders.isEmpty()) {
//            System.out.println("No orders found, stopping test.");
//            return;
//        }
//
//        int testOrderID = allOrders.get(allOrders.size() - 1).getOrderID();
//
//        // 3. GET BY ID
//        Order fetched = orderDAO.getOrderById(testOrderID);
//        System.out.println("\nGet Order By ID (" + testOrderID + "): " + fetched);
//
//        // 4. UPDATE
//        if (fetched != null) {
//            fetched.setStatus("CONFIRMED");
//            fetched.setTotalAmount(new BigDecimal("600.00"));
//            boolean updated = orderDAO.updateOrder(fetched);
//            System.out.println("\nUpdate Order: " + (updated ? "SUCCESS" : "FAILED"));
//            System.out.println("Updated Order: " + orderDAO.getOrderById(testOrderID));
//        }
//
//        // 5. DELETE
//        boolean deleted = orderDAO.deleteOrder(testOrderID);
//        System.out.println("\nDelete Order: " + (deleted ? "SUCCESS" : "FAILED"));
//        System.out.println("Verify Deletion: " + orderDAO.getOrderById(testOrderID));
    }
}
