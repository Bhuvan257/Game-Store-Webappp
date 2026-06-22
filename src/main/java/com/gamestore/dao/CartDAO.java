package com.gamestore.dao;

import java.util.List;

import com.gamestore.model.Cart;

public interface CartDAO {

    // Add item to cart
    boolean addToCart(Cart cart);

    // Get cart items by user
    List<Cart> getCartByUserId(int userId);

    // Remove item from cart
    boolean removeFromCart(int cartId);

    // Clear entire cart
    boolean clearCart(int userId);
}