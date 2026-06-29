package com.foodhub.model;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private Integer orderId;
    private Integer userId;
    private Integer restaurantId;
    private String orderNumber;
    private Timestamp orderDate;
    private Double totalAmount;
    private Double deliveryFee;
    private Double taxAmount;
    private Double grandTotal;
    private String orderStatus;
    private String paymentStatus;
    private String paymentMethod;
    private String deliveryAddress;
    private String deliveryInstructions;
    private String specialRequests;
    private Timestamp estimatedDeliveryTime;
    private Timestamp deliveredAt;
    
    // Helper fields
    private String restaurantName;
    private List<OrderItem> orderItems = new ArrayList<>();

    // Constructors
    public Order() {}

    public Order(Integer userId, Integer restaurantId, String deliveryAddress) {
        this.userId = userId;
        this.restaurantId = restaurantId;
        this.deliveryAddress = deliveryAddress;
        this.orderStatus = "pending";
        this.paymentStatus = "pending";
        this.totalAmount = 0.0;
        this.deliveryFee = 0.0;
        this.taxAmount = 0.0;
        this.grandTotal = 0.0;
        this.orderItems = new ArrayList<>();
    }

    // Getters and Setters
    public Integer getOrderId() { return orderId; }
    public void setOrderId(Integer orderId) { this.orderId = orderId; }
    
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }
    
    public Integer getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Integer restaurantId) { this.restaurantId = restaurantId; }
    
    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }
    
    public Timestamp getOrderDate() { return orderDate; }
    public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }
    
    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) { this.totalAmount = totalAmount; }
    
    public Double getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(Double deliveryFee) { this.deliveryFee = deliveryFee; }
    
    public Double getTaxAmount() { return taxAmount; }
    public void setTaxAmount(Double taxAmount) { this.taxAmount = taxAmount; }
    
    public Double getGrandTotal() { return grandTotal; }
    public void setGrandTotal(Double grandTotal) { this.grandTotal = grandTotal; }
    
    public String getOrderStatus() { return orderStatus; }
    public void setOrderStatus(String orderStatus) { this.orderStatus = orderStatus; }
    
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    
    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }
    
    public String getDeliveryAddress() { return deliveryAddress; }
    public void setDeliveryAddress(String deliveryAddress) { this.deliveryAddress = deliveryAddress; }
    
    public String getDeliveryInstructions() { return deliveryInstructions; }
    public void setDeliveryInstructions(String deliveryInstructions) { this.deliveryInstructions = deliveryInstructions; }
    
    public String getSpecialRequests() { return specialRequests; }
    public void setSpecialRequests(String specialRequests) { this.specialRequests = specialRequests; }
    
    public Timestamp getEstimatedDeliveryTime() { return estimatedDeliveryTime; }
    public void setEstimatedDeliveryTime(Timestamp estimatedDeliveryTime) { this.estimatedDeliveryTime = estimatedDeliveryTime; }
    
    public Timestamp getDeliveredAt() { return deliveredAt; }
    public void setDeliveredAt(Timestamp deliveredAt) { this.deliveredAt = deliveredAt; }
    
    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }
    
    public List<OrderItem> getOrderItems() { return orderItems; }
    public void setOrderItems(List<OrderItem> orderItems) { 
        this.orderItems = orderItems; 
        recalculateTotals();
    }
    
    // Helper methods
    public void addOrderItem(OrderItem item) {
        this.orderItems.add(item);
        recalculateTotals();
    }
    
    public void addOrderItems(List<OrderItem> items) {
        this.orderItems.addAll(items);
        recalculateTotals();
    }
    
    public void recalculateTotals() {
        this.totalAmount = 0.0;
        for (OrderItem item : orderItems) {
            if (item != null && item.getTotalPrice() != null) {
                this.totalAmount += item.getTotalPrice();
            }
        }
        this.taxAmount = this.totalAmount * 0.05;
        this.deliveryFee = 40.0;
        this.grandTotal = this.totalAmount + this.taxAmount + this.deliveryFee;
    }
    
    public int getItemCount() {
        int count = 0;
        for (OrderItem item : orderItems) {
            if (item != null && item.getQuantity() != null) {
                count += item.getQuantity();
            }
        }
        return count;
    }

    @Override
    public String toString() {
        return "Order{" +
                "orderId=" + orderId +
                ", orderNumber='" + orderNumber + '\'' +
                ", grandTotal=" + grandTotal +
                ", orderStatus='" + orderStatus + '\'' +
                '}';
    }
}