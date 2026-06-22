<%@ page import="java.util.List" %>
<%@ page import="com.gamestore.model.Cart" %>

<%@ page import="com.gamestore.model.User" %>
<%@ page import="com.gamestore.dao.CartDAO" %>
<%@ page import="com.gamestore.dao.impl.CartDAOImpl" %>

<%
List<Cart> cartList =
    (List<Cart>) request.getAttribute(
        "checkoutItems"
    );

if (cartList == null) {

    User user =
        (User) session.getAttribute(
            "user"
        );

    CartDAO cartDAO =
        new CartDAOImpl();

    cartList =
        cartDAO.getCartByUserId(
            user.getId()
        );
}

double total = 0;

for (Cart game : cartList) {

    total +=
        game.getGamePrice();
}
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Checkout</title>

<link rel="stylesheet"
      href="assets/css/style.css">

</head>

<body>

<div class="checkout-page">

    <!-- LEFT -->

    <div class="checkout-left">

        <h1 class="checkout-title">

            Payment Details

        </h1>

        <form action="buy-games"
              method="post">

            <input
                type="text"
                placeholder="Card Holder Name"
                class="auth-input"
            >

            <input
                type="text"
                placeholder="Card Number"
                class="auth-input"
            >

            <div class="checkout-row">

                <input
                    type="text"
                    placeholder="MM/YY"
                    class="auth-input"
                >

                <input
                    type="text"
                    placeholder="CVV"
                    class="auth-input"
                >

            </div>

            <button class="auth-btn">

                PLACE ORDER

            </button>

        </form>

    </div>

    <!-- RIGHT -->

    <div class="checkout-right">

        <h2 class="summary-title">

            Order Summary

        </h2>

        <%
        for (Cart game : cartList) {
        %>

        <div class="summary-game">

            <span>
                <%= game.getGameTitle() %>
            </span>

            <span>
                &#8377;<%= game.getGamePrice() %>
            </span>

        </div>

        <%
        }
        %>

        <div class="summary-total">

            Total: &#8377;<%= total %>

        </div>

    </div>

</div>

</body>
</html>