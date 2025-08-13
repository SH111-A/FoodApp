package com.foodapp.servlet;

import com.foodapp.dao.FoodItemDAO;
import com.foodapp.model.FoodItem;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

@WebServlet("/menu")
public class MenuServlet extends HttpServlet {
    private FoodItemDAO foodItemDAO = new FoodItemDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String restaurantIdParam = request.getParameter("restaurantId");

        if (restaurantIdParam != null && !restaurantIdParam.isEmpty()) {
            try {
                int restaurantId = Integer.parseInt(restaurantIdParam);
                List<FoodItem> menuItems = foodItemDAO.getMenuByRestaurant(restaurantId);

                request.setAttribute("menuItems", menuItems);
                request.setAttribute("currentRestaurantId", restaurantId); 

                request.getRequestDispatcher("menu.jsp").forward(request, response);
            } catch (NumberFormatException e) {
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid restaurant ID.");
            }
        } else {
            response.sendRedirect("restaurants");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String foodItemIdParam = request.getParameter("foodItemId");
        String quantityParam = request.getParameter("quantity");
        String restaurantIdParam = request.getParameter("restaurantId"); 

        if (foodItemIdParam == null || foodItemIdParam.isEmpty() ||
            quantityParam == null || quantityParam.isEmpty() ||
            restaurantIdParam == null || restaurantIdParam.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing parameters for cart action.");
            return;
        }

        try {
            int foodItemId = Integer.parseInt(foodItemIdParam);
            int quantity = Integer.parseInt(quantityParam);
            int restaurantId = Integer.parseInt(restaurantIdParam);

            HttpSession session = request.getSession();
            List<FoodItem> cart = (List<FoodItem>) session.getAttribute("cart");
            if (cart == null) {
                cart = new ArrayList<>();
                session.setAttribute("cart", cart);
            }

            FoodItem selectedItem = foodItemDAO.getFoodItemById(foodItemId);

            if (selectedItem != null) {
                boolean foundInCart = false;
                for (FoodItem itemInCart : cart) {
                    if (itemInCart.getId() == foodItemId) {
                        itemInCart.setQuantity(itemInCart.getQuantity() + quantity); 
                        foundInCart = true;
                        break;
                    }
                }

                if (!foundInCart) {
                    selectedItem.setQuantity(quantity); 
                    cart.add(selectedItem);
                }
                
                response.sendRedirect("menu?restaurantId=" + restaurantId);

            } else {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Food item not found.");
            }

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid number format.");
        }
    }
}