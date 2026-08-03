package com.fooddelivery.test;

import com.fooddelivery.dao.RestaurantDAO;
import com.fooddelivery.dao.impl.RestaurantDAOImpl;
import com.fooddelivery.model.Restaurant;

import java.math.BigDecimal;
import java.util.List;

public class RestaurantDAOTest {

    public static void main(String[] args) {
        RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

        // 1. ADD
//        Restaurant newRestaurant = new Restaurant("Spice Garden", "Indian", 30,
//                "78 MG Road, Bengaluru", new BigDecimal("4.50"), true, "/images/spice_garden.png");
//        boolean added = restaurantDAO.addRestaurant(newRestaurant);
//        System.out.println("Add Restaurant: " + (added ? "SUCCESS" : "FAILED"));

        // 2. GET ALL
//        List<Restaurant> allRestaurants = restaurantDAO.getAllRestaurants();
//        System.out.println("\nAll Restaurants (" + allRestaurants.size() + "):");
//        allRestaurants.forEach(System.out::println);
//
//        if (allRestaurants.isEmpty()) {
//            System.out.println("No restaurants found, stopping test.");
//            return;
//        }
//
//        int testRestaurantID = allRestaurants.get(allRestaurants.size() - 1).getRestaurantID();
//
//        // 3. GET BY ID
//        Restaurant fetched = restaurantDAO.getRestaurantById(testRestaurantID);
//        System.out.println("\nGet Restaurant By ID (" + testRestaurantID + "): " + fetched);
//
//        // 4. UPDATE
//        if (fetched != null) {
//            fetched.setRating(new BigDecimal("4.80"));
//            fetched.setDeliveryTime(25);
//            boolean updated = restaurantDAO.updateRestaurant(fetched);
//            System.out.println("\nUpdate Restaurant: " + (updated ? "SUCCESS" : "FAILED"));
//            System.out.println("Updated Restaurant: " + restaurantDAO.getRestaurantById(testRestaurantID));
//        }
//
//        // 5. DELETE
//        boolean deleted = restaurantDAO.deleteRestaurant(testRestaurantID);
//        System.out.println("\nDelete Restaurant: " + (deleted ? "SUCCESS" : "FAILED"));
//        System.out.println("Verify Deletion: " + restaurantDAO.getRestaurantById(testRestaurantID));
    }
}
