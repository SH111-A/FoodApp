package com.foodapp.model;

public class FoodItem {
    private int id;
    private String name;
    private String description;
    private double price;
    private int restaurantId;
    private int quantity; // Added for cart management

    public FoodItem() {}

    // Constructor for fetching from DB (default quantity to 1 for cart use later)
    public FoodItem(int id, String name, String description, double price, int restaurantId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.restaurantId = restaurantId;
        this.quantity = 1; // Default quantity, will be set explicitly when added to cart
    }

    // Constructor including quantity (useful if you ever fetch cart-like data directly)
    public FoodItem(int id, String name, String description, double price, int restaurantId, int quantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.price = price;
        this.restaurantId = restaurantId;
        this.quantity = quantity;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }
    public int getRestaurantId() { return restaurantId; }
    public void setRestaurantId(int restaurantId) { this.restaurantId = restaurantId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
}