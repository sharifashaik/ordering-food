package com.foodhub.servlet;

import java.io.IOException;
import java.util.List;

import com.foodhub.dao.OrderDAO;
import com.foodhub.dao.OrderDAOImpl;
import com.foodhub.dao.RestaurantDAO;
import com.foodhub.dao.RestaurantDAOImpl;
import com.foodhub.dao.UserDAO;
import com.foodhub.dao.UserDAOImpl;
import com.foodhub.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminDashboard")
public class AdminDashboardServlet extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();
    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();
    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.jsp");
            return;
        }

        // Get statistics
        Integer totalUsers = userDAO.getTotalUsers();
        Integer totalRestaurants = restaurantDAO.getTotalRestaurants();
        Integer pendingRestaurants = restaurantDAO.getPendingCount();
        Integer totalOrders = orderDAO.getTotalOrders();
        Integer pendingOrders = orderDAO.getPendingOrders();
        Double totalRevenue = orderDAO.getTotalRevenue();

        req.setAttribute("totalUsers", totalUsers);
        req.setAttribute("totalRestaurants", totalRestaurants);
        req.setAttribute("pendingRestaurants", pendingRestaurants);
        req.setAttribute("totalOrders", totalOrders);
        req.setAttribute("pendingOrders", pendingOrders);
        req.setAttribute("totalRevenue", String.format("%,.2f", totalRevenue));

        // Get recent orders
        List<Order> recentOrders = orderDAO.getAllOrders();
        if (recentOrders.size() > 5) {
            recentOrders = recentOrders.subList(0, 5);
        }
        req.setAttribute("recentOrders", recentOrders);

        // Get order status counts
        int pending = 0, confirmed = 0, preparing = 0, ready = 0, delivered = 0, cancelled = 0;
        for (Order order : orderDAO.getAllOrders()) {
            switch (order.getOrderStatus()) {
                case "pending": pending++; break;
                case "confirmed": confirmed++; break;
                case "preparing": preparing++; break;
                case "ready": ready++; break;
                case "delivered": delivered++; break;
                case "cancelled": cancelled++; break;
            }
        }
        req.setAttribute("pendingOrders", pending);
        req.setAttribute("confirmedOrders", confirmed);
        req.setAttribute("preparingOrders", preparing);
        req.setAttribute("readyOrders", ready);
        req.setAttribute("deliveredOrders", delivered);
        req.setAttribute("cancelledOrders", cancelled);

        req.getRequestDispatcher("admin-dashboard.jsp").forward(req, resp);
    }
}