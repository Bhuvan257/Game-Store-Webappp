package com.gamestore.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.GameDAO;
import com.gamestore.dao.CartDAO;

import com.gamestore.dao.impl.GameDAOImpl;
import com.gamestore.dao.impl.CartDAOImpl;

import com.gamestore.model.Game;
import com.gamestore.model.Cart;
import com.gamestore.model.User;

@WebServlet("/games")
public class GameServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        // GAME DAO

        GameDAO dao =
            new GameDAOImpl();

        // GET ALL GAMES

        List<Game> games =
            dao.getAllGames();

        // RANDOM FEATURED GAME

        Game featuredGame =
            dao.getRandomGame();

        // SEND TO JSP

        request.setAttribute(
            "gamesList",
            games
        );

        request.setAttribute(
            "featuredGame",
            featuredGame
        );

        // GET LOGGED IN USER

        HttpSession session =
            request.getSession();

        User user =
            (User) session.getAttribute("user");

        // GET USER CART

        if (user != null) {

            CartDAO cartDAO =
                new CartDAOImpl();

            List<Cart> cartGames =
                cartDAO.getCartByUserId(
                    user.getId()
                );

            session.setAttribute(
                "cartGames",
                cartGames
            );
        }

        // OPEN JSP

        request.getRequestDispatcher(
            "games.jsp"
        ).forward(request, response);
    }
}