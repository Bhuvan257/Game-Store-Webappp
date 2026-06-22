package com.gamestore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.gamestore.dao.CartDAO;
import com.gamestore.model.Cart;
import com.gamestore.util.DBConnection;

public class CartDAOImpl implements CartDAO {

	@Override
	public boolean addToCart(Cart cart) {

	    boolean status = false;

	    try {

	        Connection conn =
	            DBConnection.getConnection();

	        // CHECK IF GAME ALREADY EXISTS

	        String checkSql =
	            "SELECT * FROM cart WHERE user_id=? AND game_id=?";

	        PreparedStatement checkPs =
	            conn.prepareStatement(checkSql);

	        checkPs.setInt(1, cart.getUserId());
	        checkPs.setInt(2, cart.getGameId());

	        ResultSet rs =
	            checkPs.executeQuery();

	        // IF ALREADY EXISTS

	        if (rs.next()) {

	            return false;
	        }

	        // INSERT NEW GAME

	        String sql =
	            "INSERT INTO cart(user_id, game_id, quantity) VALUES (?, ?, ?)";

	        PreparedStatement ps =
	            conn.prepareStatement(sql);

	        ps.setInt(1, cart.getUserId());
	        ps.setInt(2, cart.getGameId());
	        ps.setInt(3, cart.getQuantity());

	        int rows =
	            ps.executeUpdate();

	        if (rows > 0) {

	            status = true;
	        }

	    } catch (Exception e) {

	        e.printStackTrace();
	    }

	    return status;
	}

    @Override
    public List<Cart> getCartByUserId(int userId) {

        List<Cart> cartList = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql =
            	    "SELECT " +
            	    "cart.id AS cart_id, " +
            	    "cart.user_id, " +
            	    "cart.game_id, " +
            	    "cart.quantity, " +
            	    "games.title, " +
            	    "games.price, " +
            	    "games.category, " +
            	    "games.image_url " +
            	    "FROM cart " +
            	    "JOIN games ON cart.game_id = games.id " +
            	    "WHERE cart.user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Cart cart = new Cart();

                cart.setId(rs.getInt("cart_id"));
                cart.setUserId(rs.getInt("user_id"));
                cart.setGameId(rs.getInt("game_id"));
                cart.setQuantity(rs.getInt("quantity"));
                
                cart.setGameTitle(rs.getString("title"));
                cart.setGamePrice(rs.getDouble("price"));
                cart.setCategory(rs.getString("category"));
                
                cart.setImageUrl(rs.getString("image_url"));

                cartList.add(cart);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return cartList;
    }

    @Override
    public boolean removeFromCart(int cartId) {

        boolean status = false;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM cart WHERE id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, cartId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    @Override
    public boolean clearCart(int userId) {

        boolean status = false;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "DELETE FROM cart WHERE user_id=?";

            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, userId);

            int rows = ps.executeUpdate();

            if (rows > 0) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}