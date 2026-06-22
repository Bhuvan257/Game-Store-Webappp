<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Register</title>

<link rel="stylesheet"
      href="assets/css/style.css">

</head>

<body>

<div class="auth-page">

    <div class="auth-box">

        <img
            src="assets/images/icons/logo.png"
            class="auth-logo"
        >

        <div class="auth-title">

            CREATE YOUR GAMESTORE ACCOUNT

        </div>

        <form
            action="register"
            method="post"
            class="auth-form"
        >

            <input
                type="text"
                name="name"
                placeholder="Full Name"
                class="auth-input"
            >

            <input
                type="email"
                name="email"
                placeholder="Email Address"
                class="auth-input"
            >

            <input
                type="password"
                name="password"
                placeholder="Password"
                class="auth-input"
            >

            <button class="auth-btn">

                REGISTER NOW

            </button>

        </form>

        <div class="auth-link">

            Already have an account?

            <a href="login.jsp">

                Login

            </a>

        </div>

    </div>

</div>

</body>
</html>