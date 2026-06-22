<!DOCTYPE html>
<html>
<head>

<meta charset="UTF-8">

<title>Login</title>

<link rel="stylesheet"
      href="assets/css/style.css">

</head>

<body>

<%
String error =
    request.getParameter("error");
%>

<div class="auth-page">

    <div class="auth-box">

        <img
            src="assets/images/icons/logo.png"
            class="auth-logo"
        >

        <div class="auth-title">

            SIGN IN TO GAMESTORE

        </div>
		
		<%
if ("invalid".equals(error)) {
%>

<div class="login-error">

    Invalid email or password

</div>

<%
}
%>

        <form
            action="login"
            method="post"
            class="auth-form"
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

                LOG IN NOW

            </button>

        </form>

        <div class="auth-link">

            Don't have an account?

            <a href="register.jsp">

                Register

            </a>

        </div>

    </div>

</div>

</body>
</html>