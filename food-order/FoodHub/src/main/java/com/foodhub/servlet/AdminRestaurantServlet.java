package com.foodhub.servlet;

import java.io.IOException;
import java.util.List;

import com.foodhub.dao.RestaurantDAO;
import com.foodhub.dao.RestaurantDAOImpl;
import com.foodhub.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminRestaurants")
public class AdminRestaurantServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String filter = req.getParameter("filter");
        List<Restaurant> restaurants;

        if ("pending".equals(filter)) {
            restaurants = restaurantDAO.getPendingRestaurants();
        } else if ("approved".equals(filter)) {
            restaurants = restaurantDAO.getApprovedRestaurants();
        } else {
            restaurants = restaurantDAO.getAllRestaurants();
        }

        req.setAttribute("restaurants", restaurants);
        req.setAttribute("filter", filter != null ? filter : "all");
        req.getRequestDispatcher("admin-restaurants.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || !"admin".equals(session.getAttribute("role"))) {
            resp.sendRedirect("login.jsp");
            return;
        }

        String action = req.getParameter("action");
        String restaurantIdStr = req.getParameter("restaurantId");

        if (restaurantIdStr == null || restaurantIdStr.isEmpty()) {
            resp.sendRedirect("AdminRestaurants");
            return;
        }

        try {
            Integer restaurantId = Integer.parseInt(restaurantIdStr);
            boolean success = false;

            if ("approve".equals(action)) {
                success = restaurantDAO.approveRestaurant(restaurantId);
                if (success) {
                    session.setAttribute("successMsg", "Restaurant approved successfully!");
                }
            } else if ("delete".equals(action)) {
                success = restaurantDAO.deleteRestaurant(restaurantId);
                if (success) {
                    session.setAttribute("successMsg", "Restaurant deleted successfully!");
                }
            } else if ("toggleActive".equals(action)) {
                Restaurant restaurant = restaurantDAO.getRestaurantById(restaurantId);
                if (restaurant != null) {
                    restaurant.setIsActive(!restaurant.getIsActive());
                    success = restaurantDAO.updateRestaurant(restaurant);
                    if (success) {
                        session.setAttribute("successMsg", "Restaurant status updated!");
                    }
                }
            }

            if (!success) {
                session.setAttribute("errorMsg", "Operation failed. Please try again.");
            }

        } catch (NumberFormatException e) {
            session.setAttribute("errorMsg", "Invalid restaurant ID.");
        }

        resp.sendRedirect("AdminRestaurants");
    }
}