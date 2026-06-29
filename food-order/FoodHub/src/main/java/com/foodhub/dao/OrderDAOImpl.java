//package com.foodhub.dao;
//
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.sql.SQLException;
//import java.sql.Statement;
//import java.sql.Timestamp;
//import java.util.ArrayList;
//import java.util.List;
//
//import com.foodhub.model.Order;
//import com.foodhub.model.OrderItem;
//import com.foodhub.utility.DBConnection;
//
//public class OrderDAOImpl implements OrderDAO {
//    private Connection con;
//
//    public OrderDAOImpl() {
//        con = DBConnection.getConnection();
//    }
//
//    @Override
//    public Integer createOrder(Order order) {
//        String query = "INSERT INTO orders (user_id, restaurant_id, order_number, total_amount, delivery_fee, tax_amount, grand_total, delivery_address, delivery_instructions, special_requests, estimated_delivery_time) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
//            ps.setInt(1, order.getUserId());
//            ps.setInt(2, order.getRestaurantId());
//            ps.setString(3, order.getOrderNumber());
//            ps.setDouble(4, order.getTotalAmount());
//            ps.setDouble(5, order.getDeliveryFee());
//            ps.setDouble(6, order.getTaxAmount());
//            ps.setDouble(7, order.getGrandTotal());
//            ps.setString(8, order.getDeliveryAddress());
//            ps.setString(9, order.getDeliveryInstructions());
//            ps.setString(10, order.getSpecialRequests());
//            ps.setTimestamp(11, order.getEstimatedDeliveryTime());
//            
//            int rows = ps.executeUpdate();
//            if (rows > 0) {
//                ResultSet keys = ps.getGeneratedKeys();
//                if (keys.next()) {
//                    return keys.getInt(1);
//                }
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return -1;
//    }
//
//    @Override
//    public Boolean addOrderItems(Integer orderId, List<OrderItem> items) {
//        String query = "INSERT INTO order_items (order_id, menu_item_id, quantity, unit_price, total_price, special_instructions) VALUES (?, ?, ?, ?, ?, ?)";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            for (OrderItem item : items) {
//                ps.setInt(1, orderId);
//                ps.setInt(2, item.getMenuItemId());
//                ps.setInt(3, item.getQuantity());
//                ps.setDouble(4, item.getUnitPrice());
//                ps.setDouble(5, item.getTotalPrice());
//                ps.setString(6, item.getSpecialInstructions());
//                ps.addBatch();
//            }
//            int[] results = ps.executeBatch();
//            return results.length == items.size();
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    @Override
//    public Order getOrderById(Integer orderId) {
//        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id WHERE o.order_id = ?";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setInt(1, orderId);
//            ResultSet rs = ps.executeQuery();
//            
//            if (rs.next()) {
//                Order order = mapOrder(rs);
//                order.setRestaurantName(rs.getString("restaurant_name"));
//                return order;
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return null;
//    }
//
//    @Override
//    public List<Order> getOrdersByUserId(Integer userId) {
//        List<Order> orders = new ArrayList<>();
//        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id WHERE o.user_id = ? ORDER BY o.order_date DESC";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setInt(1, userId);
//            ResultSet rs = ps.executeQuery();
//            
//            while (rs.next()) {
//                Order order = mapOrder(rs);
//                order.setRestaurantName(rs.getString("restaurant_name"));
//                orders.add(order);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return orders;
//    }
//
//    @Override
//    public List<Order> getOrdersByRestaurantId(Integer restaurantId) {
//        List<Order> orders = new ArrayList<>();
//        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id WHERE o.restaurant_id = ? ORDER BY o.order_date DESC";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setInt(1, restaurantId);
//            ResultSet rs = ps.executeQuery();
//            
//            while (rs.next()) {
//                Order order = mapOrder(rs);
//                order.setRestaurantName(rs.getString("restaurant_name"));
//                orders.add(order);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return orders;
//    }
//
//    @Override
//    public List<Order> getAllOrders() {
//        List<Order> orders = new ArrayList<>();
//        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id ORDER BY o.order_date DESC";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ResultSet rs = ps.executeQuery();
//            
//            while (rs.next()) {
//                Order order = mapOrder(rs);
//                order.setRestaurantName(rs.getString("restaurant_name"));
//                orders.add(order);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return orders;
//    }
//
//    @Override
//    public Boolean updateOrderStatus(Integer orderId, String status) {
//        String query = "UPDATE orders SET order_status = ? WHERE order_id = ?";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setString(1, status);
//            ps.setInt(2, orderId);
//            int rows = ps.executeUpdate();
//            return rows > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    @Override
//    public Boolean updatePaymentStatus(Integer orderId, String status) {
//        String query = "UPDATE orders SET payment_status = ? WHERE order_id = ?";
//        
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ps.setString(1, status);
//            ps.setInt(2, orderId);
//            int rows = ps.executeUpdate();
//            return rows > 0;
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return false;
//    }
//
//    @Override
//    public Integer getTotalOrders() {
//        String query = "SELECT COUNT(*) FROM orders";
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return rs.getInt(1);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return 0;
//    }
//
//    @Override
//    public Integer getPendingOrders() {
//        String query = "SELECT COUNT(*) FROM orders WHERE order_status = 'pending' OR order_status = 'confirmed'";
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return rs.getInt(1);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return 0;
//    }
//
//    @Override
//    public Double getTotalRevenue() {
//        String query = "SELECT COALESCE(SUM(grand_total), 0) FROM orders WHERE order_status = 'delivered' AND payment_status = 'completed'";
//        try {
//            PreparedStatement ps = con.prepareStatement(query);
//            ResultSet rs = ps.executeQuery();
//            if (rs.next()) {
//                return rs.getDouble(1);
//            }
//        } catch (SQLException e) {
//            e.printStackTrace();
//        }
//        return 0.0;
//    }
//
//    private Order mapOrder(ResultSet rs) throws SQLException {
//        Order order = new Order();
//        order.setOrderId(rs.getInt("order_id"));
//        order.setUserId(rs.getInt("user_id"));
//        order.setRestaurantId(rs.getInt("restaurant_id"));
//        order.setOrderNumber(rs.getString("order_number"));
//        order.setOrderDate(rs.getTimestamp("order_date"));
//        order.setTotalAmount(rs.getDouble("total_amount"));
//        order.setDeliveryFee(rs.getDouble("delivery_fee"));
//        order.setTaxAmount(rs.getDouble("tax_amount"));
//        order.setGrandTotal(rs.getDouble("grand_total"));
//        order.setOrderStatus(rs.getString("order_status"));
//        order.setPaymentStatus(rs.getString("payment_status"));
//        order.setPaymentMethod(rs.getString("payment_method"));
//        order.setDeliveryAddress(rs.getString("delivery_address"));
//        order.setDeliveryInstructions(rs.getString("delivery_instructions"));
//        order.setSpecialRequests(rs.getString("special_requests"));
//        order.setEstimatedDeliveryTime(rs.getTimestamp("estimated_delivery_time"));
//        order.setDeliveredAt(rs.getTimestamp("delivered_at"));
//        return order;
//    }
//}
package com.foodhub.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.foodhub.model.Order;
import com.foodhub.model.OrderItem;
import com.foodhub.utility.DBConnection;

public class OrderDAOImpl implements OrderDAO {
    private Connection con;

    public OrderDAOImpl() {
        con = DBConnection.getConnection();
    }

    @Override
    public Integer createOrder(Order order) {
        String query = "INSERT INTO orders (user_id, restaurant_id, order_number, total_amount, delivery_fee, tax_amount, grand_total, delivery_address, delivery_instructions, special_requests, estimated_delivery_time, order_status, payment_status, payment_method) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, order.getUserId());
            ps.setInt(2, order.getRestaurantId());
            ps.setString(3, order.getOrderNumber());
            ps.setDouble(4, order.getTotalAmount());
            ps.setDouble(5, order.getDeliveryFee());
            ps.setDouble(6, order.getTaxAmount());
            ps.setDouble(7, order.getGrandTotal());
            ps.setString(8, order.getDeliveryAddress());
            ps.setString(9, order.getDeliveryInstructions());
            ps.setString(10, order.getSpecialRequests());
            ps.setTimestamp(11, order.getEstimatedDeliveryTime());
            ps.setString(12, order.getOrderStatus());
            ps.setString(13, order.getPaymentStatus());
            ps.setString(14, order.getPaymentMethod());
            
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
    public Order getOrderById(Integer orderId) {
        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id WHERE o.order_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, orderId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Order order = mapOrder(rs);
                order.setRestaurantName(rs.getString("restaurant_name"));
                return order;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<Order> getOrdersByUserId(Integer userId) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id WHERE o.user_id = ? ORDER BY o.order_date DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Order order = mapOrder(rs);
                order.setRestaurantName(rs.getString("restaurant_name"));
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public List<Order> getOrdersByRestaurantId(Integer restaurantId) {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id WHERE o.restaurant_id = ? ORDER BY o.order_date DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setInt(1, restaurantId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Order order = mapOrder(rs);
                order.setRestaurantName(rs.getString("restaurant_name"));
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();
        String query = "SELECT o.*, r.restaurant_name FROM orders o JOIN restaurants r ON o.restaurant_id = r.restaurant_id ORDER BY o.order_date DESC";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Order order = mapOrder(rs);
                order.setRestaurantName(rs.getString("restaurant_name"));
                orders.add(order);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return orders;
    }

    @Override
    public Boolean updateOrderStatus(Integer orderId, String status) {
        String query = "UPDATE orders SET order_status = ? WHERE order_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, orderId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Boolean updatePaymentStatus(Integer orderId, String status) {
        String query = "UPDATE orders SET payment_status = ? WHERE order_id = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ps.setString(1, status);
            ps.setInt(2, orderId);
            int rows = ps.executeUpdate();
            return rows > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    @Override
    public Integer getTotalOrders() {
        String query = "SELECT COUNT(*) FROM orders";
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
    public Integer getPendingOrders() {
        String query = "SELECT COUNT(*) FROM orders WHERE order_status = 'pending' OR order_status = 'confirmed'";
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
    public Double getTotalRevenue() {
        String query = "SELECT COALESCE(SUM(grand_total), 0) FROM orders WHERE order_status = 'delivered' AND payment_status = 'completed'";
        try {
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    private Order mapOrder(ResultSet rs) throws SQLException {
        Order order = new Order();
        order.setOrderId(rs.getInt("order_id"));
        order.setUserId(rs.getInt("user_id"));
        order.setRestaurantId(rs.getInt("restaurant_id"));
        order.setOrderNumber(rs.getString("order_number"));
        order.setOrderDate(rs.getTimestamp("order_date"));
        order.setTotalAmount(rs.getDouble("total_amount"));
        order.setDeliveryFee(rs.getDouble("delivery_fee"));
        order.setTaxAmount(rs.getDouble("tax_amount"));
        order.setGrandTotal(rs.getDouble("grand_total"));
        order.setOrderStatus(rs.getString("order_status"));
        order.setPaymentStatus(rs.getString("payment_status"));
        order.setPaymentMethod(rs.getString("payment_method"));
        order.setDeliveryAddress(rs.getString("delivery_address"));
        order.setDeliveryInstructions(rs.getString("delivery_instructions"));
        order.setSpecialRequests(rs.getString("special_requests"));
        order.setEstimatedDeliveryTime(rs.getTimestamp("estimated_delivery_time"));
        order.setDeliveredAt(rs.getTimestamp("delivered_at"));
        return order;
    }

	@Override
	public Boolean addOrderItems(Integer orderId, List<OrderItem> items) {
		// TODO Auto-generated method stub
		return null;
	}
}