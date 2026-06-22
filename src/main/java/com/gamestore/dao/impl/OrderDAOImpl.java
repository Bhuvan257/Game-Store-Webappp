package com.gamestore.dao.impl;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.List;
import java.util.ArrayList;

import com.gamestore.dao.OrderDAO;
import com.gamestore.model.Cart;
import com.gamestore.model.Order;
import com.gamestore.util.DBConnection;

import java.sql.Statement;

public class OrderDAOImpl implements OrderDAO {

    @Override
    public boolean placeOrder(int userId,
                              List<Cart> cartList) {

        boolean status = false;

        try {

            Connection conn =
                DBConnection.getConnection();

            // 1. Create Order

            String orderSql =
            	    "INSERT INTO orders(user_id, total_amount, status) " +
            	    "VALUES (?, ?, ?)";

            PreparedStatement orderPs =
                conn.prepareStatement(
                    orderSql,
                    Statement.RETURN_GENERATED_KEYS
                );

            orderPs.setInt(1, userId);
            
            double totalAmount = 0;

            for (Cart cart : cartList) {
                totalAmount += cart.getGamePrice();
            }

            orderPs.setDouble(2, totalAmount);

            orderPs.setString(3, "COMPLETED");

            int orderRows =
                orderPs.executeUpdate();

            if (orderRows > 0) {

                ResultSet rs =
                    orderPs.getGeneratedKeys();

                int orderId = 0;

                if (rs.next()) {
                    orderId = rs.getInt(1);
                }

                // 2. Insert Order Items

                String itemSql =
                	    "INSERT INTO order_items(order_id, game_id, quantity, price) " +
                	    "VALUES (?, ?, ?, ?)";

                PreparedStatement itemPs =
                    conn.prepareStatement(itemSql);

                for (Cart cart : cartList) {

                    itemPs.setInt(1, orderId);

                    itemPs.setInt(2,
                                  cart.getGameId());

                    itemPs.setInt(3,
                            cart.getQuantity());

                    itemPs.setDouble(4,
                            cart.getGamePrice());

                    itemPs.executeUpdate();
                }

                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public List<Order> getOrdersByUserId(int userId) {

        List<Order> orders =
            new ArrayList<>();

        try {

            Connection conn =
                DBConnection.getConnection();

            String sql =
                "SELECT DISTINCT " +
                "games.title, " +
                "games.image_url, " +
                "games.price, " +
                "games.category " +
                "FROM orders " +
                "JOIN order_items " +
                "ON orders.id = order_items.order_id " +
                "JOIN games " +
                "ON order_items.game_id = games.id " +
                "WHERE orders.user_id=?";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs =
                ps.executeQuery();

            while (rs.next()) {

                Order order =
                    new Order();

                order.setGameTitle(
                    rs.getString("title"));

                order.setImageUrl(
                    rs.getString("image_url"));

                order.setPrice(
                    rs.getDouble("price"));

                order.setCategory(
                    rs.getString("category"));

                orders.add(order);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return orders;
    }
}