<%@ page import="java.util.List" %>
<%@ page import="com.gamestore.model.Order" %>

<%
List<Order> libraryGames =
    (List<Order>) request.getAttribute("libraryGames");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Library</title>

<link rel="stylesheet"
      href="assets/css/style.css">

</head>

<body>

<div class="main-container">

    <!-- SIDEBAR -->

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

            <a href="cart" >Cart</a>

            <a href="library" class="active">Library</a>

            <a href="login.jsp">Logout</a>

        </div>

    </div>

    <!-- MAIN CONTENT -->

    <div class="content">

        <div class="library-header">

    <h1 class="section-title">
        My Library
    </h1>

    <form action="clear-library"
          method="post">

        <button class="clear-btn">

            Clear Library

        </button>

    </form>

</div>
	

        <div class="games-grid">

        <%
        if (libraryGames != null) {

            for (Order game : libraryGames) {
        %>

            <div class="game-card">

                <img
                    src="assets/images/games/<%= game.getImageUrl() %>"
                    class="game-image"
                >

                <div class="game-info">

                    <h3>
                        <%= game.getGameTitle() %>
                    </h3>

                    <p class="category">
                        <%= game.getCategory() %>
                    </p>

                    <p class="price">
                        Owned
                    </p>

                </div>

            </div>

        <%
            }
        }
        %>

        </div>

    </div>

</div>

</body>
</html>