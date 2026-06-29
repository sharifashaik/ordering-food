package com.foodhub.dao;

import com.foodhub.model.User;

public interface UserDAO {
    boolean saveUser(User user);
    User loginUser(String email, String password);
    boolean emailExists(String email);
    User getUserById(Integer userId);
    int getTotalUsers();
}