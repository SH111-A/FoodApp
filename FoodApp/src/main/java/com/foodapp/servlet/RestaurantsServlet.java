package com.foodapp.servlet;

import com.foodapp.dao.RestaurantDAO;
import com.foodapp.model.Restaurant;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/restaurants")
public class RestaurantsServlet extends HttpServlet {
    private RestaurantDAO restaurantDAO = new RestaurantDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
        throws ServletException, IOException {
        
        List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();
        
        request.setAttribute("restaurants", restaurants);
        
        request.getRequestDispatcher("restaurants.jsp").forward(request, response);
    }
}