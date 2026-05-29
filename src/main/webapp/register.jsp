<%@ page isELIgnored="false" %>

<!DOCTYPE html>
<html>
<head>

<title>Register</title>

<link rel="stylesheet"
href="${pageContext.request.contextPath}/css/style.css">

</head>

<body>

<div class="form-container">

    <h2>Create Account</h2>

    <h3 class="msg">${msg}</h3>

    <form action="registerUser" method="post">

        <input type="text"
               name="name"
               placeholder="Enter Name"
               required><br><br>

        <input type="text"
               name="email"
               placeholder="Enter Email"
               required>
<br><br>
        <input type="password"
               name="password"
               placeholder="Enter Password"
               required><br><br>

        <input type="submit"
               value="Register"><br><br>

    </form>

    <br><br>

    <a href="login.jsp">
        Already have account? Login
    </a>

</div>

</body>
</html>