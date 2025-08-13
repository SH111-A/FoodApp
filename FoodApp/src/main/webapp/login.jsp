<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Login</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Login</h1>
    <% String error = request.getParameter("error"); %>
    <% if (error != null) { %>
        <p class="error-message">Invalid username or password.</p>
    <% } %>
    <form action="login" method="post">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required><br/>
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required><br/>
        <button type="submit">Login</button>
    </form>
    <p class="text-center">Don't have an account? <a href="register.jsp">Register here</a></p>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
