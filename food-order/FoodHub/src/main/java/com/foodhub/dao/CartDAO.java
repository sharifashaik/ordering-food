package com.foodhub.dao;

import java.util.List;

import com.foodhub.model.CartItem;

public interface CartDAO {
    List<CartItem> getCartByUserId(Integer userId);
    Boolean addToCart(Integer userId, Integer menuItemId, Integer quantity);
    Boolean updateCartQuantity(Integer cartId, Integer quantity);
    Boolean removeFromCart(Integer cartId);
    Boolean clearCart(Integer userId);
    Integer getCartCount(Integer userId);
    Double getCartTotal(Integer userId);
    Boolean isItemInCart(Integer userId, Integer menuItemId);
}