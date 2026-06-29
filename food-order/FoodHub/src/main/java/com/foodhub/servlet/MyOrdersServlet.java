package com.foodhub.servlet;

import java.io.IOException;
import java.util.List;

import com.foodhub.dao.OrderDAO;
import com.foodhub.dao.OrderDAOImpl;
import com.foodhub.model.Order;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/MyOrders")
public class MyOrdersServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId");
        
        // Get all orders for this user
        List<Order> orders = orderDAO.getOrdersByUserId(userId);
        
        // Get order status counts
        int pending = 0, confirmed = 0, preparing = 0, ready = 0, delivered = 0, cancelled = 0;
        for (Order order : orders) {
            switch (order.getOrderStatus()) {
                case "pending": pending++; break;
                case "confirmed": confirmed++; break;
                case "preparing": preparing++; break;
                case "ready": ready++; break;
                case "delivered": delivered++; break;
                case "cancelled": cancelled++; break;
            }
        }
        
        req.setAttribute("orders", orders);
        req.setAttribute("pendingCount", pending);
        req.setAttribute("confirmedCount", confirmed);
        req.setAttribute("preparingCount", preparing);
        req.setAttribute("readyCount", ready);
        req.setAttribute("deliveredCount", delivered);
        req.setAttribute("cancelledCount", cancelled);
        
        req.getRequestDispatcher("my-orders.jsp").forward(req, resp);
    }
}