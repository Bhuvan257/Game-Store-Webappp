package com.gamestore.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.GameDAO;
import com.gamestore.dao.impl.GameDAOImpl;

import com.gamestore.model.Game;

@WebServlet("/game-details")
public class GameDetailsServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        int gameId =
            Integer.parseInt(
                request.getParameter("id")
            );

        GameDAO dao =
            new GameDAOImpl();

        Game game =
            dao.getGameById(gameId);

        request.setAttribute(
            "game",
            game
        );

        request.getRequestDispatcher(
            "game-details.jsp"
        ).forward(request, response);
    }
}