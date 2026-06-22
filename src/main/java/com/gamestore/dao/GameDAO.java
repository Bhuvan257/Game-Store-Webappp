package com.gamestore.dao;

import java.util.List;

import com.gamestore.model.Game;

public interface GameDAO {

    // Get all games
    List<Game> getAllGames();

    // Get game by ID
    Game getGameById(int id);

    // Get games by category
    List<Game> getGamesByCategory(String category);
    
    Game getRandomGame();
}