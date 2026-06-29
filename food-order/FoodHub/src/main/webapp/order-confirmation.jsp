<%-- order-confirmation.jsp - ORDER CONFIRMATION --%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.foodhub.model.OrderSummary, com.foodhub.model.Order, com.foodhub.model.OrderItem, java.util.List" %>
<%
    String role = (String) session.getAttribute("role");
    if (role == null) { response.sendRedirect("login.jsp"); return; }
    OrderSummary summary = (OrderSummary) request.getAttribute("summary");
%>
<%@ include file="includes/header.jsp" %>
<%@ include file="includes/navbar.jsp" %>

<main style="background: var(--cream); padding-bottom: 60px;">
    
    <div class="container" style="padding-top: 40px;">
        <div class="row justify-content-center">
            <div class="col-lg-8">
                <div style="text-align: center; margin-bottom: 40px;">
                    <div style="width: 100px; height: 100px; border-radius: var(--radius-full); 
                                background: var(--success-light); display: inline-flex; align-items: center; 
                                justify-content: center; margin-bottom: 20px;">
                        <i class="fas fa-check-circle" style="font-size: 4rem; color: var(--success);"></i>
                    </div>
                    <h2 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal);">
                        Order Placed Successfully! 🎉
                    </h2>
                    <p style="color: var(--medium-gray); font-size: 1.1rem;">
                        Your order has been confirmed and will be delivered shortly.
                    </p>
                    
                    <div style="background: var(--pearl); border-radius: var(--radius-lg); padding: 15px 25px; 
                                display: inline-block; margin-top: 10px;">
                        <span style="font-weight: 600;">Order #</span>
                        <span style="font-family: monospace; font-size: 1.1rem; font-weight: 700;">
                            <%= summary != null && summary.getOrder() != null ? summary.getOrder().getOrderNumber() : "" %>
                        </span>
                    </div>
                </div>
                
                <% if (summary != null) { %>
                <div class="summary-card-premium">
                    <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal);">
                        <i class="fas fa-receipt me-2" style="color: var(--primary);"></i>Order Details
                    </h4>
                    
                    <div class="row g-3">
                        <div class="col-md-6">
                            <div style="background: var(--pearl); border-radius: var(--radius-md); padding: 15px;">
                                <div style="font-size: 0.75rem; color: var(--medium-gray); text-transform: uppercase; 
                                            letter-spacing: 1px; font-weight: 600;">Restaurant</div>
                                <div style="font-weight: 600;">
                                    <%= summary.getRestaurant() != null ? summary.getRestaurant().getRestaurantName() : "" %>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div style="background: var(--pearl); border-radius: var(--radius-md); padding: 15px;">
                                <div style="font-size: 0.75rem; color: var(--medium-gray); text-transform: uppercase; 
                                            letter-spacing: 1px; font-weight: 600;">Delivery Address</div>
                                <div style="font-weight: 600;">
                                    <%= summary.getOrder() != null ? summary.getOrder().getDeliveryAddress() : "" %>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div style="background: var(--pearl); border-radius: var(--radius-md); padding: 15px;">
                                <div style="font-size: 0.75rem; color: var(--medium-gray); text-transform: uppercase; 
                                            letter-spacing: 1px; font-weight: 600;">Payment Method</div>
                                <div style="font-weight: 600;">
                                    <%= summary.getOrder() != null ? summary.getOrder().getPaymentMethod() : "" %>
                                </div>
                            </div>
                        </div>
                        <div class="col-md-6">
                            <div style="background: var(--pearl); border-radius: var(--radius-md); padding: 15px;">
                                <div style="font-size: 0.75rem; color: var(--medium-gray); text-transform: uppercase; 
                                            letter-spacing: 1px; font-weight: 600;">Estimated Delivery</div>
                                <div style="font-weight: 600;">
                                    <%= summary.getOrder() != null && summary.getOrder().getEstimatedDeliveryTime() != null ? 
                                        summary.getOrder().getEstimatedDeliveryTime() : "30 minutes" %>
                                </div>
                            </div>
                        </div>
                    </div>
                </div>
                
                <div class="summary-card-premium">
                    <h4 style="font-family: var(--font-heading); font-weight: 700; color: var(--charcoal);">
                        <i class="fas fa-utensils me-2" style="color: var(--primary);"></i>Order Items
                    </h4>
                    
                    <div class="table-premium-wrapper" style="box-shadow: none; border: 1px solid var(--pearl);">
                        <table class="table table-premium mb-0">
                            <thead>
                                <tr>
                                    <th>Item</th>
                                    <th>Qty</th>
                                    <th>Price</th>
                                    <th class="text-end">Total</th>
                                </tr>
                            </thead>
                            <tbody>
                                <%
                                    List<OrderItem> items = summary.getItems();
                                    if (items != null && !items.isEmpty()) {
                                        for (OrderItem item : items) {
                                %>
                                <tr>
                                    <td><%= item.getItemName() %></td>
                                    <td><%= item.getQuantity() %></td>
                                    <td>₹<%= String.format("%.0f", item.getUnitPrice()) %></td>
                                    <td class="text-end" style="font-weight: 600;">
                                        ₹<%= String.format("%.0f", item.getTotalPrice()) %>
                                    </td>
                                </tr>
                                <%
                                        }
                                    }
                                %>
                            </tbody>
                            <tfoot>
                                <tr style="background: var(--pearl);">
                                    <td colspan="3" style="font-weight: 600;">Subtotal</td>
                                    <td class="text-end" style="font-weight: 600;">
                                        ₹<%= String.format("%.0f", summary.getSubtotal()) %>
                                    </td>
                                </tr>
                                <tr style="background: var(--pearl);">
                                    <td colspan="3" style="font-weight: 600;">Delivery Fee</td>
                                    <td class="text-end" style="font-weight: 600;">
                                        ₹<%= String.format("%.0f", summary.getDeliveryFee()) %>
                                    </td>
                                </tr>
                                <tr style="background: var(--pearl);">
                                    <td colspan="3" style="font-weight: 600;">Tax (5%)</td>
                                    <td class="text-end" style="font-weight: 600;">
                                        ₹<%= String.format("%.0f", summary.getTaxAmount()) %>
                                    </td>
                                </tr>
                                <tr style="background: var(--primary-gradient); color: white;">
                                    <td colspan="3" style="font-weight: 700; font-size: 1.1rem;">Grand Total</td>
                                    <td class="text-end" style="font-weight: 700; font-size: 1.1rem;">
                                        ₹<%= String.format("%.0f", summary.getGrandTotal()) %>
                                    </td>
                                </tr>
                            </tfoot>
                        </table>
                    </div>
                </div>
                <% } %>
                
                <div class="d-flex gap-3 justify-content-center mt-4">
                    <a href="Restaurants" class="btn btn-premium btn-premium-primary">
                        <i class="fas fa-utensils me-1"></i> Order Again
                    </a>
                    <a href="MyOrders" class="btn btn-premium btn-premium-outline">
                        <i class="fas fa-list me-1"></i> My Orders
                    </a>
                </div>
            </div>
        </div>
    </div>
</main>

<%@ include file="includes/footer.jsp" %>