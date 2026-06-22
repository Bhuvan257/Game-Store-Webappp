package com.gamestore.dao;

import java.util.List;

import com.gamestore.model.Cart;
import com.gamestore.model.Order;

public interface OrderDAO {

    boolean placeOrder(int userId,
                       List<Cart> cartList);

    List<Order> getOrdersByUserId(int userId);
}