package com.foodapp.servlet;

import com.foodapp.dao.OrderDAO;
import com.foodapp.dao.OrderItemDAO;
import com.foodapp.model.Order;
import com.foodapp.model.OrderItem;
import com.foodapp.model.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/orderDetail")
public class OrderDetailServlet extends HttpServlet {
    private OrderDAO orderDAO = new OrderDAO();
    private OrderItemDAO orderItemDAO = new OrderItemDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null) {
            response.sendRedirect("login.jsp"); 
            return;
        }

        String orderIdParam = request.getParameter("orderId");

        if (orderIdParam != null && !orderIdParam.isEmpty()) {
            try {
                int orderId = Integer.parseInt(orderIdParam);
                
                Order order = null;
                List<Order> userOrders = orderDAO.getOrdersByUserId(user.getId());
                for (Order o : userOrders) {
                    if (o.getId() == orderId) {
                        order = o;
                        break;
                    }
                }

                if (order != null && order.getUserId() == user.getId()) { 
                    List<OrderItem> orderItems = orderItemDAO.getOrderItemsByOrderId(orderId);
                    
                    request.setAttribute("order", order);
                    request.setAttribute("orderItems", orderItems);
                    
                    request.getRequestDispatcher("orderdetail.jsp").forward(request, response);
                } else {
                    response.sendError(HttpServletResponse.SC_NOT_FOUND, "Order not found or unauthorized access.");
                }

            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid order ID.");
            }
        } else {
            response.sendRedirect("orderHistory"); 
        }
    }
}
