package com.gamestore.dao;

import com.gamestore.model.User;

public interface UserDAO {

    // Register new user
    boolean registerUser(User user);

    // Login user
    User loginUser(String email, String password);

    // Get user by ID
    User getUserById(int id);
}