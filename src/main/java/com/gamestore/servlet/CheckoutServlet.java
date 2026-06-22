package com.gamestore.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.CartDAO;
import com.gamestore.dao.impl.CartDAOImpl;

import com.gamestore.model.Cart;
import com.gamestore.model.User;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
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

        CartDAO dao =
            new CartDAOImpl();

        List<Cart> cartList =
            dao.getCartByUserId(user.getId());

        double total = 0;

        for (Cart cart : cartList) {

            total += cart.getGamePrice();
        }

        request.setAttribute(
            "cartList",
            cartList
        );

        request.setAttribute(
            "total",
            total
        );

        request.getRequestDispatcher(
            "checkout.jsp"
        ).forward(request, response);
    }
}