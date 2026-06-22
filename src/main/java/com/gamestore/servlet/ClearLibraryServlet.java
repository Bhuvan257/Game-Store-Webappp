package com.gamestore.servlet;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import com.gamestore.util.DBConnection;
import com.gamestore.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/clear-library")
public class ClearLibraryServlet extends HttpServlet {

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

        try {

            Connection conn =
                DBConnection.getConnection();

            // Delete order items first

            String deleteItemsSql =
                "DELETE order_items " +
                "FROM order_items " +
                "JOIN orders " +
                "ON order_items.order_id = orders.id " +
                "WHERE orders.user_id=?";

            PreparedStatement itemPs =
                conn.prepareStatement(deleteItemsSql);

            itemPs.setInt(1, userId);

            itemPs.executeUpdate();

            // Delete orders

            String deleteOrdersSql =
                "DELETE FROM orders WHERE user_id=?";

            PreparedStatement orderPs =
                conn.prepareStatement(deleteOrdersSql);

            orderPs.setInt(1, userId);

            orderPs.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }

        response.sendRedirect("library");
    }
}