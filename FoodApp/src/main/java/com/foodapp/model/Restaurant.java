package com.foodapp.model;

public class Restaurant {
    private int id;
    private String name;
    private String address;
    private String imageUrl; // NEW FIELD: Added for restaurant image

    public Restaurant() {}
    public Restaurant(int id, String name, String address, String imageUrl) { // UPDATED Constructor
        this.id = id;
        this.name = name;
        this.address = address;
        this.imageUrl = imageUrl; // Initialize new field
    }

    // Existing getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    // NEW Getters and setters for imageUrl
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
}
