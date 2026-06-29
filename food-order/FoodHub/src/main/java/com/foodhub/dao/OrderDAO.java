package com.foodhub.dao;

import java.util.List;

import com.foodhub.model.Order;
import com.foodhub.model.OrderItem;

public interface OrderDAO {
    Integer createOrder(Order order);
    Boolean addOrderItems(Integer orderId, List<OrderItem> items);
    Order getOrderById(Integer orderId);
    List<Order> getOrdersByUserId(Integer userId);
    List<Order> getOrdersByRestaurantId(Integer restaurantId);
    List<Order> getAllOrders();
    Boolean updateOrderStatus(Integer orderId, String status);
    Boolean updatePaymentStatus(Integer orderId, String status);
    Integer getTotalOrders();
    Integer getPendingOrders();
    Double getTotalRevenue();
}