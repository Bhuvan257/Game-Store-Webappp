<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.gamestore.model.Cart" %>

<!DOCTYPE html>
<html>
<head>

    <title>My Cart</title>

    <link rel="stylesheet"
          href="assets/css/style.css">

</head>

<body>

<div class="main-container">

    <!-- Sidebar -->

    <div class="sidebar">

        <div class="logo">

    <img
        src="assets/images/icons/logo.png"
        class="logo-img"
    >

    <span>GameStore</span>

</div>

        <div class="sidebar-menu">

            <a href="games">Store</a>

            <a href="cart" class="active">Cart</a>

            <a href="library">Library</a>

            <a href="login.jsp">Logout</a>

        </div>

    </div>

    <!-- Main Content -->

    <div class="content">

        <!-- Topbar -->

        <div class="topbar">

            <div class="search-bar">

                <input type="text"
                       placeholder="Search games">

            </div>

        </div>

        <!-- Cart Section -->

        <div class="section-title">
            My Cart
        </div>

        <%
            List<Cart> cartList =
                (List<Cart>) request.getAttribute("cartList");

            double total = 0;
        %>

        <div class="games-grid">

        <%
            if (cartList != null && !cartList.isEmpty()) {

                for (Cart cart : cartList) {

                    total += cart.getGamePrice();
        %>

            <div class="game-card">

                <img class="game-image"
                     src="assets/images/games/<%= cart.getImageUrl() %>"

                     alt="Game Image">

                <div class="game-info">

                    <div class="game-title">
                        <%= cart.getGameTitle() %>
                    </div>

                    <div class="game-category">
                        <%= cart.getCategory() %>
                    </div>

                    <div class="game-price">
                        ₹<%= cart.getGamePrice() %>
                    </div>

                </div>

            </div>

        <%
                }
            }
        %>

        </div>

        <br><br>

        <h2>
            Total: ₹<%= total %>
        </h2>

        <br>

        <form action="checkout"
      method="get">

    <button class="buy-btn"
            style="width:250px;
                   font-size:18px;">

        Proceed To Checkout

    </button>

</form>

    </div>

</div>

</body>
</html>