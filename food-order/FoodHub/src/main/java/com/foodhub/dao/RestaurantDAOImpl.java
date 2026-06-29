package com.foodhub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodhub.model.Restaurant;
import com.foodhub.utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {
    private Connection con;

    public RestaurantDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE is_active = TRUE ORDER BY rating DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                restaurants.add(mapRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    @Override
    public List<Restaurant> getRestaurantsByCity(String city) {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE city = ? AND is_active = TRUE AND is_approved = TRUE ORDER BY rating DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, city);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                restaurants.add(mapRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    @Override
    public List<Restaurant> getRestaurantsByCuisine(String cuisine) {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE cuisine_type = ? AND is_active = TRUE AND is_approved = TRUE ORDER BY rating DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, cuisine);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                restaurants.add(mapRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    @Override
    public List<Restaurant> getApprovedRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE is_approved = TRUE AND is_active = TRUE ORDER BY rating DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                restaurants.add(mapRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    @Override
    public List<Restaurant> getPendingRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        String query = "SELECT * FROM restaurants WHERE is_approved = FALSE ORDER BY created_at DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                restaurants.add(mapRestaurant(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }

    @Override
    public Restaurant getRestaurantById(Integer restaurantId) {
        String query = "SELECT * FROM restaurants WHERE restaurant_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return mapRestaurant(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Integer createRestaurant(Restaurant restaurant) {
        String query = "INSERT INTO restaurants (restaurant_name, owner_id, cuisine_type, description, address, city, pincode, phone, email, image_url) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, restaurant.getRestaurantName());
            ps.setInt(2, restaurant.getOwnerId());
            ps.setString(3, restaurant.getCuisineType());
            ps.setString(4, restaurant.getDescription());
            ps.setString(5, restaurant.getAddress());
            ps.setString(6, restaurant.getCity());
            ps.setString(7, restaurant.getPincode());
            ps.setString(8, restaurant.getPhone());
            ps.setString(9, restaurant.getEmail());
            ps.setString(10, restaurant.getImageUrl());
            
            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    return keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }

    @Override
    public Boolean updateRestaurant(Restaurant restaurant) {
        String query = "UPDATE restaurants SET restaurant_name = ?, cuisine_type = ?, description = ?, address = ?, city = ?, pincode = ?, phone = ?, email = ?, image_url = ? WHERE restaurant_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, restaurant.getRestaurantName());
            ps.setString(2, restaurant.getCuisineType());
            ps.setString(3, restaurant.getDescription());
            ps.setString(4, restaurant.getAddress());
            ps.setString(5, restaurant.getCity());
            ps.setString(6, restaurant.getPincode());
            ps.setString(7, restaurant.getPhone());
            ps.setString(8, restaurant.getEmail());
            ps.setString(9, restaurant.getImageUrl());
            ps.setInt(10, restaurant.getRestaurantId());
            
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean approveRestaurant(Integer restaurantId) {
        String query = "UPDATE restaurants SET is_approved = TRUE WHERE restaurant_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, restaurantId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean deleteRestaurant(Integer restaurantId) {
        String query = "DELETE FROM restaurants WHERE restaurant_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, restaurantId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Integer getTotalRestaurants() {
        String query = "SELECT COUNT(*) FROM restaurants WHERE is_approved = TRUE";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public Integer getPendingCount() {
        String query = "SELECT COUNT(*) FROM restaurants WHERE is_approved = FALSE";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Restaurant mapRestaurant(ResultSet rs) throws SQLException {
        Restaurant r = new Restaurant();
        r.setRestaurantId(rs.getInt("restaurant_id"));
        r.setRestaurantName(rs.getString("restaurant_name"));
        r.setOwnerId(rs.getInt("owner_id"));
        r.setCuisineType(rs.getString("cuisine_type"));
        r.setDescription(rs.getString("description"));
        r.setAddress(rs.getString("address"));
        r.setCity(rs.getString("city"));
        r.setPincode(rs.getString("pincode"));
        r.setPhone(rs.getString("phone"));
        r.setEmail(rs.getString("email"));
        r.setRating(rs.getDouble("rating"));
        r.setTotalRatings(rs.getInt("total_ratings"));
        r.setImageUrl(rs.getString("image_url"));
        r.setIsActive(rs.getBoolean("is_active"));
        r.setIsApproved(rs.getBoolean("is_approved"));
        return r;
    }
}