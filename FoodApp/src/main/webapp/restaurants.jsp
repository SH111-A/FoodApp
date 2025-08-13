<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.foodapp.model.Restaurant" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Restaurants</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Available Restaurants</h1>
    <ul> <%-- This UL will now be a grid due to CSS --%>
        <% List<Restaurant> restaurants = (List<Restaurant>) request.getAttribute("restaurants"); %>
        <% if (restaurants != null && !restaurants.isEmpty()) { %>
            <% for (Restaurant r : restaurants) { %>
                <li>
                    <a href="menu?restaurantId=<%= r.getId() %>">
                        <img src="<%= r.getImageUrl() %>" alt="<%= r.getName() %>" class="restaurant-image">
                        <h3><%= r.getName() %></h3>
                        <p><%= r.getAddress() %></p>
                    </a>
                </li>
            <% } %>
        <% } else { %>
            <p class="text-center">No restaurants found.</p>
        <% } %>
    </ul>

    <div class="back-links">
        <p><a href="index.jsp">Back to Home</a></p>
    </div>
    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>