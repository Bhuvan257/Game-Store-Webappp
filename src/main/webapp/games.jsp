<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<%@ page import="java.util.List" %>
<%@ page import="com.gamestore.model.Game" %>

<!DOCTYPE html>
<html>
<head>

    <title>Game Store</title>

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

            <a href="games" class="active">Store</a>

            <a href="cart">Cart</a>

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
       				id="searchInput"
       				placeholder="Search games">

            </div>
            
            <div class="filter-box">

    <select id="categoryFilter">

        <option value="all">
            All Categories
        </option>

        <option value="RPG">
            RPG
        </option>

        <option value="Action">
            Action
        </option>

        <option value="Sports">
            Sports
        </option>

        <option value="Racing">
            Racing
        </option>

        <option value="Multiplayer">
            Multiplayer
        </option>

    </select>

</div>

        </div>
		
		<%
    Game featuredGame =
        (Game) request.getAttribute("featuredGame");
%>
<div class="section-title">
    Featured Game
</div>
<!-- Hero Banner -->

<div class="hero-banner"

     onclick="window.location='game-details?id=<%= featuredGame.getId() %>'">

    <img src="assets/images/banners/<%= featuredGame.getImageUrl().replace(".jpg", "-banner.jpg") %>">

    <div class="hero-overlay">

        <div class="hero-title">
            <%= featuredGame.getTitle() %>
        </div>

        <div class="hero-description">
            <%= featuredGame.getDescription() %>
        </div>

        <div class="hero-price">
            ₹<%= featuredGame.getPrice() %>
        </div>

        <form action="add-to-cart"
      method="post"
      onclick="event.stopPropagation();">

            <input type="hidden"
                   name="gameId"
                   value="<%= featuredGame.getId() %>">

            <button class="hero-btn">
                Add To Cart
            </button>

        </form>

    </div>

</div>
        <!-- Games Section -->

        <div class="section-title">
            Discover Games
        </div>

        <%
List<Game> games =
    (List<Game>) request.getAttribute("gamesList");
%>

<div class="games-grid">

        <%
            if (games != null) {

                for (Game game : games) {
        %>
		
            <div class="game-card"

     onclick="window.location='game-details?id=<%= game.getId() %>'"

     data-title="<%= game.getTitle() %>"
     data-category="<%= game.getCategory() %>">

                <img class="game-image"
                     src="assets/images/games/<%= game.getImageUrl() %>"
                     alt="Game Image">

                <div class="game-info">

                    <div class="game-title">
                        <%= game.getTitle() %>
                    </div>

                    <div class="game-category">
                        <%= game.getCategory() %>
                    </div>

                    <div class="game-price">
                        ₹<%= game.getPrice() %>
                    </div>

                    <%
boolean alreadyInCart = false;

List<com.gamestore.model.Cart> cartGames =
    (List<com.gamestore.model.Cart>)
    session.getAttribute("cartGames");

if (cartGames != null) {

    for (com.gamestore.model.Cart c : cartGames) {

        if (c.getGameId() == game.getId()) {

            alreadyInCart = true;
            break;
        }
    }
}
%>

<%
if (alreadyInCart) {
%>

<button class="buy-btn"
        style="background:#444; cursor:not-allowed;"
        disabled>

    Already In Cart

</button>

<%
} else {
%>

<form action="add-to-cart"
      method="post"
      onclick="event.stopPropagation();">

    <input type="hidden"
           name="gameId"
           value="<%= game.getId() %>">

    <button class="buy-btn">

        Add To Cart

    </button>

</form>

<%
}
%>

                </div>

            </div>
            

        <%
                }
            }
        %>

        </div>

    </div>

</div>
<script>

const searchInput =
    document.getElementById("searchInput");

const categoryFilter =
    document.getElementById("categoryFilter");

const gameCards =
    document.querySelectorAll(".game-card");

function filterGames() {

    const searchText =
        searchInput.value.toLowerCase();

    const selectedCategory =
        categoryFilter.value.toLowerCase();

    gameCards.forEach(card => {

        const title =
            card.dataset.title.toLowerCase();

        const category =
            card.dataset.category.toLowerCase();

        const matchesSearch =
            title.includes(searchText);

        const matchesCategory =
            selectedCategory === "all" ||
            category === selectedCategory;

        if (matchesSearch &&
            matchesCategory) {

            card.style.display = "block";

        } else {

            card.style.display = "none";
        }
    });
}

searchInput.addEventListener(
    "keyup",
    filterGames
);

categoryFilter.addEventListener(
    "change",
    filterGames
);

</script>
</body>
</html>	