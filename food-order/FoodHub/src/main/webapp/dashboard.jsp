<%-- dashboard.jsp - USER DASHBOARD --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.foodhub.model.User" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    if ("admin".equals(role)) { response.sendRedirect("AdminDashboard"); return; }
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <!-- Welcome Banner -->
    <div class="container" style="padding-top: 30px;">
        <div class="welcome-premium">
            <div class="row align-items-center">
                <div class="col-md-8" style="position: relative; z-index: 1;">
                    <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                        Good to see you
                    </span>
                    <h2 style="font-family: var(--font-heading); margin-top: 5px;">
                        Welcome, <%= session.getAttribute("userName") %> 🍔
                    </h2>
                    <p style="opacity: 0.7; margin-bottom: 20px;">
                        Your food ordering dashboard. Order your favorite meals instantly.
                    </p>
                    <div class="d-flex gap-3 flex-wrap">
                        <a href="Restaurants" class="btn btn-premium btn-premium-primary">
                            <i class="fas fa-utensils"></i> Order Food
                        </a>
                        <a href="MyOrders" class="btn btn-premium" 
                           style="background: rgba(255,255,255,0.15); color: white; border: 1px solid rgba(255,255,255,0.3);">
                            <i class="fas fa-list"></i> My Orders
                        </a>
                    </div>
                </div>
                <div class="col-md-4 text-end d-none d-md-block" style="position: relative; z-index: 1;">
                    <img src="https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?w=300&q=80" 
                         alt="Food" 
                         style="width: 200px; height: 200px; object-fit: cover; border-radius: var(--radius-lg); 
                                border: 3px solid rgba(255,255,255,0.2); box-shadow: var(--shadow-lg);">
                </div>
            </div>
        </div>
    </div>
    
    <!-- Stats Cards -->
    <div class="container" style="margin-top: 30px;">
        <div class="row g-4">
            <div class="col-lg-4 col-md-6">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg rose">
                        <i class="fas fa-shopping-bag"></i>
                    </div>
                    <div class="stat-number">
                        <%= request.getAttribute("totalOrders") != null ? request.getAttribute("totalOrders") : "0" %>
                    </div>
                    <div class="stat-label">Total Orders</div>
                    <div style="margin-top: 15px; padding-top: 15px; border-top: 1px solid var(--pearl);">
                        <a href="MyOrders" style="color: var(--primary); font-size: 0.85rem; 
                                                         text-decoration: none; font-weight: 600;">
                            View All <i class="fas fa-arrow-right ms-1"></i>
                        </a>
                    </div>
                </div>
            </div>
            <div class="col-lg-4 col-md-6">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg green">
                        <i class="fas fa-spinner"></i>
                    </div>
                    <div class="stat-number">
                        <%= request.getAttribute("activeOrders") != null ? request.getAttribute("activeOrders") : "0" %>
                    </div>
                    <div class="stat-label">Active Orders</div>
                    <div style="margin-top: 15px; padding-top: 15px; border-top: 1px solid var(--pearl);">
                        <span style="color: var(--success); font-size: 0.85rem; font-weight: 500;">
                            <i class="fas fa-clock me-1"></i> In Progress
                        </span>
                    </div>
                </div>
            </div>
            <div class="col-lg-4 col-md-12">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg gold">
                        <i class="fas fa-rupee-sign"></i>
                    </div>
                    <div class="stat-number">
                        ₹<%= request.getAttribute("totalSpent") != null ? request.getAttribute("totalSpent") : "0" %>
                    </div>
                    <div class="stat-label">Total Spent</div>
                    <div style="margin-top: 15px; padding-top: 15px; border-top: 1px solid var(--pearl);">
                        <span style="color: var(--gold); font-size: 0.85rem; font-weight: 500;">
                            <i class="fas fa-credit-card me-1"></i> Secure Payments
                        </span>
                    </div>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Quick Actions -->
    <div class="container" style="margin-top: 40px;">
        <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal); margin-bottom: 25px;">
            <i class="fas fa-bolt me-2" style="color: var(--gold);"></i>Quick Actions
        </h4>
        <div class="row g-4">
            <div class="col-lg-4 col-md-6">
                <a href="Restaurants" style="text-decoration: none;">
                    <div class="feature-card" style="cursor: pointer;">
                        <div class="feature-icon-wrapper">
                            <i class="fas fa-utensils"></i>
                        </div>
                        <h5 class="feature-title">Browse Restaurants</h5>
                        <p class="feature-text">Find restaurants near you</p>
                    </div>
                </a>
            </div>
            <div class="col-lg-4 col-md-6">
                <a href="MyOrders" style="text-decoration: none;">
                    <div class="feature-card" style="cursor: pointer;">
                        <div class="feature-icon-wrapper">
                            <i class="fas fa-list"></i>
                        </div>
                        <h5 class="feature-title">My Orders</h5>
                        <p class="feature-text">Track your order history</p>
                    </div>
                </a>
            </div>
            <div class="col-lg-4 col-md-6">
                <a href="Cart" style="text-decoration: none;">
                    <div class="feature-card" style="cursor: pointer;">
                        <div class="feature-icon-wrapper">
                            <i class="fas fa-shopping-cart"></i>
                        </div>
                        <h5 class="feature-title">Cart</h5>
                        <p class="feature-text">View your current cart</p>
                    </div>
                </a>
            </div>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>