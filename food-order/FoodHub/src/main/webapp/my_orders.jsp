<%-- my-orders.jsp - Customer Order List --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.Order" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    List<Order> orders = (List<Order>) request.getAttribute("orders");
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                Your orders
            </span>
            <h2>My Orders</h2>
            <p>Track all your orders in one place</p>
        </div>
    </div>
    
    <div class="container">
        <!-- Status Filter -->
        <div class="d-flex gap-2 flex-wrap mb-4">
            <a href="MyOrders" class="btn btn-premium btn-premium-primary">All</a>
            <a href="MyOrders?status=pending" class="btn btn-premium btn-premium-outline">
                Pending <span class="badge bg-warning"><%= request.getAttribute("pendingCount") != null ? request.getAttribute("pendingCount") : "0" %></span>
            </a>
            <a href="MyOrders?status=confirmed" class="btn btn-premium btn-premium-outline">
                Confirmed <span class="badge bg-info"><%= request.getAttribute("confirmedCount") != null ? request.getAttribute("confirmedCount") : "0" %></span>
            </a>
            <a href="MyOrders?status=preparing" class="btn btn-premium btn-premium-outline">
                Preparing <span class="badge bg-primary"><%= request.getAttribute("preparingCount") != null ? request.getAttribute("preparingCount") : "0" %></span>
            </a>
            <a href="MyOrders?status=ready" class="btn btn-premium btn-premium-outline">
                Ready <span class="badge bg-success"><%= request.getAttribute("readyCount") != null ? request.getAttribute("readyCount") : "0" %></span>
            </a>
            <a href="MyOrders?status=delivered" class="btn btn-premium btn-premium-outline">
                Delivered <span class="badge bg-success"><%= request.getAttribute("deliveredCount") != null ? request.getAttribute("deliveredCount") : "0" %></span>
            </a>
            <a href="MyOrders?status=cancelled" class="btn btn-premium btn-premium-outline">
                Cancelled <span class="badge bg-danger"><%= request.getAttribute("cancelledCount") != null ? request.getAttribute("cancelledCount") : "0" %></span>
            </a>
        </div>
        
        <% if (session.getAttribute("successMsg") != null) { %>
        <div class="alert alert-premium alert-success alert-dismissible fade show">
            <i class="fas fa-check-circle me-2"></i>
            <%= session.getAttribute("successMsg") %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% session.removeAttribute("successMsg"); %>
        <% } %>
        
        <% if (session.getAttribute("errorMsg") != null) { %>
        <div class="alert alert-premium alert-danger alert-dismissible fade show">
            <i class="fas fa-exclamation-circle me-2"></i>
            <%= session.getAttribute("errorMsg") %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% session.removeAttribute("errorMsg"); %>
        <% } %>
        
        <!-- Orders Table -->
        <div class="table-premium-wrapper">
            <div class="table-responsive">
                <table class="table table-premium">
                    <thead>
                        <tr>
                            <th>Order #</th>
                            <th>Restaurant</th>
                            <th>Date</th>
                            <th>Items</th>
                            <th>Total</th>
                            <th>Status</th>
                            <th>Action</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            if (orders != null && !orders.isEmpty()) {
                                for (Order order : orders) {
                                    String statusClass = "pending";
                                    String statusIcon = "⏳";
                                    if ("delivered".equals(order.getOrderStatus())) {
                                        statusClass = "completed";
                                        statusIcon = "✅";
                                    } else if ("cancelled".equals(order.getOrderStatus())) {
                                        statusClass = "cancelled";
                                        statusIcon = "❌";
                                    } else if ("confirmed".equals(order.getOrderStatus())) {
                                        statusClass = "confirmed";
                                        statusIcon = "✓";
                                    } else if ("preparing".equals(order.getOrderStatus())) {
                                        statusClass = "preparing";
                                        statusIcon = "🍳";
                                    } else if ("ready".equals(order.getOrderStatus())) {
                                        statusClass = "ready";
                                        statusIcon = "🟢";
                                    }
                        %>
                        <tr>
                            <td>
                                <strong style="font-family: monospace;">#<%= order.getOrderNumber() %></strong>
                            </td>
                            <td><%= order.getRestaurantName() %></td>
                            <td><%= order.getOrderDate() %></td>
                            <td><%= order.getItemCount() %> items</td>
                            <td style="font-weight: 600;">₹<%= String.format("%.0f", order.getGrandTotal()) %></td>
                            <td>
                                <span class="badge-premium badge-<%= statusClass %>">
                                    <%= statusIcon %> <%= order.getOrderStatus() %>
                                </span>
                            </td>
                            <td>
                                <div class="d-flex gap-1 flex-wrap">
                                    <a href="OrderConfirmation?orderId=<%= order.getOrderId() %>" 
                                       class="btn btn-premium btn-premium-primary" 
                                       style="padding: 3px 10px; font-size: 0.75rem;">
                                        <i class="fas fa-eye"></i> View
                                    </a>
                                    
                                    <% if (!"delivered".equals(order.getOrderStatus()) && !"cancelled".equals(order.getOrderStatus())) { %>
                                    <a href="OrderServlet?action=cancel&orderId=<%= order.getOrderId() %>" 
                                       class="btn btn-premium btn-premium-danger" 
                                       style="padding: 3px 10px; font-size: 0.75rem;"
                                       onclick="return confirm('Cancel this order?')">
                                        <i class="fas fa-times"></i> Cancel
                                    </a>
                                    <% } %>
                                </div>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="7" class="text-center" style="padding: 60px 20px;">
                                <div style="width: 80px; height: 80px; border-radius: var(--radius-full); 
                                            background: var(--pearl); display: inline-flex; align-items: center; 
                                            justify-content: center; margin-bottom: 20px;">
                                    <i class="fas fa-shopping-bag fa-2x" style="color: var(--medium-gray);"></i>
                                </div>
                                <h5 style="color: var(--dark-gray); font-family: var(--font-heading);">No orders yet</h5>
                                <p style="color: var(--medium-gray); margin-bottom: 20px;">
                                    Start ordering from your favorite restaurants
                                </p>
                                <a href="Restaurants" class="btn btn-premium btn-premium-primary">
                                    <i class="fas fa-utensils me-1"></i> Order Now
                                </a>
                            </td>
                        </tr>
                        <% } %>
                    </tbody>
                </table>
            </div>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>