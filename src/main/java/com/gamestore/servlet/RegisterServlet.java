package com.gamestore.servlet;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.gamestore.dao.UserDAO;
import com.gamestore.dao.impl.UserDAOImpl;
import com.gamestore.model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Get form data
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        // 2. Create model object
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password);

        // 3. Call DAO
        UserDAO dao = new UserDAOImpl();
        boolean status = dao.registerUser(user);

        // 4. Send response
        if (status) {
            response.getWriter().println("Registration Successful!");
        } else {
            response.getWriter().println("Registration Failed!");
        }
    }
}