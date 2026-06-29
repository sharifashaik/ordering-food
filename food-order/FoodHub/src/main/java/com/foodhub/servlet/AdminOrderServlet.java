//package com.foodhub.servlet;
//
//import java.io.IOException;
//import java.util.List;
//
//import com.foodhub.dao.OrderDAO;
//import com.foodhub.dao.OrderDAOImpl;
//import com.foodhub.model.Order;
//
//import jakarta.servlet.ServletException;
//import jakarta.servlet.annotation.WebServlet;
//import jakarta.servlet.http.HttpServlet;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import jakarta.servlet.http.HttpSession;
//
//@WebServlet("/AdminOrders")
//public class AdminOrderServlet extends HttpServlet {
//
//    private OrderDAO orderDAO = new OrderDAOImpl();
//
//    @Override
//    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session = req.getSession(false);
//        if (session == null || !"admin".equals(session.getAttribute("role"))) {
//            resp.sendRedirect("login.jsp");
//            return;
//        }
//
//        String filter = req.getParameter("filter");
//        List<Order> orders;
//
//        if (filter != null && !"all".equals(filter) && !filter.isEmpty()) {
//            // Get orders by status
//            orders = orderDAO.getAllOrders();
//            orders.removeIf(o -> !o.getOrderStatus().equals(filter));
//        } else {
//            orders = orderDAO.getAllOrders();
//        }
//
//        req.setAttribute("orders", orders);
//        req.setAttribute("filter", filter != null ? filter : "all");
//        req.getRequestDispatcher("admin-orders.jsp").forward(req, resp);
//    }
//
//    @Override
//    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        HttpSession session = req.getSession(false);
//        if (session == null || !"admin".equals(session.getAttribute("role"))) {
//            resp.sendRedirect("login.jsp");
//            return;
//        }
//
//        String action = req.getParameter("action");
//        String orderIdStr = req.getParameter("orderId");
//
//        if (orderIdStr == null || orderIdStr.isEmpty() || action == null) {
//            resp.sendRedirect("AdminOrders");
//            return;
//        }
//
//        try {
//            Integer orderId = Integer.parseInt(orderIdStr);
//            boolean success = false;
//
//            switch (action) {
//                case "confirm":
//                    success = orderDAO.updateOrderStatus(orderId, "confirmed");
//                    break;
//                case "preparing":
//                    success = orderDAO.updateOrderStatus(orderId, "preparing");
//                    break;
//                case "ready":
//                    success = orderDAO.updateOrderStatus(orderId, "ready");
//                    break;
//                case "deliver":
//                    success = orderDAO.updateOrderStatus(orderId, "delivered");
//                    break;
//                case "cancel":
//                    success = orderDAO.updateOrderStatus(orderId, "cancelled");
//                    break;
//                case "payment":
//                    success = orderDAO.updatePaymentStatus(orderId, "completed");
//                    break;
//                default:
//                    session.setAttribute("errorMsg", "Invalid action.");
//                    resp.sendRedirect("AdminOrders");
//                    return;
//            }
//
//            if (success) {
//                session.setAttribute("successMsg", "Order updated successfully!");
//            } else {
//                session.setAttribute("errorMsg", "Failed to update order.");
//            }
//
//        } catch (NumberFormatException e) {
//            session.setAttribute("errorMsg", "Invalid order ID.");
//        }
//
//        resp.sendRedirect("AdminOrders");
//    }
//}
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

@WebServlet("/AdminOrders")
public class AdminOrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String filter = req.getParameter("filter");
        List<Order> orders;

        if (filter != null && !"all".equals(filter) && !filter.isEmpty()) {
            orders = orderDAO.getAllOrders();
            orders.removeIf(o -> !o.getOrderStatus().equals(filter));
        } else {
            orders = orderDAO.getAllOrders();
        }
        
        // Get order status counts
        int pending = 0, confirmed = 0, preparing = 0, ready = 0, delivered = 0, cancelled = 0;
        List<Order> allOrders = orderDAO.getAllOrders();
        for (Order order : allOrders) {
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
        req.setAttribute("filter", filter != null ? filter : "all");
        req.setAttribute("pendingCount", pending);
        req.setAttribute("confirmedCount", confirmed);
        req.setAttribute("preparingCount", preparing);
        req.setAttribute("readyCount", ready);
        req.setAttribute("deliveredCount", delivered);
        req.setAttribute("cancelledCount", cancelled);
        
        req.getRequestDispatcher("admin-orders.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String action = req.getParameter("action");
        String orderIdStr = req.getParameter("orderId");

        if (orderIdStr == null || orderIdStr.isEmpty() || action == null) {
            resp.sendRedirect("AdminOrders");
            return;
        }

        try {
            Integer orderId = Integer.parseInt(orderIdStr);
            boolean success = false;

            switch (action) {
                case "confirm":
                    success = orderDAO.updateOrderStatus(orderId, "confirmed");
                    break;
                case "preparing":
                    success = orderDAO.updateOrderStatus(orderId, "preparing");
                    break;
                case "ready":
                    success = orderDAO.updateOrderStatus(orderId, "ready");
                    break;
                case "deliver":
                    success = orderDAO.updateOrderStatus(orderId, "delivered");
                    break;
                case "cancel":
                    success = orderDAO.updateOrderStatus(orderId, "cancelled");
                    break;
                case "payment":
                    success = orderDAO.updatePaymentStatus(orderId, "completed");
                    break;
                default:
                    session.setAttribute("errorMsg", "Invalid action.");
                    resp.sendRedirect("AdminOrders");
                    return;
            }

            if (success) {
                session.setAttribute("successMsg", "Order updated successfully!");
            } else {
                session.setAttribute("errorMsg", "Failed to update order.");
            }

        } catch (NumberFormatException e) {
            session.setAttribute("errorMsg", "Invalid order ID.");
        }

        resp.sendRedirect("AdminOrders");
    }
}