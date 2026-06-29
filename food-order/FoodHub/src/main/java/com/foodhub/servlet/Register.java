package com.foodhub.servlet;

import java.io.IOException;

import com.foodhub.dao.UserDAO;
import com.foodhub.dao.UserDAOImpl;
import com.foodhub.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Register")
public class Register extends HttpServlet {

    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullName = req.getParameter("fullName");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String password = req.getParameter("password");
        String confirmPassword = req.getParameter("confirmPassword");

        if (fullName == null || email == null || password == null) {
            req.setAttribute("errorMsg", "All fields are required");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        if (!password.equals(confirmPassword)) {
            req.setAttribute("errorMsg", "Passwords do not match");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        if (userDAO.emailExists(email)) {
            req.setAttribute("errorMsg", "Email already registered");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
            return;
        }

        User user = new User(fullName, email, phone, password);
        boolean success = userDAO.saveUser(user);

        if (success) {
            resp.sendRedirect("login.jsp?registered=true");
        } else {
            req.setAttribute("errorMsg", "Registration failed. Please try again.");
            req.getRequestDispatcher("register.jsp").forward(req, resp);
        }
    }
}