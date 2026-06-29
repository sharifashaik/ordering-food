package com.foodhub.servlet;

import java.io.IOException;
import java.util.List;

import com.foodhub.dao.CartDAO;
import com.foodhub.dao.CartDAOImpl;
import com.foodhub.dao.RestaurantDAO;
import com.foodhub.dao.RestaurantDAOImpl;
import com.foodhub.model.CartItem;
import com.foodhub.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Checkout")
public class CheckoutServlet extends HttpServlet {

    private CartDAO cartDAO = new CartDAOImpl();
    private RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId");
        List<CartItem> cartItems = cartDAO.getCartByUserId(userId);

        if (cartItems.isEmpty()) {
            req.setAttribute("errorMsg", "Your cart is empty!");
            req.getRequestDispatcher("cart.jsp").forward(req, resp);
            return;
        }

        // Check if all items are from the same restaurant
        Integer restaurantId = cartItems.get(0).getRestaurantId();
        boolean sameRestaurant = true;
        for (CartItem item : cartItems) {
            if (!item.getRestaurantId().equals(restaurantId)) {
                sameRestaurant = false;
                break;
            }
        }

        if (!sameRestaurant) {
            req.setAttribute("errorMsg", "Please add items from only one restaurant at a time.");
            req.getRequestDispatcher("cart.jsp").forward(req, resp);
            return;
        }

        Restaurant restaurant = restaurantDAO.getRestaurantById(restaurantId);

        // Calculate totals
        Double subtotal = 0.0;
        for (CartItem item : cartItems) {
            subtotal += item.getPrice() * item.getQuantity();
        }
        Double tax = subtotal * 0.05;
        Double deliveryFee = 40.0;
        Double grandTotal = subtotal + tax + deliveryFee;

        req.setAttribute("cartItems", cartItems);
        req.setAttribute("restaurant", restaurant);
        req.setAttribute("subtotal", subtotal);
        req.setAttribute("tax", tax);
        req.setAttribute("deliveryFee", deliveryFee);
        req.setAttribute("grandTotal", grandTotal);

        req.getRequestDispatcher("checkout.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Forward to OrderServlet for processing
        req.getRequestDispatcher("OrderServlet?action=placeOrder").forward(req, resp);
    }
}