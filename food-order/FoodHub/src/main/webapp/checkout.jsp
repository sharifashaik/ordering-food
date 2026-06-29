<%-- checkout.jsp - CHECKOUT PAGE --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.CartItem, com.foodhub.model.Restaurant" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
    Restaurant restaurant = (Restaurant) request.getAttribute("restaurant");
    Double subtotal = (Double) request.getAttribute("subtotal");
    Double tax = (Double) request.getAttribute("tax");
    Double deliveryFee = (Double) request.getAttribute("deliveryFee");
    Double grandTotal = (Double) request.getAttribute("grandTotal");
    if (subtotal == null) subtotal = 0.0;
    if (tax == null) tax = 0.0;
    if (deliveryFee == null) deliveryFee = 40.0;
    if (grandTotal == null) grandTotal = 0.0;
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                Almost there!
            </span>
            <h2>Checkout</h2>
            <p>Confirm your order and delivery details</p>
        </div>
    </div>
    
    <div class="container">
        <% if (request.getAttribute("errorMsg") != null) { %>
        <div class="alert alert-premium alert-danger alert-dismissible fade show">
            <i class="fas fa-exclamation-circle me-2"></i>
            <%= request.getAttribute("errorMsg") %>
            <button type="button" class="btn-close" data-bs-dismiss="alert"></button>
        </div>
        <% } %>
        
        <div class="row g-4">
            <div class="col-lg-7">
                <div class="form-premium">
                    <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal); margin-bottom: 20px;">
                        <i class="fas fa-truck me-2" style="color: var(--primary);"></i>Delivery Details
                    </h4>
                    
                    <form action="Checkout" method="post">
                        <div class="mb-3">
                            <label class="form-label">Delivery Address <span style="color: var(--danger);">*</span></label>
                            <textarea class="form-control" name="deliveryAddress" rows="3" required 
                                      placeholder="Enter your full delivery address"></textarea>
                        </div>
                        
                        <div class="mb-3">
                            <label class="form-label">Delivery Instructions</label>
                            <input type="text" class="form-control" name="deliveryInstructions" 
                                   placeholder="E.g., Gate code, landmark, etc.">
                        </div>
                        
                        <div class="mb-3">
                            <label class="form-label">Special Requests</label>
                            <input type="text" class="form-control" name="specialRequests" 
                                   placeholder="E.g., Extra napkins, no onions, etc.">
                        </div>
                        
                        <div class="mb-3">
                            <label class="form-label">Payment Method <span style="color: var(--danger);">*</span></label>
                            <select class="form-select" name="paymentMethod" required>
                                <option value="">Select payment method</option>
                                <option value="CARD">Credit / Debit Card</option>
                                <option value="UPI">UPI</option>
                                <option value="NETBANKING">Net Banking</option>
                                <option value="COD">Cash on Delivery</option>
                            </select>
                        </div>
                        
                        <button type="submit" class="btn btn-premium btn-premium-success w-100 py-3" 
                                style="font-size: 1.1rem;">
                            <i class="fas fa-check-circle me-2"></i>Place Order
                        </button>
                    </form>
                </div>
            </div>
            
            <div class="col-lg-5">
                <div class="summary-card-premium" style="position: sticky; top: 100px;">
                    <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal);">
                        <i class="fas fa-receipt me-2" style="color: var(--primary);"></i>Order Summary
                    </h4>
                    
                    <div style="background: var(--pearl); border-radius: var(--radius-md); padding: 15px; margin-bottom: 15px;">
                        <p style="margin-bottom: 0; font-weight: 600;">
                            <i class="fas fa-store me-1"></i> <%= restaurant != null ? restaurant.getRestaurantName() : "Restaurant" %>
                        </p>
                        <p style="font-size: 0.85rem; color: var(--medium-gray); margin-bottom: 0;">
                            <%= restaurant != null ? restaurant.getAddress() : "" %>
                        </p>
                    </div>
                    
                    <div style="margin-bottom: 15px;">
                        <%
                            if (cartItems != null && !cartItems.isEmpty()) {
                                for (CartItem item : cartItems) {
                        %>
                        <div class="d-flex justify-content-between mb-1">
                            <span style="font-size: 0.9rem;">
                                <%= item.getQuantity() %>x <%= item.getItemName() %>
                            </span>
                            <span style="font-weight: 500;">₹<%= String.format("%.0f", item.getSubtotal()) %></span>
                        </div>
                        <%      }
                            } %>
                    </div>
                    
                    <hr style="border-color: var(--pearl); margin: 10px 0;">
                    
                    <div class="d-flex justify-content-between mb-1">
                        <span style="color: var(--medium-gray);">Subtotal</span>
                        <span>₹<%= String.format("%.0f", subtotal) %></span>
                    </div>
                    
                    <div class="d-flex justify-content-between mb-1">
                        <span style="color: var(--medium-gray);">Delivery Fee</span>
                        <span>₹<%= String.format("%.0f", deliveryFee) %></span>
                    </div>
                    
                    <div class="d-flex justify-content-between mb-1">
                        <span style="color: var(--medium-gray);">Tax (5%)</span>
                        <span>₹<%= String.format("%.0f", tax) %></span>
                    </div>
                    
                    <hr style="border-color: var(--pearl); margin: 15px 0;">
                    
                    <div class="d-flex justify-content-between" style="font-size: 1.2rem;">
                        <span style="font-weight: 700; color: var(--charcoal);">Total</span>
                        <span style="font-family: var(--font-heading); font-weight: 700; color: var(--primary);">
                            ₹<%= String.format("%.0f", grandTotal) %>
                        </span>
                    </div>
                    
                    <div style="margin-top: 15px; padding-top: 15px; border-top: 2px solid var(--pearl);">
                        <div class="d-flex justify-content-between">
                            <span style="color: var(--medium-gray); font-size: 0.85rem;">Items</span>
                            <span style="font-weight: 500;">
                                <% 
                                    int count = 0;
                                    if (cartItems != null) {
                                        for (CartItem item : cartItems) {
                                            count += item.getQuantity();
                                        }
                                    }
                                %>
                                <%= count %> items
                            </span>
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>