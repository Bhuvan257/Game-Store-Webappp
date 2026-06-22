package com.gamestore.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.UserDAO;
import com.gamestore.dao.impl.UserDAOImpl;
import com.gamestore.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO dao = new UserDAOImpl();
        User user = dao.loginUser(email, password);

        if (user != null) {
            // 🔥 Create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);

            response.sendRedirect("games");
        } else {

            response.sendRedirect(
                "login.jsp?error=invalid"
            );
        }
    }
}