<%-- admin-restaurants.jsp - ADMIN RESTAURANT MANAGEMENT --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.Restaurant" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    if (!"admin".equals(role)) { response.sendRedirect("dashboard.jsp"); return; }
    List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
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
                    <h2>Manage Restaurants</h2>
                    <p>Approve, manage, and monitor restaurants</p>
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
        <!-- Filters -->
        <div class="d-flex gap-2 flex-wrap mb-4">
            <a href="AdminRestaurants?filter=all" class="btn btn-premium <%= "all".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                All
            </a>
            <a href="AdminRestaurants?filter=pending" class="btn btn-premium <%= "pending".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                <i class="fas fa-clock me-1"></i> Pending
            </a>
            <a href="AdminRestaurants?filter=approved" class="btn btn-premium <%= "approved".equals(filter) ? "btn-premium-primary" : "btn-premium-outline" %>">
                <i class="fas fa-check me-1"></i> Approved
            </a>
        </div>
        
        <div class="table-premium-wrapper">
            <div class="table-responsive">
                <table class="table table-premium">
                    <thead>
                        <tr>
                            <th>ID</th>
                            <th>Restaurant</th>
                            <th>Cuisine</th>
                            <th>City</th>
                            <th>Rating</th>
                            <th>Status</th>
                            <th>Actions</th>
                        </tr>
                    </thead>
                    <tbody>
                        <%
                            if (restaurants != null && !restaurants.isEmpty()) {
                                for (Restaurant r : restaurants) {
                        %>
                        <tr>
                            <td>#<%= r.getRestaurantId() %></td>
                            <td>
                                <strong><%= r.getRestaurantName() %></strong><br>
                                <small style="color: var(--medium-gray);"><%= r.getEmail() %></small>
                            </td>
                            <td><%= r.getCuisineType() %></td>
                            <td><%= r.getCity() %></td>
                            <td>
                                <i class="fas fa-star" style="color: var(--gold);"></i> 
                                <%= r.getRating() %>
                            </td>
                            <td>
                                <span class="badge-premium badge-<%= r.getIsApproved() ? "approved" : "pending" %>">
                                    <%= r.getIsApproved() ? "Approved" : "Pending" %>
                                </span>
                                <span class="badge-premium badge-<%= r.getIsActive() ? "confirmed" : "cancelled" %>" 
                                      style="font-size: 0.6rem;">
                                    <%= r.getIsActive() ? "Active" : "Inactive" %>
                                </span>
                            </td>
                            <td>
                                <form action="AdminRestaurants" method="post" style="display: inline;">
                                    <input type="hidden" name="restaurantId" value="<%= r.getRestaurantId() %>">
                                    
                                    <% if (!r.getIsApproved()) { %>
                                    <button type="submit" name="action" value="approve" 
                                            class="btn btn-premium btn-premium-success" 
                                            style="padding: 4px 10px; font-size: 0.75rem;">
                                        <i class="fas fa-check"></i>
                                    </button>
                                    <% } %>
                                    
                                    <button type="submit" name="action" value="toggleActive" 
                                            class="btn btn-premium <%= r.getIsActive() ? "btn-premium-warning" : "btn-premium-success" %>" 
                                            style="padding: 4px 10px; font-size: 0.75rem;">
                                        <i class="fas <%= r.getIsActive() ? "fa-pause" : "fa-play" %>"></i>
                                    </button>
                                    
                                    <button type="submit" name="action" value="delete" 
                                            class="btn btn-premium btn-premium-danger" 
                                            style="padding: 4px 10px; font-size: 0.75rem;"
                                            onclick="return confirm('Delete this restaurant permanently?')">
                                        <i class="fas fa-trash"></i>
                                    </button>
                                </form>
                            </td>
                        </tr>
                        <%
                                }
                            } else {
                        %>
                        <tr>
                            <td colspan="7" class="text-center" style="padding: 40px; color: var(--medium-gray);">
                                No restaurants found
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