<%@ page contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8"%>

<%@ page import="com.gamestore.model.Game" %>

<%
Game game =
    (Game) request.getAttribute("game");

String baseImage =
    game.getImageUrl().replace(".jpg", "");
%>

<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>
    <%= game.getTitle() %>
</title>

<link rel="stylesheet"
      href="assets/css/style.css">

</head>

<body>

<div class="details-page">

    <a href="games"
       class="back-btn">

        &#8592; Back To Store

    </a>

    <div class="details-layout">

        <!-- LEFT SIDE -->

        <div class="details-left">

            <!-- SLIDESHOW -->

            <div class="slideshow-container">

                <img
                    id="slideImage"
                    src="assets/images/screenshots/<%= baseImage %>-1.jpg"
                    class="slide-image"
                >

            </div>

            <!-- THUMBNAILS -->

            <div class="thumbnail-row">

                <img
                    src="assets/images/screenshots/<%= baseImage %>-1.jpg"
                    class="thumb active-thumb"
                    onclick="changeSlide(this)"
                >

                <img
                    src="assets/images/screenshots/<%= baseImage %>-2.jpg"
                    class="thumb"
                    onclick="changeSlide(this)"
                >

                <img
                    src="assets/images/screenshots/<%= baseImage %>-3.jpg"
                    class="thumb"
                    onclick="changeSlide(this)"
                >
                
                <img
    src="assets/images/screenshots/<%= baseImage %>-4.jpg"
    class="thumb"
    onclick="changeSlide(this)"
>

<img
    src="assets/images/screenshots/<%= baseImage %>-5.jpg"
    class="thumb"
    onclick="changeSlide(this)"
>

            </div>

            <!-- DESCRIPTION -->

            <div class="details-description-box">

                <h2>

                    About The Game

                </h2>

                <p>

                    <%= game.getDescription() %>

                </p>

            </div>

        </div>

        <!-- RIGHT SIDE -->

        <div class="details-right">

            <img
                src="assets/images/games/<%= game.getImageUrl() %>"
                class="details-poster"
            >

            <div class="details-genre">

                <%= game.getCategory() %>

            </div>

            <div class="details-price">

                ₹<%= game.getPrice() %>

            </div>

            <!-- BUY NOW -->

            <form action="buy-now"
      method="post">

                <input
                    type="hidden"
                    name="gameId"
                    value="<%= game.getId() %>"
                >

                <button class="buy-now-btn">

                    Buy Now

                </button>

            </form>

            <!-- ADD TO CART -->

            <form action="add-to-cart"
                  method="post">

                <input
                    type="hidden"
                    name="gameId"
                    value="<%= game.getId() %>"
                >

                <button class="cart-btn">

                    Add To Cart

                </button>

            </form>

        </div>

    </div>

</div>

<script>

function changeSlide(element){

    document.getElementById(
        "slideImage"
    ).src = element.src;

    document
        .querySelectorAll(".thumb")
        .forEach(t => {

            t.classList.remove(
                "active-thumb"
            );
        });

    element.classList.add(
        "active-thumb"
    );
}

</script>

</body>
</html>