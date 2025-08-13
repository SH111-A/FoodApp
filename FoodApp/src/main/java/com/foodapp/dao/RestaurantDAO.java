package com.foodapp.dao;

import com.foodapp.model.Restaurant;
import com.foodapp.util.DBUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RestaurantDAO {
    public List<Restaurant> getAllRestaurants() {
        List<Restaurant> restaurants = new ArrayList<>();
        // UPDATED SQL query to select image_url
        String sql = "SELECT id, name, address, image_url FROM restaurants"; 
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Restaurant restaurant = new Restaurant(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("address"),
                    rs.getString("image_url") // Fetch image_url
                );
                restaurants.add(restaurant);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return restaurants;
    }
}