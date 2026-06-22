package com.gamestore.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.CartDAO;
import com.gamestore.dao.impl.CartDAOImpl;
import com.gamestore.model.Cart;
import com.gamestore.model.User;

@WebServlet("/add-to-cart")
public class AddToCartServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get logged-in user from session
        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        // If not logged in
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        // Get game ID from form
        int gameId = Integer.parseInt(
                request.getParameter("gameId"));

        // Create cart object
        Cart cart = new Cart();

        cart.setUserId(user.getId());
        cart.setGameId(gameId);
        cart.setQuantity(1);

        // Call DAO
        CartDAO dao = new CartDAOImpl();

        boolean status =
        	    dao.addToCart(cart);
        System.out.println(status);

        	if (status) {

        	    response.sendRedirect("games");

        	} else {

        	    response.sendRedirect(
        	        "games?message=exists"
        	    );
        	}
    }
    
    
}