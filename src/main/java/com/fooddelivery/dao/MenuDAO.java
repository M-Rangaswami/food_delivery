package com.fooddelivery.dao;

import com.fooddelivery.model.Menu;

import java.util.List;

public interface MenuDAO {

    boolean addMenu(Menu menu);

    boolean updateMenu(Menu menu);

    boolean deleteMenu(int menuID);

    Menu getMenuById(int menuID);
    List<Menu> getMenusByRestaurantId(int restaurantID);


    List<Menu> getAllMenus();
}
