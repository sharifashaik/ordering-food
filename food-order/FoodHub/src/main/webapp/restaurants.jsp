<%-- restaurants.jsp - RESTAURANT LIST --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.Restaurant" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                Discover
            </span>
            <h2>Restaurants Near You</h2>
            <p>Explore the best dining options in your city</p>
        </div>
    </div>
    
    <div class="container">
        <!-- Search Bar -->
        <div class="row mb-4">
            <div class="col-md-8 mx-auto">
                <div class="search-wrapper">
                    <form action="Restaurants" method="get" class="d-flex gap-2">
                        <input type="text" class="form-control" name="city" 
                               placeholder="Search by city..." 
                               style="border: 2px solid var(--pearl); border-radius: var(--radius-xl); padding: 12px 20px;">
                        <button type="submit" class="btn btn-premium btn-premium-primary">
                            <i class="fas fa-search"></i> Search
                        </button>
                    </form>
                </div>
            </div>
        </div>
        
        <div class="row g-4">
            <%
                List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants");
                if (restaurants != null && !restaurants.isEmpty()) {
                    for (Restaurant r : restaurants) {
            %>
            <div class="col-lg-4 col-md-6">
                <div class="restaurant-card">
                    <div class="restaurant-image" 
                         style="background-image: url('<%= r.getImageUrl() != null ? r.getImageUrl() : "https://images.unsplash.com/photo-1517248135467-4c7edcad34c4?w=400&q=80" %>')">
                        <span class="restaurant-badge">
                            <i class="fas fa-star" style="color: var(--gold);"></i> <%= r.getRating() %>
                        </span>
                    </div>
                    <div class="restaurant-body">
                        <h5 class="restaurant-name"><%= r.getRestaurantName() %></h5>
                        <p class="restaurant-cuisine">
                            <span class="badge-premium badge-approved"><%= r.getCuisineType() %></span>
                        </p>
                        <p class="restaurant-address">
                            <i class="fas fa-map-marker-alt me-1" style="color: var(--primary);"></i>
                            <%= r.getAddress() %>, <%= r.getCity() %>
                        </p>
                        <a href="Menu?restaurantId=<%= r.getRestaurantId() %>" 
                           class="btn btn-premium btn-premium-primary w-100">
                            <i class="fas fa-utensils me-1"></i> View Menu
                        </a>
                    </div>
                </div>
            </div>
            <%
                    }
                } else {
            %>
            <div class="col-12 text-center py-5">
                <i class="fas fa-store-slash fa-3x" style="color: var(--medium-gray); margin-bottom: 15px;"></i>
                <h4 style="color: var(--medium-gray);">No restaurants found</h4>
                <p style="color: var(--medium-gray);">Try searching for a different city or cuisine</p>
            </div>
            <% } %>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>