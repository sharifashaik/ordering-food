package com.foodhub.servlet;

import java.io.IOException;

import com.foodhub.dao.OrderDAO;
import com.foodhub.dao.OrderDAOImpl;
import com.foodhub.dao.RestaurantDAO;
import com.foodhub.dao.RestaurantDAOImpl;
import com.foodhub.dao.UserDAO;
import com.foodhub.dao.UserDAOImpl;
import com.foodhub.model.Order;
import com.foodhub.model.OrderItem;
import com.foodhub.model.OrderSummary;
import com.foodhub.model.Restaurant;
import com.foodhub.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/OrderConfirmation")
public class OrderConfirmationServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();
    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String orderIdStr = req.getParameter("orderId");
        if (orderIdStr == null || orderIdStr.isEmpty()) {
            resp.sendRedirect("MyOrders");
            return;
        }

        try {
            Integer orderId = Integer.parseInt(orderIdStr);
            Order order = orderDAO.getOrderById(orderId);

            if (order == null) {
                session.setAttribute("errorMsg", "Order not found.");
                resp.sendRedirect("MyOrders");
                return;
            }

            // Verify order belongs to current user
            Integer userId = (Integer) session.getAttribute("userId");
            if (!order.getUserId().equals(userId) && !"admin".equals(session.getAttribute("role"))) {
                resp.sendRedirect("MyOrders");
                return;
            }

            // Get restaurant and user details
            Restaurant restaurant = restaurantDAO.getRestaurantById(order.getRestaurantId());
            User user = userDAO.getUserById(order.getUserId());

            // Get order items from the order object
            java.util.List<OrderItem> items = order.getOrderItems();

            // If items are empty, load them from database
            // For now, we'll use the items from the order object

            // Create order summary
            OrderSummary summary = new OrderSummary(order, items, restaurant, user);

            req.setAttribute("summary", summary);
            req.getRequestDispatcher("order-confirmation.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendRedirect("MyOrders");
        } catch (Exception e) {
            e.printStackTrace();
            session.setAttribute("errorMsg", "Error loading order details: " + e.getMessage());
            resp.sendRedirect("MyOrders");
        }
    }
}