package com.gamestore.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.gamestore.dao.CartDAO;
import com.gamestore.dao.OrderDAO;

import com.gamestore.dao.impl.CartDAOImpl;
import com.gamestore.dao.impl.OrderDAOImpl;

import com.gamestore.model.Cart;
import com.gamestore.model.User;

@WebServlet("/buy-games")
public class BuyGamesServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session =
            request.getSession();

        User user =
            (User) session.getAttribute("user");

        if (user == null) {

            response.sendRedirect("login.jsp");
            return;
        }

        int userId = user.getId();

        CartDAO cartDAO =
            new CartDAOImpl();

        List<Cart> cartList =
            cartDAO.getCartByUserId(userId);

        if (cartList == null ||
            cartList.isEmpty()) {

            response.sendRedirect("cart");
            return;
        }

        OrderDAO orderDAO =
            new OrderDAOImpl();

        boolean orderPlaced =
            orderDAO.placeOrder(userId,
                                cartList);

        if (orderPlaced) {

            cartDAO.clearCart(userId);

            response.sendRedirect(
            	    "order-success.jsp"
            	);

        } else {

            response.sendRedirect("cart");
        }
    }
}