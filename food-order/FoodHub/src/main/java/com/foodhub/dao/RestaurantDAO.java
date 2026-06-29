package com.foodhub.dao;

import java.util.List;

import com.foodhub.model.Restaurant;

public interface RestaurantDAO {
    List<Restaurant> getAllRestaurants();
    List<Restaurant> getRestaurantsByCity(String city);
    List<Restaurant> getRestaurantsByCuisine(String cuisine);
    List<Restaurant> getApprovedRestaurants();
    List<Restaurant> getPendingRestaurants();
    Restaurant getRestaurantById(Integer restaurantId);
    Integer createRestaurant(Restaurant restaurant);
    Boolean updateRestaurant(Restaurant restaurant);
    Boolean approveRestaurant(Integer restaurantId);
    Boolean deleteRestaurant(Integer restaurantId);
    Integer getTotalRestaurants();
    Integer getPendingCount();
}