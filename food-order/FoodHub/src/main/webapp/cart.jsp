<%-- cart.jsp - SHOPPING CART --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.foodhub.model.CartItem" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    List<CartItem> cartItems = (List<CartItem>) request.getAttribute("cartItems");
    Double total = (Double) request.getAttribute("total");
    if (total == null) total = 0.0;
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="page-header-premium">
        <div class="container">
            <span style="font-family: var(--font-script); font-size: 1.2rem; color: var(--gold-light);">
                Your Cart
            </span>
            <h2>Shopping Cart</h2>
            <p>Review your items before checkout</p>
        </div>
    </div>
    
    <div class="container">
        <div class="row g-4">
            <div class="col-lg-8">
                <div class="table-premium-wrapper">
                    <div class="table-responsive">
                        <table class="table table-premium">
                            <thead>
                                <tr>
                                    <th>Item</th>
                                    <th>Restaurant</th>
                                    <th>Price</th>
                                    <th>Qty</th>
                                    <th>Total</th>
                                    <th>Action</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    if (cartItems != null && !cartItems.isEmpty()) {
                                        for (CartItem item : cartItems) {
                                %>
                                <tr>
                                    <td>
                                        <div style="display: flex; align-items: center; gap: 10px;">
                                            <span><%= item.getIsVeg() ? "🟢" : "🔴" %></span>
                                            <strong><%= item.getItemName() %></strong>
                                        </div>
                                    </td>
                                    <td><%= item.getRestaurantName() %></td>
                                    <td>₹<%= item.getPrice() %></td>
                                    <td>
                                        <form action="Cart" method="post" class="d-flex gap-1">
                                            <input type="hidden" name="action" value="update">
                                            <input type="hidden" name="cartId" value="<%= item.getCartId() %>">
                                            <input type="number" name="quantity" value="<%= item.getQuantity() %>" 
                                                   min="0" max="10" style="width: 60px; padding: 3px; border: 2px solid var(--pearl); border-radius: var(--radius-sm); text-align: center;">
                                            <button type="submit" class="btn btn-premium btn-premium-primary" style="padding: 2px 10px; font-size: 0.8rem;">
                                                <i class="fas fa-sync"></i>
                                            </button>
                                        </form>
                                    </td>
                                    <td>₹<%= String.format("%.0f", item.getSubtotal()) %></td>
                                    <td>
                                        <form action="Cart" method="post">
                                            <input type="hidden" name="action" value="remove">
                                            <input type="hidden" name="cartId" value="<%= item.getCartId() %>">
                                            <button type="submit" class="btn btn-premium btn-premium-danger" style="padding: 3px 10px; font-size: 0.8rem;">
                                                <i class="fas fa-times"></i>
                                            </button>
                                        </form>
                                    </td>
                                </tr>
                                <%
                                        }
                                    } else {
                                %>
                                <tr>
                                    <td colspan="6" class="text-center" style="padding: 60px 20px;">
                                        <div style="width: 80px; height: 80px; border-radius: var(--radius-full); 
                                                    background: var(--pearl); display: inline-flex; align-items: center; 
                                                    justify-content: center; margin-bottom: 20px;">
                                            <i class="fas fa-shopping-cart fa-2x" style="color: var(--medium-gray);"></i>
                                        </div>
                                        <h5 style="color: var(--dark-gray); font-family: var(--font-heading);">Your cart is empty</h5>
                                        <p style="color: var(--medium-gray); margin-bottom: 20px;">
                                            Start adding items from your favorite restaurants
                                        </p>
                                        <a href="Restaurants" class="btn btn-premium btn-premium-primary">
                                            <i class="fas fa-utensils me-1"></i> Browse Restaurants
                                        </a>
                                    </td>
                                </tr>
                                <% } %>
                            </tbody>
                        </table>
                    </div>
                </div>
                
                <% if (cartItems != null && !cartItems.isEmpty()) { %>
                <form action="Cart" method="post" class="mt-3">
                    <input type="hidden" name="action" value="clear">
                    <button type="submit" class="btn btn-premium btn-premium-danger" 
                            onclick="return confirm('Clear all items from cart?')">
                        <i class="fas fa-trash me-1"></i> Clear Cart
                    </button>
                </form>
                <% } %>
            </div>
            
            <div class="col-lg-4">
                <div class="summary-card-premium" style="position: sticky; top: 100px;">
                    <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal);">
                        <i class="fas fa-receipt me-2" style="color: var(--primary);"></i>Order Summary
                    </h4>
                    
                    <div class="d-flex justify-content-between mb-2">
                        <span style="color: var(--medium-gray);">Subtotal</span>
                        <span style="font-weight: 600;">₹<%= String.format("%.0f", total) %></span>
                    </div>
                    
                    <div class="d-flex justify-content-between mb-2">
                        <span style="color: var(--medium-gray);">Delivery Fee</span>
                        <span style="font-weight: 600;">₹40</span>
                    </div>
                    
                    <div class="d-flex justify-content-between mb-2">
                        <span style="color: var(--medium-gray);">Tax (5%)</span>
                        <span style="font-weight: 600;">₹<%= String.format("%.0f", total * 0.05) %></span>
                    </div>
                    
                    <hr style="border-color: var(--pearl); margin: 15px 0;">
                    
                    <div class="d-flex justify-content-between" style="font-size: 1.2rem;">
                        <span style="font-weight: 700; color: var(--charcoal);">Grand Total</span>
                        <span style="font-family: var(--font-heading); font-weight: 700; color: var(--primary);">
                            ₹<%= String.format("%.0f", total + 40 + (total * 0.05)) %>
                        </span>
                    </div>
                    
                    <% if (cartItems != null && !cartItems.isEmpty()) { %>
                    <a href="Checkout" class="btn btn-premium btn-premium-success w-100 py-3" 
                       style="margin-top: 20px; font-size: 1rem;">
                        <i class="fas fa-credit-card me-2"></i>Proceed to Checkout
                    </a>
                    <% } else { %>
                    <button class="btn btn-premium w-100 py-3" disabled 
                            style="margin-top: 20px; font-size: 1rem; background: var(--medium-gray); color: white; cursor: not-allowed;">
                        <i class="fas fa-credit-card me-2"></i>Cart Empty
                    </button>
                    <% } %>
                </div>
            </div>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>