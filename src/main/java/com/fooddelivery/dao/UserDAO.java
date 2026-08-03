package com.fooddelivery.dao;

import com.fooddelivery.model.User;

import java.util.List;

public interface UserDAO {

    boolean addUser(User user);

    boolean updateUser(User user);

    boolean deleteUser(int userID);

    User getUserById(int userID);
    
    User getUserByName(String name);

    List<User> getAllUsers();
}
