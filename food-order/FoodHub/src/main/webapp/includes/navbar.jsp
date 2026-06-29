<%-- includes/navbar.jsp - PREMIUM NAVBAR --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.foodhub.dao.CartDAO, com.foodhub.dao.CartDAOImpl" %>

<%
    String loggedInUser = (String) session.getAttribute("userName");
    String userRole = (String) session.getAttribute("role");
    Integer userId = (Integer) session.getAttribute("userId");
    boolean isLoggedIn = (loggedInUser != null);
    boolean isAdmin = "admin".equals(userRole);
    
    // Get cart count
    Integer cartCount = 0;
    if (isLoggedIn && !isAdmin) {
        try {
            CartDAO cartDAO = new CartDAOImpl();
            cartCount = cartDAO.getCartCount(userId);
            if (cartCount == null) cartCount = 0;
        } catch (Exception e) {
            cartCount = 0;
        }
    }
    
    // Determine active page
    String currentPage = request.getRequestURI();
    String activeClass = "nav-link";
    String activeClassHome = activeClass;
    String activeClassRestaurants = activeClass;
    String activeClassCart = activeClass;
    String activeClassOrders = activeClass;
    String activeClassAdmin = activeClass;
    
    if (currentPage.contains("index.jsp") || currentPage.endsWith("/FoodHub/") || currentPage.endsWith("/")) {
        activeClassHome = activeClass + " active";
    } else if (currentPage.contains("Restaurants") || currentPage.contains("Menu")) {
        activeClassRestaurants = activeClass + " active";
    } else if (currentPage.contains("Cart")) {
        activeClassCart = activeClass + " active";
    } else if (currentPage.contains("MyOrders") || currentPage.contains("OrderConfirmation")) {
        activeClassOrders = activeClass + " active";
    } else if (currentPage.contains("Admin")) {
        activeClassAdmin = activeClass + " active";
    }
%>

<nav class="navbar navbar-expand-lg navbar-premium sticky-top">
    <div class="container">
        <!-- Brand -->
        <a class="navbar-brand" href="index.jsp">
            <span class="brand-icon"><i class="fas fa-utensils"></i></span>
            FoodHub
        </a>
        
        <!-- Toggler -->
        <button class="navbar-toggler border-0" type="button" data-bs-toggle="collapse" 
                data-bs-target="#navbarNav" aria-controls="navbarNav" 
                aria-expanded="false" aria-label="Toggle navigation">
            <span class="navbar-toggler-icon"></span>
        </button>
        
        <!-- Navbar Links -->
        <div class="collapse navbar-collapse" id="navbarNav">
            <ul class="navbar-nav mx-auto">
                <li class="nav-item">
                    <a class="<%= activeClassHome %>" href="index.jsp">
                        <i class="fas fa-home me-1"></i> Home
                    </a>
                </li>
                
                <% if (isLoggedIn && !isAdmin) { %>
                <li class="nav-item">
                    <a class="<%= activeClassRestaurants %>" href="Restaurants">
                        <i class="fas fa-utensils me-1"></i> Restaurants
                    </a>
                </li>
                <li class="nav-item">
                    <a class="<%= activeClassOrders %>" href="MyOrders">
                        <i class="fas fa-shopping-bag me-1"></i> My Orders
                    </a>
                </li>
                <li class="nav-item">
                    <a class="<%= activeClassCart %>" href="Cart">
                        <i class="fas fa-shopping-cart me-1"></i> Cart
                        <% if (cartCount > 0) { %>
                        <span class="cart-badge"><%= cartCount %></span>
                        <% } %>
                    </a>
                </li>
                <% } %>
                
                <% if (isAdmin) { %>
                <li class="nav-item">
                    <a class="<%= activeClassAdmin %>" href="AdminDashboard">
                        <i class="fas fa-shield-alt me-1"></i> Dashboard
                    </a>
                </li>
                <li class="nav-item">
                    <a class="<%= activeClassAdmin %>" href="AdminRestaurants">
                        <i class="fas fa-store me-1"></i> Restaurants
                    </a>
                </li>
                <li class="nav-item">
                    <a class="<%= activeClassAdmin %>" href="AdminOrders">
                        <i class="fas fa-shopping-bag me-1"></i> Orders
                    </a>
                </li>
                <% } %>
            </ul>
            
            <!-- Right Side - User Info / Login -->
            <ul class="navbar-nav">
                <% if (isLoggedIn) { %>
                <li class="nav-item d-flex align-items-center me-2">
                    <span class="user-badge">
                        <span class="avatar-sm">
                            <%= loggedInUser.substring(0, 1).toUpperCase() %>
                        </span>
                        <span style="font-weight: 500; font-size: 0.85rem;"><%= loggedInUser %></span>
                        <% if (isAdmin) { %>
                        <span class="badge bg-danger" style="font-size: 0.6rem; padding: 2px 8px; border-radius: var(--radius-xl);">ADMIN</span>
                        <% } %>
                    </span>
                </li>
                <li class="nav-item">
                    <a class="btn btn-nav-logout" href="Logout">
                        <i class="fas fa-sign-out-alt me-1"></i> Logout
                    </a>
                </li>
                <% } else { %>
                <li class="nav-item me-2">
                    <a class="nav-link" href="login.jsp" style="font-weight: 500;">
                        <i class="fas fa-sign-in-alt me-1"></i> Sign In
                    </a>
                </li>
                <li class="nav-item">
                    <a class="btn btn-nav-primary" href="register.jsp">
                        <i class="fas fa-user-plus me-1"></i> Get Started
                    </a>
                </li>
                <% } %>
            </ul>
        </div>
    </div>
</nav>

<style>
    /* Additional navbar styles */
    .user-badge {
        display: inline-flex;
        align-items: center;
        gap: 8px;
        padding: 4px 14px 4px 4px;
        background: var(--pearl);
        border-radius: var(--radius-xl);
        font-weight: 500;
        font-size: 0.85rem;
    }
    
    .avatar-sm {
        width: 32px;
        height: 32px;
        border-radius: var(--radius-full);
        background: var(--primary-gradient);
        display: flex;
        align-items: center;
        justify-content: center;
        color: var(--white);
        font-size: 0.8rem;
        font-weight: 700;
    }
    
    .btn-nav-primary {
        background: var(--primary-gradient) !important;
        color: var(--white) !important;
        border: none;
        border-radius: var(--radius-xl) !important;
        padding: 8px 24px !important;
        font-weight: 600 !important;
        font-size: 0.9rem;
        box-shadow: 0 4px 15px rgba(183, 110, 121, 0.3);
        transition: all 0.3s ease !important;
    }
    
    .btn-nav-primary:hover {
        transform: translateY(-2px);
        box-shadow: 0 6px 25px rgba(183, 110, 121, 0.4);
        color: var(--white) !important;
    }
    
    .btn-nav-logout {
        background: transparent !important;
        color: var(--danger) !important;
        border: 2px solid var(--danger) !important;
        border-radius: var(--radius-xl) !important;
        padding: 6px 20px !important;
        font-weight: 600 !important;
        font-size: 0.85rem;
        transition: all 0.3s ease !important;
    }
    
    .btn-nav-logout:hover {
        background: var(--danger) !important;
        color: var(--white) !important;
        transform: translateY(-2px);
    }
    
    .navbar-premium .nav-link {
        font-weight: 500;
        font-size: 0.9rem;
        color: var(--dark-gray);
        padding: 8px 16px !important;
        border-radius: var(--radius-xl);
        transition: all 0.3s ease;
    }
    
    .navbar-premium .nav-link:hover {
        color: var(--primary);
        background: rgba(183, 110, 121, 0.08);
    }
    
    .navbar-premium .nav-link.active {
        color: var(--primary);
        font-weight: 600;
        background: rgba(183, 110, 121, 0.1);
    }
</style>