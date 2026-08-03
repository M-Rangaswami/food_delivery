package com.fooddelivery.dao;

import com.fooddelivery.model.Restaurant;

import java.util.List;

public interface RestaurantDAO {

    boolean addRestaurant(Restaurant restaurant);

    boolean updateRestaurant(Restaurant restaurant);

    boolean deleteRestaurant(int restaurantID);

    Restaurant getRestaurantById(int restaurantID);

    List<Restaurant> getAllRestaurants();
}
