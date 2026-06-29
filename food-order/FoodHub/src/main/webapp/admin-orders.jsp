<%-- admin-orders.jsp - Admin Order Management --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.Order" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    if (!"admin".equals(role)) { response.sendRedirect("dashboard.jsp"); return; }
    List<Order> orders = (List<Order>) request.getAttribute("orders");
    String filter = (String) request.getAttribute("filter");
    if (filter == null) filter = "all";
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <div class="row align-items-center">
                <div class="col">
                    <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                        Admin
                    </span>
                    <h2>Manage Orders</h2>
                    <p>Track and update order statuses</p>
                </div>
                <div class="col-auto">
                    <a href="AdminDashboard" class="btn btn-premium" 
                       style="background: rgba(255,255,255,0.15); color: white; border: 1px solid rgba(255,255,255,0.3);">
                        <i class="fas fa-arrow-left me-1"></i> Back
                    </a>
                </div>
            </div>
        </div>
    </div>
    
    <div class="container">
        <!-- Status Filters -->
        <div class="d-flex gap-2 flex-wrap mb-4">
            <a href="AdminOrders?filter=all" class="btn btn-premium <%= "all".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                All (<%= request.getAttribute("allCount") != null ? request.getAttribute("allCount") : "0" %>)
            </a>
            <a href="AdminOrders?filter=pending" class="btn btn-premium <%= "pending".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                Pending <span class="badge bg-warning"><%= request.getAttribute("pendingCount") != null ? request.getAttribute("pendingCount") : "0" %></span>
            </a>
            <a href="AdminOrders?filter=confirmed" class="btn btn-premium <%= "confirmed".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                Confirmed <span class="badge bg-info"><%= request.getAttribute("confirmedCount") != null ? request.getAttribute("confirmedCount") : "0" %></span>
            </a>
            <a href="AdminOrders?filter=preparing" class="btn btn-premium <%= "preparing".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                Preparing <span class="badge bg-primary"><%= request.getAttribute("preparingCount") != null ? request.getAttribute("preparingCount") : "0" %></span>
            </a>
            <a href="AdminOrders?filter=ready" class="btn btn-premium <%= "ready".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                Ready <span class="badge bg-success"><%= request.getAttribute("readyCount") != null ? request.getAttribute("readyCount") : "0" %></span>
            </a>
            <a href="AdminOrders?filter=delivered" class="btn btn-premium <%= "delivered".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                Delivered <span class="badge bg-success"><%= request.getAttribute("deliveredCount") != null ? request.getAttribute("deliveredCount") : "0" %></span>
            </a>
            <a href="AdminOrders?filter=cancelled" class="btn btn-premium <%= "cancelled".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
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
                            <th>Customer</th>
                            <th>Restaurant</th>
                            <th>Total</th>
                            <th>Status</th>
                            <th>Payment</th>
                            <th>Actions</th>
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
                            <td style="font-family: monospace;"><strong>#<%= order.getOrderNumber() %></strong></td>
                            <td>User #<%= order.getUserId() %></td>
                            <td><%= order.getRestaurantName() %></td>
                            <td style="font-weight: 600;">₹<%= String.format("%.0f", order.getGrandTotal()) %></td>
                            <td>
                                <span class="badge-premium badge-<%= statusClass %>">
                                    <%= statusIcon %> <%= order.getOrderStatus() %>
                                </span>
                            </td>
                            <td>
                                <span class="badge-premium badge-<%= "completed".equals(order.getPaymentStatus()) ? "confirmed" : "pending" %>">
                                    <%= order.getPaymentStatus() %>
                                </span>
                            </td>
                            <td>
                                <form action="AdminOrders" method="post" style="display: inline;">
                                    <input type="hidden" name="orderId" value="<%= order.getOrderId() %>">
                                    
                                    <div class="d-flex gap-1 flex-wrap">
                                        <!-- Status Update Buttons -->
                                        <% if ("pending".equals(order.getOrderStatus())) { %>
                                        <button type="submit" name="action" value="confirm" 
                                                class="btn btn-premium btn-premium-success" 
                                                style="padding: 3px 8px; font-size: 0.7rem;"
                                                title="Confirm Order">
                                            <i class="fas fa-check"></i>
                                        </button>
                                        <% } %>
                                        
                                        <% if ("confirmed".equals(order.getOrderStatus())) { %>
                                        <button type="submit" name="action" value="preparing" 
                                                class="btn btn-premium" 
                                                style="padding: 3px 8px; font-size: 0.7rem; background: var(--warning); color: white;"
                                                title="Start Preparing">
                                            <i class="fas fa-utensils"></i>
                                        </button>
                                        <% } %>
                                        
                                        <% if ("preparing".equals(order.getOrderStatus())) { %>
                                        <button type="submit" name="action" value="ready" 
                                                class="btn btn-premium" 
                                                style="padding: 3px 8px; font-size: 0.7rem; background: var(--info); color: white;"
                                                title="Mark as Ready">
                                            <i class="fas fa-check-circle"></i>
                                        </button>
                                        <% } %>
                                        
                                        <% if ("ready".equals(order.getOrderStatus())) { %>
                                        <button type="submit" name="action" value="deliver" 
                                                class="btn btn-premium" 
                                                style="padding: 3px 8px; font-size: 0.7rem; background: var(--success); color: white;"
                                                title="Mark as Delivered">
                                            <i class="fas fa-truck"></i>
                                        </button>
                                        <% } %>
                                        
                                        <!-- Cancel Button -->
                                        <% if (!"delivered".equals(order.getOrderStatus()) && !"cancelled".equals(order.getOrderStatus())) { %>
                                        <button type="submit" name="action" value="cancel" 
                                                class="btn btn-premium btn-premium-danger" 
                                                style="padding: 3px 8px; font-size: 0.7rem;"
                                                onclick="return confirm('Cancel this order?')"
                                                title="Cancel Order">
                                            <i class="fas fa-times"></i>
                                        </button>
                                        <% } %>
                                        
                                        <!-- Payment Button -->
                                        <% if ("pending".equals(order.getPaymentStatus())) { %>
                                        <button type="submit" name="action" value="payment" 
                                                class="btn btn-premium" 
                                                style="padding: 3px 8px; font-size: 0.7rem; background: var(--gold); color: white;"
                                                title="Mark Payment Completed">
                                            <i class="fas fa-credit-card"></i>
                                        </button>
                                        <% } %>
                                        
                                        <!-- View Details -->
                                        <a href="OrderConfirmation?orderId=<%= order.getOrderId() %>" 
                                           class="btn btn-premium btn-premium-primary" 
                                           style="padding: 3px 8px; font-size: 0.7rem;"
                                           title="View Details">
                                            <i class="fas fa-eye"></i>
                                        </a>
                                    </div>
                                </form>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="7" class="text-center" style="padding: 40px; color: var(--medium-gray);">
                                <i class="fas fa-shopping-bag fa-2x" style="display: block; margin-bottom: 10px;"></i>
                                No orders found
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