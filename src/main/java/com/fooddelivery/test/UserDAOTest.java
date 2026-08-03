package com.fooddelivery.test;

import com.fooddelivery.dao.UserDAO;
import com.fooddelivery.dao.impl.UserDAOImpl;
import com.fooddelivery.model.User;

import java.util.List;

public class UserDAOTest {

    public static void main(String[] args) {
        UserDAO userDAO = new UserDAOImpl();

//        // 1. ADD
//        User newUser = new User("john_doe", "pass123", "john@example.com",
//                "123 Main St, Bengaluru", "CUSTOMER");
//        boolean added = userDAO.addUser(newUser);
//        System.out.println("Add User: " + (added ? "SUCCESS" : "FAILED"));

//        // 2. GET ALL (to find the ID we just inserted)
//        List<User> allUsers = userDAO.getAllUsers();
//        System.out.println("\nAll Users (" + allUsers.size() + "):");
//        allUsers.forEach(System.out::println);
//
//        if (allUsers.isEmpty()) {
//            System.out.println("No users found, stopping test.");
//            return;
//        }
//
//        int testUserID = allUsers.get(allUsers.size() - 1).getUserID();
//
//        // 3. GET BY ID
//        User fetched = userDAO.getUserById(testUserID);
//        System.out.println("\nGet User By ID (" + testUserID + "): " + fetched);
//
//        // 4. UPDATE
//        if (fetched != null) {
//            fetched.setAddress("456 Updated Street, Bengaluru");
//            fetched.setRole("ADMIN");
//            boolean updated = userDAO.updateUser(fetched);
//            System.out.println("\nUpdate User: " + (updated ? "SUCCESS" : "FAILED"));
//            System.out.println("Updated User: " + userDAO.getUserById(testUserID));
//        }
//
//        // 5. DELETE
//        boolean deleted = userDAO.deleteUser(testUserID);
//        System.out.println("\nDelete User: " + (deleted ? "SUCCESS" : "FAILED"));
//        System.out.println("Verify Deletion: " + userDAO.getUserById(testUserID));
    }
}
