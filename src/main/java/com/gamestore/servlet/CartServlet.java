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

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");

        // If user not logged in
        if (user == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        CartDAO dao = new CartDAOImpl();

        List<Cart> cartList =
                dao.getCartByUserId(user.getId());

        request.setAttribute("cartList", cartList);

        request.getRequestDispatcher("cart.jsp")
               .forward(request, response);
    }
}