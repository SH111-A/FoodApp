<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.foodapp.model.Order" %>
<%@ page import="com.foodapp.model.User" %>
<%@ page import="java.text.SimpleDateFormat" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Order History</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Your Order History</h1>
    <%
        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login.jsp"); // Redirect if not logged in
            return;
        }
        List<Order> orders = (List<Order>) request.getAttribute("orders");
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm");
    %>

    <% if (orders != null && !orders.isEmpty()) { %>
        <table>
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Order Date</th>
                    <th>Total Amount</th>
                    <th>Status</th>
                    <th>Details</th>
                </tr>
            </thead>
            <tbody>
                <% for (Order order : orders) { %>
                    <tr>
                        <td><%= order.getId() %></td>
                        <td><%= sdf.format(order.getOrderDate()) %></td>
                        <td>$<%= String.format("%.2f", order.getTotalAmount()) %></td>
                        <td><%= order.getStatus() %></td>
                        <td><a href="orderDetail?orderId=<%= order.getId() %>">View Details</a></td>
                    </tr>
                <% } %>
            </tbody>
        </table>
    <% } else { %>
        <p class="text-center">You have no past orders.</p>
    <% } %>

    <div class="back-links">
        <p><a href="index.jsp">Back to Home</a></p>
    </div>
    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>
