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

@WebServlet("/Restaurants")
public class RestaurantListServlet extends HttpServlet {

    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String city = req.getParameter("city");
        String cuisine = req.getParameter("cuisine");

        List<Restaurant> restaurants;

        if (city != null && !city.isEmpty()) {
            restaurants = restaurantDAO.getRestaurantsByCity(city);
        } else if (cuisine != null && !cuisine.isEmpty()) {
            restaurants = restaurantDAO.getRestaurantsByCuisine(cuisine);
        } else {
            restaurants = restaurantDAO.getApprovedRestaurants();
        }

        req.setAttribute("restaurants", restaurants);
        req.getRequestDispatcher("restaurants.jsp").forward(req, resp);
    }
}