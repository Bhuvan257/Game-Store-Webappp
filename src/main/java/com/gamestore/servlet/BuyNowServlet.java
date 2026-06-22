package com.gamestore.servlet;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.GameDAO;
import com.gamestore.dao.impl.GameDAOImpl;

import com.gamestore.model.Cart;
import com.gamestore.model.Game;

@WebServlet("/buy-now")
public class BuyNowServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        int gameId =
            Integer.parseInt(
                request.getParameter("gameId")
            );

        GameDAO dao =
            new GameDAOImpl();

        Game game =
            dao.getGameById(gameId);

        Cart item = new Cart();

        item.setGameId(game.getId());

        item.setGameTitle(
            game.getTitle()
        );

        item.setGamePrice(
            game.getPrice()
        );

        item.setCategory(
            game.getCategory()
        );

        item.setImageUrl(
            game.getImageUrl()
        );

        item.setQuantity(1);

        List<Cart> checkoutItems =
            new ArrayList<>();

        checkoutItems.add(item);

        request.setAttribute(
            "checkoutItems",
            checkoutItems
        );

        request.setAttribute(
            "buyNow",
            true
        );

        request.getRequestDispatcher(
            "checkout.jsp"
        ).forward(request, response);
    }
}