package com.fooddelivery.test;

import com.fooddelivery.dao.MenuDAO;
import com.fooddelivery.dao.impl.MenuDAOImpl;
import com.fooddelivery.model.Menu;

import java.math.BigDecimal;
import java.util.List;

public class MenuDAOTest {

    // NOTE: Update this to an existing RestaurantID in your DB before running.
    private static final int SAMPLE_RESTAURANT_ID = 1;

    public static void main(String[] args) {
        MenuDAO menuDAO = new MenuDAOImpl();

        // 1. ADD
//        Menu newMenu = new Menu(SAMPLE_RESTAURANT_ID, "Paneer Butter Masala",
//                "Cottage cheese in a rich tomato gravy", new BigDecimal("220.00"),
//                true, "/images/paneer_butter_masala.png");
//        boolean added = menuDAO.addMenu(newMenu);
//        System.out.println("Add Menu Item: " + (added ? "SUCCESS" : "FAILED"));

        // 2. GET ALL
//        List<Menu> allMenus = menuDAO.getAllMenus();
//        System.out.println("\nAll Menu Items (" + allMenus.size() + "):");
//        allMenus.forEach(System.out::println);
//
//        if (allMenus.isEmpty()) {
//            System.out.println("No menu items found, stopping test.");
//            return;
//        }
//
//        int testMenuID = allMenus.get(allMenus.size() - 1).getMenuID();
//
//        // 3. GET BY ID
//        Menu fetched = menuDAO.getMenuById(testMenuID);
//        System.out.println("\nGet Menu Item By ID (" + testMenuID + "): " + fetched);
//
//        // 4. UPDATE
//        if (fetched != null) {
//            fetched.setPrice(new BigDecimal("240.00"));
//            fetched.setAvailable(false);
//            boolean updated = menuDAO.updateMenu(fetched);
//            System.out.println("\nUpdate Menu Item: " + (updated ? "SUCCESS" : "FAILED"));
//            System.out.println("Updated Menu Item: " + menuDAO.getMenuById(testMenuID));
//        }
//
//        // 5. DELETE
//        boolean deleted = menuDAO.deleteMenu(testMenuID);
//        System.out.println("\nDelete Menu Item: " + (deleted ? "SUCCESS" : "FAILED"));
//        System.out.println("Verify Deletion: " + menuDAO.getMenuById(testMenuID));
    }
}
