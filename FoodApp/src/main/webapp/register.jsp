<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Register</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Register</h1>
    <% String error = request.getParameter("error"); %>
    <% if (error != null) { %>
        <p class="error-message">Registration failed. Please try again.</p>
    <% } %>
    <form action="register" method="post">
        <label for="username">Username:</label>
        <input type="text" id="username" name="username" required><br/>
        <label for="password">Password:</label>
        <input type="password" id="password" name="password" required><br/>
        <label for="email">Email:</label>
        <input type="email" id="email" name="email" required><br/>
        <button type="submit">Register</button>
    </form>
    <p class="text-center">Already have an account? <a href="login.jsp">Login here</a></p>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>