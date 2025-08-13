<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.foodapp.model.FoodItem" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    <link rel="stylesheet" type="text/css" href="css/style.css">
</head>
<body>
    <%@ include file="/WEB-INF/jspf/header.jspf" %>

    <h1>Your Shopping Cart</h1>
    <% List<FoodItem> cart = (List<FoodItem>) session.getAttribute("cart"); %>

    <% if (cart != null && !cart.isEmpty()) { %>
        <table>
            <thead>
                <tr>
                    <th>Item Name</th>
                    <th>Price</th>
                    <th>Quantity</th>
                    <th>Subtotal</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <% double total = 0; %>
                <% for (FoodItem item : cart) { %>
                    <tr>
                        <td><%= item.getName() %></td>
                        <td>$<%= String.format("%.2f", item.getPrice()) %></td>
                        <td>
                            <form action="cart" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="updateQuantity">
                                <input type="hidden" name="foodItemId" value="<%= item.getId() %>">
                                <input type="number" name="newQuantity" value="<%= item.getQuantity() %>" min="0" style="width: 50px;">
                                <button type="submit">Update</button>
                            </form>
                        </td>
                        <td>$<%= String.format("%.2f", item.getPrice() * item.getQuantity()) %></td>
                        <td>
                            <form action="cart" method="post" style="display:inline;">
                                <input type="hidden" name="action" value="removeItem">
                                <input type="hidden" name="foodItemId" value="<%= item.getId() %>">
                                <button type="submit">Remove</button>
                            </form>
                        </td>
                    </tr>
                    <% total += item.getPrice() * item.getQuantity(); %>
                <% } %>
            </tbody>
            <tfoot>
                <tr>
                    <td colspan="3" style="text-align: right;"><strong>Total:</strong></td>
                    <td colspan="2"><strong>$<%= String.format("%.2f", total) %></strong></td>
                </tr>
            </tfoot>
        </table>
        <br>
        <form action="checkout" method="post" style="max-width: 100%; box-shadow: none; padding: 0;">
            <button type="submit">Proceed to Checkout</button>
        </form>
    <% } else { %>
        <p class="text-center">Your cart is empty. <a href="restaurants">Start shopping!</a></p>
    <% } %>
    <div class="back-links">
        <p><a href="restaurants">Back to Restaurants</a></p>
    </div>

    <%@ include file="/WEB-INF/jspf/footer.jspf" %>
</body>
</html>