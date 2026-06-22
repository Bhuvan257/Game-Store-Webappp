package com.gamestore.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import java.util.ArrayList;
import java.util.List;

import com.gamestore.dao.GameDAO;
import com.gamestore.model.Game;
import com.gamestore.util.DBConnection;

public class GameDAOImpl implements GameDAO {

    @Override
    public List<Game> getAllGames() {

        List<Game> games = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM games";
            PreparedStatement ps = conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Game game = new Game();

                game.setId(rs.getInt("id"));
                game.setTitle(rs.getString("title"));
                game.setDescription(rs.getString("description"));
                game.setPrice(rs.getDouble("price"));
                game.setImageUrl(rs.getString("image_url"));
                game.setCategory(rs.getString("category"));

                games.add(game);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return games;
    }

    @Override
    public Game getGameById(int id) {

        Game game = null;

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM games WHERE id=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                game = new Game();

                game.setId(rs.getInt("id"));
                game.setTitle(rs.getString("title"));
                game.setDescription(rs.getString("description"));
                game.setPrice(rs.getDouble("price"));
                game.setImageUrl(rs.getString("image_url"));
                game.setCategory(rs.getString("category"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return game;
    }

    @Override
    public List<Game> getGamesByCategory(String category) {

        List<Game> games = new ArrayList<>();

        try {
            Connection conn = DBConnection.getConnection();

            String sql = "SELECT * FROM games WHERE category=?";
            PreparedStatement ps = conn.prepareStatement(sql);

            ps.setString(1, category);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {

                Game game = new Game();

                game.setId(rs.getInt("id"));
                game.setTitle(rs.getString("title"));
                game.setDescription(rs.getString("description"));
                game.setPrice(rs.getDouble("price"));
                game.setImageUrl(rs.getString("image_url"));
                game.setCategory(rs.getString("category"));

                games.add(game);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return games;
    }
    
    @Override
    public Game getRandomGame() {

        Game game = null;

        try {

            Connection conn = DBConnection.getConnection();

            String sql =
                "SELECT * FROM games ORDER BY RAND() LIMIT 1";

            PreparedStatement ps =
                conn.prepareStatement(sql);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                game = new Game();

                game.setId(rs.getInt("id"));
                game.setTitle(rs.getString("title"));
                game.setDescription(rs.getString("description"));
                game.setPrice(rs.getDouble("price"));
                game.setImageUrl(rs.getString("image_url"));
                game.setCategory(rs.getString("category"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return game;
    }
}