package com.foodhub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.foodhub.model.MenuItem;
import com.foodhub.utility.DBConnection;

public class MenuDAOImpl implements MenuDAO {
    private Connection con;

    public MenuDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public List<MenuItem> getMenuByRestaurantId(Integer restaurantId) {
        List<MenuItem> menu = new ArrayList<>();
        String query = "SELECT * FROM menu_items WHERE restaurant_id = ? AND is_available = TRUE ORDER BY category, item_name";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                menu.add(mapMenuItem(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    @Override
    public List<MenuItem> getMenuByCategory(Integer restaurantId, String category) {
        List<MenuItem> menu = new ArrayList<>();
        String query = "SELECT * FROM menu_items WHERE restaurant_id = ? AND category = ? AND is_available = TRUE";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, restaurantId);
            ps.setString(2, category);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                menu.add(mapMenuItem(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return menu;
    }

    @Override
    public MenuItem getMenuItemById(Integer itemId) {
        String query = "SELECT * FROM menu_items WHERE item_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, itemId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                return mapMenuItem(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public Integer addMenuItem(MenuItem item) {
        String query = "INSERT INTO menu_items (restaurant_id, item_name, category, description, price, discounted_price, is_veg, preparation_time, image_url) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, item.getRestaurantId());
            ps.setString(2, item.getItemName());
            ps.setString(3, item.getCategory());
            ps.setString(4, item.getDescription());
            ps.setDouble(5, item.getPrice());
            ps.setDouble(6, item.getDiscountedPrice());
            ps.setBoolean(7, item.getIsVeg());
            ps.setInt(8, item.getPreparationTime());
            ps.setString(9, item.getImageUrl());
            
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
    public Boolean updateMenuItem(MenuItem item) {
        String query = "UPDATE menu_items SET item_name = ?, category = ?, description = ?, price = ?, discounted_price = ?, is_veg = ?, preparation_time = ?, image_url = ? WHERE item_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, item.getItemName());
            ps.setString(2, item.getCategory());
            ps.setString(3, item.getDescription());
            ps.setDouble(4, item.getPrice());
            ps.setDouble(5, item.getDiscountedPrice());
            ps.setBoolean(6, item.getIsVeg());
            ps.setInt(7, item.getPreparationTime());
            ps.setString(8, item.getImageUrl());
            ps.setInt(9, item.getItemId());
            
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean deleteMenuItem(Integer itemId) {
        String query = "DELETE FROM menu_items WHERE item_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, itemId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean updateAvailability(Integer itemId, Boolean available) {
        String query = "UPDATE menu_items SET is_available = ? WHERE item_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setBoolean(1, available);
            ps.setInt(2, itemId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private MenuItem mapMenuItem(ResultSet rs) throws SQLException {
        MenuItem item = new MenuItem();
        item.setItemId(rs.getInt("item_id"));
        item.setRestaurantId(rs.getInt("restaurant_id"));
        item.setItemName(rs.getString("item_name"));
        item.setCategory(rs.getString("category"));
        item.setDescription(rs.getString("description"));
        item.setPrice(rs.getDouble("price"));
        item.setDiscountedPrice(rs.getDouble("discounted_price"));
        item.setIsVeg(rs.getBoolean("is_veg"));
        item.setIsAvailable(rs.getBoolean("is_available"));
        item.setIsFeatured(rs.getBoolean("is_featured"));
        item.setPreparationTime(rs.getInt("preparation_time"));
        item.setImageUrl(rs.getString("image_url"));
        return item;
    }
}