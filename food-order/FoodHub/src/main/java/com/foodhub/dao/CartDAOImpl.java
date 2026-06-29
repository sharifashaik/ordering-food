package com.foodhub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.foodhub.model.CartItem;
import com.foodhub.utility.DBConnection;

public class CartDAOImpl implements CartDAO {
    private Connection con;

    public CartDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public List<CartItem> getCartByUserId(Integer userId) {
        List<CartItem> cartItems = new ArrayList<>();
        String query = "SELECT c.*, m.item_name, m.price, m.category, m.is_veg, r.restaurant_name " +
                       "FROM cart c " +
                       "JOIN menu_items m ON c.menu_item_id = m.item_id " +
                       "JOIN restaurants r ON c.restaurant_id = r.restaurant_id " +
                       "WHERE c.user_id = ? ORDER BY c.added_at DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                CartItem item = new CartItem();
                item.setCartId(rs.getInt("cart_id"));
                item.setUserId(rs.getInt("user_id"));
                item.setMenuItemId(rs.getInt("menu_item_id"));
                item.setRestaurantId(rs.getInt("restaurant_id"));
                item.setQuantity(rs.getInt("quantity"));
                item.setItemName(rs.getString("item_name"));
                item.setPrice(rs.getDouble("price"));
                item.setCategory(rs.getString("category"));
                item.setIsVeg(rs.getBoolean("is_veg"));
                item.setRestaurantName(rs.getString("restaurant_name"));
                cartItems.add(item);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return cartItems;
    }

    @Override
    public Boolean addToCart(Integer userId, Integer menuItemId, Integer quantity) {
        // Check if item already in cart
        if (isItemInCart(userId, menuItemId)) {
            String updateQuery = "UPDATE cart SET quantity = quantity + ? WHERE user_id = ? AND menu_item_id = ?";
            try {
                PreparedStatement ps = con.prepareStatement(updateQuery);
                ps.setInt(1, quantity);
                ps.setInt(2, userId);
                ps.setInt(3, menuItemId);
                int rows = ps.executeUpdate();
                return rows > 0;
            } catch (SQLException e) {
                e.printStackTrace();
            }
            return false;
        } else {
            // Get restaurant_id from menu item
            String getRestaurantQuery = "SELECT restaurant_id FROM menu_items WHERE item_id = ?";
            try {
                PreparedStatement ps = con.prepareStatement(getRestaurantQuery);
                ps.setInt(1, menuItemId);
                ResultSet rs = ps.executeQuery();
                if (rs.next()) {
                    Integer restaurantId = rs.getInt("restaurant_id");
                    
                    String insertQuery = "INSERT INTO cart (user_id, menu_item_id, restaurant_id, quantity) VALUES (?, ?, ?, ?)";
                    ps = con.prepareStatement(insertQuery);
                    ps.setInt(1, userId);
                    ps.setInt(2, menuItemId);
                    ps.setInt(3, restaurantId);
                    ps.setInt(4, quantity);
                    int rows = ps.executeUpdate();
                    return rows > 0;
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    @Override
    public Boolean updateCartQuantity(Integer cartId, Integer quantity) {
        String query = "UPDATE cart SET quantity = ? WHERE cart_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, quantity);
            ps.setInt(2, cartId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean removeFromCart(Integer cartId) {
        String query = "DELETE FROM cart WHERE cart_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, cartId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean clearCart(Integer userId) {
        String query = "DELETE FROM cart WHERE user_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Integer getCartCount(Integer userId) {
        String query = "SELECT SUM(quantity) FROM cart WHERE user_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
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
    public Double getCartTotal(Integer userId) {
        String query = "SELECT SUM(c.quantity * m.price) FROM cart c JOIN menu_items m ON c.menu_item_id = m.item_id WHERE c.user_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    @Override
    public Boolean isItemInCart(Integer userId, Integer menuItemId) {
        String query = "SELECT COUNT(*) FROM cart WHERE user_id = ? AND menu_item_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ps.setInt(2, menuItemId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}