<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>

<head>

<title>Login</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="form-container">

    <h2>Login</h2>

    <h3 class="msg">${msg}</h3>

    <form action="loginUser" method="post">

        <input type="text"
               name="email"
               placeholder="Enter Email"
               required><br><br>

        <input type="password"
               name="password"
               placeholder="Enter Password"
               required><br><br>

        <input type="submit"
               value="Login"><br><br>

    </form>

    <br><br>

    <a href="register.jsp">
        Don't have account? Register
    </a>

</div>

</body>
</html>