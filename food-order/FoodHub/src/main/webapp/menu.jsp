<%-- menu.jsp - RESTAURANT MENU --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.MenuItem, com.foodhub.model.Restaurant" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    Restaurant restaurant = (Restaurant) request.getAttribute("restaurant");
    List<MenuItem> menuItems = (List<MenuItem>) request.getAttribute("menuItems");
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <div class="row align-items-center">
                <div class="col">
                    <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                        Menu
                    </span>
                    <h2><%= restaurant != null ? restaurant.getRestaurantName() : "Restaurant" %></h2>
                    <p><%= restaurant != null ? restaurant.getCuisineType() + " • " + restaurant.getAddress() : "" %></p>
                </div>
                <div class="col-auto">
                    <a href="Restaurants" class="btn btn-premium" 
                       style="background: rgba(255,255,255,0.15); color: white; border: 1px solid rgba(255,255,255,0.3);">
                        <i class="fas fa-arrow-left me-1"></i> Back
                    </a>
                </div>
            </div>
        </div>
    </div>
    
    <div class="container">
        <div class="row g-4">
            <%
                if (menuItems != null && !menuItems.isEmpty()) {
                    for (MenuItem item : menuItems) {
            %>
            <div class="col-lg-6">
                <div class="menu-item-card">
                    <div class="menu-item-content">
                        <div class="menu-item-info">
                            <div class="menu-item-header">
                                <h5 class="menu-item-name">
                                    <%= item.getIsVeg() ? "🟢" : "🔴" %> 
                                    <%= item.getItemName() %>
                                </h5>
                                <span class="menu-item-price">₹<%= item.getPrice() %></span>
                            </div>
                            <p class="menu-item-desc"><%= item.getDescription() != null ? item.getDescription() : "" %></p>
                            <span class="badge-premium badge-approved" style="font-size: 0.7rem;">
                                <%= item.getCategory() %>
                            </span>
                            <span style="font-size: 0.7rem; color: var(--medium-gray); margin-left: 10px;">
                                <i class="fas fa-clock"></i> <%= item.getPreparationTime() %> min
                            </span>
                        </div>
                        <div class="menu-item-actions">
                            <form action="Cart" method="post" class="d-flex gap-2 align-items-center">
                                <input type="hidden" name="action" value="add">
                                <input type="hidden" name="menuItemId" value="<%= item.getItemId() %>">
                                <input type="number" name="quantity" value="1" min="1" max="10" 
                                       style="width: 60px; padding: 5px; border: 2px solid var(--pearl); border-radius: var(--radius-sm); text-align: center;">
                                <button type="submit" class="btn btn-premium btn-premium-primary" 
                                        style="padding: 5px 15px; font-size: 0.85rem;">
                                    <i class="fas fa-plus"></i> Add
                                </button>
                            </form>
                        </div>
                    </div>
                </div>
            </div>
            <%
                    }
                } else {
            %>
            <div class="col-12 text-center py-5">
                <i class="fas fa-utensils fa-3x" style="color: var(--medium-gray); margin-bottom: 15px;"></i>
                <h4 style="color: var(--medium-gray);">No menu items available</h4>
                <p style="color: var(--medium-gray);">This restaurant hasn't added any items yet.</p>
            </div>
            <% } %>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>