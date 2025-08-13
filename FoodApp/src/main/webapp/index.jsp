<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>FoodApp Home</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Welcome to FoodApp!</h1>
    <p class="text-center">Explore restaurants, order your favorite food, and track your orders.</p>
    
    <div class="back-links">
        <p><a href="restaurants">Start Ordering Now!</a></p>
    </div>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
