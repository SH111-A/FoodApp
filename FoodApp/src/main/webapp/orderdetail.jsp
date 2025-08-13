<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.foodapp.model.Order" %>
<%@ page import="com.foodapp.model.OrderItem" %>
<%@ page import="com.foodapp.dao.FoodItemDAO" %>
<%@ page import="com.foodapp.model.FoodItem" %>
<%@ page import="java.util.List" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Order Details</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Order Details</h1>
    <%
        Order order = (Order) request.getAttribute("order");
        List<OrderItem> orderItems = (List<OrderItem>) request.getAttribute("orderItems");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
        FoodItemDAO foodItemDAO = new FoodItemDAO();
    %>

    <% if (order != null) { %>
        <p><strong>Order ID:</strong> <%= order.getId() %></p>
        <p><strong>Order Date:</strong> <%= sdf.format(order.getOrderDate()) %></p>
        <p><strong>Total Amount:</strong> $<%= String.format("%.2f", order.getTotalAmount()) %></p>
        <p><strong>Status:</strong> <%= order.getStatus() %></p>

        <h2>Items in this Order:</h2>
        <% if (orderItems != null && !orderItems.isEmpty()) { %>
            <table>
                <thead>
                    <tr>
                        <th>Item Name</th>
                        <th>Description</th>
                        <th>Quantity</th>
                        <th>Price (per item)</th>
                        <th>Subtotal</th>
                    </tr>
                </thead>
                <tbody>
                    <% for (OrderItem oi : orderItems) {
                        FoodItem itemDetails = foodItemDAO.getFoodItemById(oi.getFoodItemId());
                    %>
                        <tr>
                            <td><%= itemDetails != null ? itemDetails.getName() : "Unknown Item" %></td>
                            <td><%= itemDetails != null ? itemDetails.getDescription() : "" %></td>
                            <td><%= oi.getQuantity() %></td>
                            <td>$<%= String.format("%.2f", oi.getPrice()) %></td>
                            <td>$<%= String.format("%.2f", oi.getQuantity() * oi.getPrice()) %></td>
                        </tr>
                    <% } %>
                </tbody>
            </table>
        <% } else { %>
            <p>No items found for this order.</p>
        <% } %>
    <% } else { %>
        <p>Order not found.</p>
    <% } %>

    <p><a href="orderHistory">Back to Order History</a></p>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
