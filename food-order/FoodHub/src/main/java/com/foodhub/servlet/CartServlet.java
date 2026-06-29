package com.foodhub.servlet;

import java.io.IOException;
import java.util.List;

import com.foodhub.dao.CartDAO;
import com.foodhub.dao.CartDAOImpl;
import com.foodhub.model.CartItem;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/Cart")
public class CartServlet extends HttpServlet {

    private CartDAO cartDAO = new CartDAOImpl();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            resp.sendRedirect("login.jsp");
            return;
        }

        Integer userId = (Integer) session.getAttribute("userId");
        List<CartItem> cartItems = cartDAO.getCartByUserId(userId);
        Double total = cartDAO.getCartTotal(userId);
        Integer count = cartDAO.getCartCount(userId);

        req.setAttribute("cartItems", cartItems);
        req.setAttribute("total", total);
        req.setAttribute("count", count);
        req.getRequestDispatcher("cart.jsp").forward(req, resp);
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

        if ("add".equals(action)) {
            Integer menuItemId = Integer.parseInt(req.getParameter("menuItemId"));
            Integer quantity = Integer.parseInt(req.getParameter("quantity"));
            cartDAO.addToCart(userId, menuItemId, quantity);
            resp.sendRedirect("Cart");
        } else if ("update".equals(action)) {
            Integer cartId = Integer.parseInt(req.getParameter("cartId"));
            Integer quantity = Integer.parseInt(req.getParameter("quantity"));
            if (quantity <= 0) {
                cartDAO.removeFromCart(cartId);
            } else {
                cartDAO.updateCartQuantity(cartId, quantity);
            }
            resp.sendRedirect("Cart");
        } else if ("remove".equals(action)) {
            Integer cartId = Integer.parseInt(req.getParameter("cartId"));
            cartDAO.removeFromCart(cartId);
            resp.sendRedirect("Cart");
        } else if ("clear".equals(action)) {
            cartDAO.clearCart(userId);
            resp.sendRedirect("Cart");
        } else {
            resp.sendRedirect("Cart");
        }
    }
}