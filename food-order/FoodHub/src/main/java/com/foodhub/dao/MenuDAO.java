package com.foodhub.dao;

import java.util.List;

import com.foodhub.model.MenuItem;

public interface MenuDAO {
    List<MenuItem> getMenuByRestaurantId(Integer restaurantId);
    List<MenuItem> getMenuByCategory(Integer restaurantId, String category);
    MenuItem getMenuItemById(Integer itemId);
    Integer addMenuItem(MenuItem item);
    Boolean updateMenuItem(MenuItem item);
    Boolean deleteMenuItem(Integer itemId);
    Boolean updateAvailability(Integer itemId, Boolean available);
}