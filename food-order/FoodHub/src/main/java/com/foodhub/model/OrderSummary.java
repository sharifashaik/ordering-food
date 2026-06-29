package com.foodhub.model;

import java.util.List;

public class OrderSummary {
    private Order order;
    private List<OrderItem> items;
    private Restaurant restaurant;
    private User user;
    private Double subtotal;
    private Double taxAmount;
    private Double deliveryFee;
    private Double grandTotal;

    // Default Constructor
    public OrderSummary() {
        this.subtotal = 0.0;
        this.taxAmount = 0.0;
        this.deliveryFee = 40.0;
        this.grandTotal = 0.0;
    }

    // Parameterized Constructor
    public OrderSummary(Order order, List<OrderItem> items, Restaurant restaurant, User user) {
        this.order = order;
        this.items = items;
        this.restaurant = restaurant;
        this.user = user;
        calculateTotals();
    }

    // Calculate totals from order items
    public void calculateTotals() {
        this.subtotal = 0.0;
        if (items != null) {
            for (OrderItem item : items) {
                if (item != null && item.getTotalPrice() != null) {
                    this.subtotal += item.getTotalPrice();
                }
            }
        }
        this.taxAmount = this.subtotal * 0.05; // 5% tax
        this.deliveryFee = 40.0; // Fixed delivery fee
        this.grandTotal = this.subtotal + this.taxAmount + this.deliveryFee;
    }

    // Getters and Setters
    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
        calculateTotals();
    }

    public Restaurant getRestaurant() {
        return restaurant;
    }

    public void setRestaurant(Restaurant restaurant) {
        this.restaurant = restaurant;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(Double taxAmount) {
        this.taxAmount = taxAmount;
    }

    public Double getDeliveryFee() {
        return deliveryFee;
    }

    public void setDeliveryFee(Double deliveryFee) {
        this.deliveryFee = deliveryFee;
    }

    public Double getGrandTotal() {
        return grandTotal;
    }

    public void setGrandTotal(Double grandTotal) {
        this.grandTotal = grandTotal;
    }

    @Override
    public String toString() {
        return "OrderSummary{" +
                "order=" + order +
                ", items=" + items +
                ", restaurant=" + restaurant +
                ", subtotal=" + subtotal +
                ", taxAmount=" + taxAmount +
                ", deliveryFee=" + deliveryFee +
                ", grandTotal=" + grandTotal +
                '}';
    }
}