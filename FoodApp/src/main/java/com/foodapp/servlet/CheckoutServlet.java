package com.foodapp.servlet;

import com.foodapp.dao.OrderDAO;
import com.foodapp.dao.OrderItemDAO;
import com.foodapp.model.Order;
import com.foodapp.model.OrderItem;
import com.foodapp.model.User;
import com.foodapp.model.FoodItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp"); 
            return;
        }

        List<FoodItem> cart = (List<FoodItem>) session.getAttribute("cart");

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart.jsp"); 
            return;
        }

        double totalAmount = 0.0;
        for (FoodItem item : cart) {
            totalAmount += item.getPrice() * item.getQuantity(); 
        }

        Order newOrder = new Order();
        newOrder.setUserId(user.getId());
        newOrder.setTotalAmount(totalAmount);
        newOrder.setStatus("pending");

        int orderId = orderDAO.createOrder(newOrder);

        if (orderId != -1) {
            for (FoodItem item : cart) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrderId(orderId);
                orderItem.setFoodItemId(item.getId());
                orderItem.setQuantity(item.getQuantity()); 
                orderItem.setPrice(item.getPrice());
                orderItemDAO.addOrderItem(orderItem);
            }

            session.removeAttribute("cart");
            
            response.sendRedirect("orderconfirmation.jsp");

        } else {
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Order creation failed.");
        }
    }
}