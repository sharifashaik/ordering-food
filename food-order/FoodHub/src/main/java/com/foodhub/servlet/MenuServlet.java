package com.foodhub.servlet;

import java.io.IOException;
import java.util.List;

import com.foodhub.dao.MenuDAO;
import com.foodhub.dao.MenuDAOImpl;
import com.foodhub.dao.RestaurantDAO;
import com.foodhub.dao.RestaurantDAOImpl;
import com.foodhub.model.MenuItem;
import com.foodhub.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Menu")
public class MenuServlet extends HttpServlet {

    private MenuDAO menuDAO = new MenuDAOImpl();
    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String restaurantIdStr = req.getParameter("restaurantId");

        if (restaurantIdStr == null || restaurantIdStr.isEmpty()) {
            resp.sendRedirect("Restaurants");
            return;
        }

        try {
            Integer restaurantId = Integer.parseInt(restaurantIdStr);
            Restaurant restaurant = restaurantDAO.getRestaurantById(restaurantId);

            if (restaurant == null) {
                resp.sendRedirect("Restaurants");
                return;
            }

            List<MenuItem> menuItems = menuDAO.getMenuByRestaurantId(restaurantId);

            req.setAttribute("restaurant", restaurant);
            req.setAttribute("menuItems", menuItems);
            req.getRequestDispatcher("menu.jsp").forward(req, resp);

        } catch (NumberFormatException e) {
            resp.sendRedirect("Restaurants");
        }
    }
}