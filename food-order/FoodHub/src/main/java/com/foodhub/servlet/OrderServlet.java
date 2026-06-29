package com.foodhub.servlet;

import java.io.IOException;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.foodhub.dao.CartDAO;
import com.foodhub.dao.CartDAOImpl;
import com.foodhub.dao.MenuDAO;
import com.foodhub.dao.MenuDAOImpl;
import com.foodhub.dao.OrderDAO;
import com.foodhub.dao.OrderDAOImpl;
import com.foodhub.model.CartItem;
import com.foodhub.model.MenuItem;
import com.foodhub.model.Order;
import com.foodhub.model.OrderItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();
    private CartDAO cartDAO = new CartDAOImpl();
    private MenuDAO menuDAO = new MenuDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String action = req.getParameter("action");
        String orderIdStr = req.getParameter("orderId");

        if ("cancel".equals(action) && orderIdStr != null) {
            try {
                Integer orderId = Integer.parseInt(orderIdStr);
                boolean cancelled = orderDAO.updateOrderStatus(orderId, "cancelled");
                if (cancelled) {
                    session.setAttribute("successMsg", "Order cancelled successfully!");
                } else {
                    session.setAttribute("errorMsg", "Failed to cancel order.");
                }
            } catch (NumberFormatException e) {
                session.setAttribute("errorMsg", "Invalid order ID.");
            }
            resp.sendRedirect("MyOrders");
        } else {
            resp.sendRedirect("MyOrders");
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId");
        String action = req.getParameter("action");

        if ("placeOrder".equals(action)) {
            placeOrder(req, resp, userId, session);
        } else if ("updateStatus".equals(action)) {
            updateOrderStatus(req, resp, session);
        } else {
            resp.sendRedirect("MyOrders");
        }
    }

    private void placeOrder(HttpServletRequest req, HttpServletResponse resp, Integer userId, HttpSession session) 
            throws ServletException, IOException {
        
        String deliveryAddress = req.getParameter("deliveryAddress");
        String paymentMethod = req.getParameter("paymentMethod");

        if (deliveryAddress == null || deliveryAddress.trim().isEmpty()) {
            req.setAttribute("errorMsg", "Delivery address is required!");
            req.getRequestDispatcher("checkout.jsp").forward(req, resp);
            return;
        }

        List<CartItem> cartItems = cartDAO.getCartByUserId(userId);
        if (cartItems.isEmpty()) {
            req.setAttribute("errorMsg", "Your cart is empty!");
            req.getRequestDispatcher("cart.jsp").forward(req, resp);
            return;
        }

        // Get restaurant ID from first cart item
        Integer restaurantId = cartItems.get(0).getRestaurantId();

        // Calculate totals
        Double subtotal = 0.0;
        for (CartItem item : cartItems) {
            subtotal += item.getPrice() * item.getQuantity();
        }
        
        Double tax = subtotal * 0.05; // 5% GST
        Double deliveryFee = 40.0; // Fixed delivery fee
        Double grandTotal = subtotal + tax + deliveryFee;

        // Generate order number
        String orderNumber = "ORD" + System.currentTimeMillis();

        // Create order
        Order order = new Order(userId, restaurantId, deliveryAddress);
        order.setOrderNumber(orderNumber);
        order.setTotalAmount(subtotal);
        order.setDeliveryFee(deliveryFee);
        order.setTaxAmount(tax);
        order.setGrandTotal(grandTotal);
        order.setPaymentMethod(paymentMethod);
        order.setOrderStatus("pending");
        order.setPaymentStatus("pending");
        order.setEstimatedDeliveryTime(Timestamp.valueOf(LocalDateTime.now().plusMinutes(30)));

        Integer orderId = orderDAO.createOrder(order);

        if (orderId > 0) {
            // Create order items - No setOrderId needed, OrderItem doesn't have it
            List<OrderItem> orderItems = new ArrayList<>();
            for (CartItem cartItem : cartItems) {
                MenuItem menuItem = menuDAO.getMenuItemById(cartItem.getMenuItemId());
                
                // Create OrderItem using constructor - orderId is not part of OrderItem
                OrderItem orderItem = new OrderItem(
                    cartItem.getMenuItemId(),
                    menuItem.getItemName(),
                    cartItem.getQuantity(),
                    menuItem.getPrice()
                );
                orderItems.add(orderItem);
            }

            // Add order items to the order
            order.setOrderItems(orderItems);

            // Clear the cart
            cartDAO.clearCart(userId);

            // Store in session and redirect - session is not null here
            session.setAttribute("lastOrderId", orderId);
            resp.sendRedirect("OrderConfirmation?orderId=" + orderId);
        } else {
            req.setAttribute("errorMsg", "Failed to create order. Please try again.");
            req.getRequestDispatcher("checkout.jsp").forward(req, resp);
        }
    }

    private void updateOrderStatus(HttpServletRequest req, HttpServletResponse resp, HttpSession session) 
            throws ServletException, IOException {
        
        String orderIdStr = req.getParameter("orderId");
        String status = req.getParameter("status");

        if (orderIdStr == null || status == null) {
            resp.sendRedirect("AdminOrders");
            return;
        }

        try {
            Integer orderId = Integer.parseInt(orderIdStr);
            boolean updated = orderDAO.updateOrderStatus(orderId, status);
            
            if (updated && "delivered".equals(status)) {
                // Update delivered timestamp
                // You can add this in the DAO if needed
            }
            
            if (updated) {
                session.setAttribute("successMsg", "Order status updated to " + status);
            } else {
                session.setAttribute("errorMsg", "Failed to update order status.");
            }
            
            resp.sendRedirect("AdminOrders");
        } catch (NumberFormatException e) {
            session.setAttribute("errorMsg", "Invalid order ID.");
            resp.sendRedirect("AdminOrders");
        }
    }
}