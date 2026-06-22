package com.gamestore.servlet;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.gamestore.dao.OrderDAO;
import com.gamestore.dao.impl.OrderDAOImpl;

import com.gamestore.model.Order;
import com.gamestore.model.User;

@WebServlet("/library")
public class LibraryServlet extends HttpServlet {

    @Override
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

        OrderDAO orderDAO =
            new OrderDAOImpl();

        List<Order> libraryGames =
            orderDAO.getOrdersByUserId(
                user.getId());

        request.setAttribute(
            "libraryGames",
            libraryGames
        );

        request.getRequestDispatcher(
            "library.jsp"
        ).forward(request, response);
    }
}