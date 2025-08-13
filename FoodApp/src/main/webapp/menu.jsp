<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.foodapp.model.FoodItem" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Menu</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Menu Items</h1>
    <ul> <%-- This UL will also be a grid --%>
        <% List<FoodItem> menuItems = (List<FoodItem>) request.getAttribute("menuItems"); %>
        <% int currentRestaurantId = (Integer) request.getAttribute("currentRestaurantId"); %>

        <% if (menuItems != null && !menuItems.isEmpty()) { %>
            <% for (FoodItem item : menuItems) { %>
                <li>
                    <%-- You can add a default food item image here if you extend FoodItem model --%>
                    <%-- <img src="https://placehold.co/150x100?text=Food" alt="Food Item" class="fooditem-image"> --%>
                    <strong><%= item.getName() %></strong> - $<%= String.format("%.2f", item.getPrice()) %>
                    <p><%= item.getDescription() %></p>
                    <form action="menu" method="post">
                        <input type="hidden" name="foodItemId" value="<%= item.getId() %>">
                        <input type="hidden" name="restaurantId" value="<%= currentRestaurantId %>">
                        <label for="quantity_<%= item.getId() %>">Quantity:</label>
                        <input type="number" id="quantity_<%= item.getId() %>" name="quantity" value="1" min="1" style="width: 60px;">
                        <button type="submit">Add to Cart</button>
                    </form>
                </li>
            <% } %>
        <% } else { %>
            <p class="text-center">No menu items found.</p>
        <% } %>
    </ul>
    <div class="back-links">
        <p><a href="restaurants">Back to Restaurants</a></p>
        <p><a href="cart">View Cart</a></p>
    </div>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>