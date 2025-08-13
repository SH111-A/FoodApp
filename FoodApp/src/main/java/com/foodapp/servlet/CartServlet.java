package com.foodapp.servlet;

import com.foodapp.model.FoodItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;
import java.util.Iterator; 

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("cart.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        List<FoodItem> cart = (List<FoodItem>) session.getAttribute("cart");

        if (cart == null) {
            response.sendRedirect("cart.jsp"); 
            return;
        }

        String action = request.getParameter("action");
        String foodItemIdParam = request.getParameter("foodItemId");

        if (foodItemIdParam == null || foodItemIdParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing food item ID for cart action.");
            return;
        }

        try {
            int foodItemId = Integer.parseInt(foodItemIdParam);

            if ("updateQuantity".equals(action)) {
                String newQuantityParam = request.getParameter("newQuantity");
                if (newQuantityParam == null || newQuantityParam.isEmpty()) {
                    response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing new quantity.");
                    return;
                }
                int newQuantity = Integer.parseInt(newQuantityParam);

                if (newQuantity <= 0) {
                    removeItemFromCart(cart, foodItemId);
                } else {
                    for (FoodItem item : cart) {
                        if (item.getId() == foodItemId) {
                            item.setQuantity(newQuantity);
                            break;
                        }
                    }
                }
            } else if ("removeItem".equals(action)) {
                removeItemFromCart(cart, foodItemId);
            }

            response.sendRedirect("cart.jsp");

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format.");
        }
    }

    private void removeItemFromCart(List<FoodItem> cart, int foodItemId) {
        Iterator<FoodItem> iterator = cart.iterator();
        while (iterator.hasNext()) {
            FoodItem item = iterator.next();
            if (item.getId() == foodItemId) {
                iterator.remove();
                break;
            }
        }
    }
}