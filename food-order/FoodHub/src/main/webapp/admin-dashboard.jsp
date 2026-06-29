<%-- admin-dashboard.jsp - ADMIN DASHBOARD --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.Order" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    if (!"admin".equals(role)) { response.sendRedirect("dashboard.jsp"); return; }
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                Admin Panel
            </span>
            <h2>Dashboard</h2>
            <p>Manage your food delivery platform</p>
        </div>
    </div>
    
    <div class="container">
        <!-- Stats -->
        <div class="row g-4">
            <div class="col-lg-3 col-md-6">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg rose">
                        <i class="fas fa-users"></i>
                    </div>
                    <div class="stat-number"><%= request.getAttribute("totalUsers") != null ? request.getAttribute("totalUsers") : "0" %></div>
                    <div class="stat-label">Total Users</div>
                </div>
            </div>
            <div class="col-lg-3 col-md-6">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg green">
                        <i class="fas fa-store"></i>
                    </div>
                    <div class="stat-number"><%= request.getAttribute("totalRestaurants") != null ? request.getAttribute("totalRestaurants") : "0" %></div>
                    <div class="stat-label">Total Restaurants</div>
                    <div style="font-size: 0.75rem; color: var(--warning);">
                        <i class="fas fa-clock me-1"></i> 
                        <%= request.getAttribute("pendingRestaurants") != null ? request.getAttribute("pendingRestaurants") : "0" %> pending
                    </div>
                </div>
            </div>
            <div class="col-lg-3 col-md-6">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg gold">
                        <i class="fas fa-shopping-bag"></i>
                    </div>
                    <div class="stat-number"><%= request.getAttribute("totalOrders") != null ? request.getAttribute("totalOrders") : "0" %></div>
                    <div class="stat-label">Total Orders</div>
                    <div style="font-size: 0.75rem; color: var(--warning);">
                        <i class="fas fa-clock me-1"></i> 
                        <%= request.getAttribute("pendingOrders") != null ? request.getAttribute("pendingOrders") : "0" %> pending
                    </div>
                </div>
            </div>
            <div class="col-lg-3 col-md-6">
                <div class="stat-card-premium">
                    <div class="stat-icon-bg blue">
                        <i class="fas fa-rupee-sign"></i>
                    </div>
                    <div class="stat-number">₹<%= request.getAttribute("totalRevenue") != null ? request.getAttribute("totalRevenue") : "0" %></div>
                    <div class="stat-label">Total Revenue</div>
                </div>
            </div>
        </div>
        
        <!-- Quick Actions -->
        <div class="row g-4 mt-3">
            <div class="col-md-4">
                <div class="feature-card" style="text-align: center;">
                    <div class="feature-icon-wrapper" style="background: rgba(183,110,121,0.1);">
                        <i class="fas fa-store" style="color: var(--primary);"></i>
                    </div>
                    <h5 class="feature-title">Manage Restaurants</h5>
                    <p class="feature-text">Approve or manage restaurants</p>
                    <a href="AdminRestaurants" class="btn btn-premium btn-premium-primary">
                        <i class="fas fa-arrow-right me-1"></i> Go
                    </a>
                </div>
            </div>
            <div class="col-md-4">
                <div class="feature-card" style="text-align: center;">
                    <div class="feature-icon-wrapper" style="background: rgba(91,140,90,0.1);">
                        <i class="fas fa-shopping-bag" style="color: var(--success);"></i>
                    </div>
                    <h5 class="feature-title">Manage Orders</h5>
                    <p class="feature-text">View and update order status</p>
                    <a href="AdminOrders" class="btn btn-premium btn-premium-success">
                        <i class="fas fa-arrow-right me-1"></i> Go
                    </a>
                </div>
            </div>
            <div class="col-md-4">
                <div class="feature-card" style="text-align: center;">
                    <div class="feature-icon-wrapper" style="background: rgba(201,169,110,0.1);">
                        <i class="fas fa-users" style="color: var(--gold);"></i>
                    </div>
                    <h5 class="feature-title">User Management</h5>
                    <p class="feature-text">View all registered users</p>
                    <a href="#" class="btn btn-premium btn-premium-gold">
                        <i class="fas fa-arrow-right me-1"></i> Go
                    </a>
                </div>
            </div>
        </div>
        
        <!-- Recent Orders -->
        <div style="margin-top: 40px;">
            <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal); margin-bottom: 20px;">
                <i class="fas fa-history me-2" style="color: var(--gold);"></i>Recent Orders
            </h4>
            <div class="table-premium-wrapper">
                <div class="table-responsive">
                    <table class="table table-premium">
                        <thead>
                            <tr>
                                <th>Order #</th>
                                <th>Customer</th>
                                <th>Restaurant</th>
                                <th>Total</th>
                                <th>Status</th>
                            </tr>
                        </thead>
                        <tbody>
                            <%
                                List<Order> recentOrders = (List<Order>) request.getAttribute("recentOrders");
                                if (recentOrders != null && !recentOrders.isEmpty()) {
                                    for (Order order : recentOrders) {
                                        String statusClass = "pending";
                                        if ("delivered".equals(order.getOrderStatus())) statusClass = "completed";
                                        else if ("cancelled".equals(order.getOrderStatus())) statusClass = "cancelled";
                            %>
                            <tr>
                                <td style="font-family: monospace;">#<%= order.getOrderNumber() %></td>
                                <td>User #<%= order.getUserId() %></td>
                                <td><%= order.getRestaurantName() %></td>
                                <td>₹<%= String.format("%.0f", order.getGrandTotal()) %></td>
                                <td>
                                    <span class="badge-premium badge-<%= statusClass %>">
                                        <%= order.getOrderStatus() %>
                                    </span>
                                </td>
                            </tr>
                            <%
                                    }
                                } else {
                            %>
                            <tr>
                                <td colspan="5" class="text-center" style="padding: 30px; color: var(--medium-gray);">
                                    No recent orders
                                </td>
                            </tr>
                            <% } %>
                        </tbody>
                    </table>
                </div>
            </div>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>