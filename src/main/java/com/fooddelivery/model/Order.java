package com.fooddelivery.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Maps to the "OrderTable" table (named OrderTable in SQL since ORDER is a reserved word).
 */
public class Order {

    private int orderID;
    private int userID;
    private Timestamp orderDate;
    private BigDecimal totalAmount;
    private String status;          // PENDING, CONFIRMED, PREPARING, OUT_FOR_DELIVERY, DELIVERED, CANCELLED
    private String paymentMethod;   // CASH, CARD, UPI, WALLET
    private int restaurantID;

    public Order() {
    }

    public Order(int orderID, int userID, Timestamp orderDate, BigDecimal totalAmount,
                 String status, String paymentMethod, int restaurantID) {
        this.orderID = orderID;
        this.userID = userID;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.restaurantID = restaurantID;
    }

    public Order(int userID, BigDecimal totalAmount, String status,
                 String paymentMethod, int restaurantID) {
        this.userID = userID;
        this.totalAmount = totalAmount;
        this.status = status;
        this.paymentMethod = paymentMethod;
        this.restaurantID = restaurantID;
    }

    public int getOrderID() {
        return orderID;
    }

    public void setOrderID(int orderID) {
        this.orderID = orderID;
    }

    public int getUserID() {
        return userID;
    }

    public void setUserID(int userID) {
        this.userID = userID;
    }

    public Timestamp getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(Timestamp orderDate) {
        this.orderDate = orderDate;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public int getRestaurantID() {
        return restaurantID;
    }

    public void setRestaurantID(int restaurantID) {
        this.restaurantID = restaurantID;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderID=" + orderID +
                ", userID=" + userID +
                ", orderDate=" + orderDate +
                ", totalAmount=" + totalAmount +
                ", status='" + status + '\'' +
                ", paymentMethod='" + paymentMethod + '\'' +
                ", restaurantID=" + restaurantID +
                '}';
    }
}
