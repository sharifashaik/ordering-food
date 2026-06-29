package com.foodhub.model;

public class Restaurant {
    private Integer restaurantId;
    private String restaurantName;
    private Integer ownerId;
    private String cuisineType;
    private String description;
    private String address;
    private String city;
    private String pincode;
    private String phone;
    private String email;
    private Double rating;
    private Integer totalRatings;
    private String imageUrl;
    private Boolean isActive;
    private Boolean isApproved;

    // Constructors
    public Restaurant() {}

    public Restaurant(String restaurantName, String cuisineType, String address, String city) {
        this.restaurantName = restaurantName;
        this.cuisineType = cuisineType;
        this.address = address;
        this.city = city;
        this.isActive = true;
        this.isApproved = false;
        this.rating = 0.0;
        this.totalRatings = 0;
    }

    // Getters and Setters
    public Integer getRestaurantId() { return restaurantId; }
    public void setRestaurantId(Integer restaurantId) { this.restaurantId = restaurantId; }
    public String getRestaurantName() { return restaurantName; }
    public void setRestaurantName(String restaurantName) { this.restaurantName = restaurantName; }
    public Integer getOwnerId() { return ownerId; }
    public void setOwnerId(Integer ownerId) { this.ownerId = ownerId; }
    public String getCuisineType() { return cuisineType; }
    public void setCuisineType(String cuisineType) { this.cuisineType = cuisineType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getPincode() { return pincode; }
    public void setPincode(String pincode) { this.pincode = pincode; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }
    public Integer getTotalRatings() { return totalRatings; }
    public void setTotalRatings(Integer totalRatings) { this.totalRatings = totalRatings; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }
    public Boolean getIsApproved() { return isApproved; }
    public void setIsApproved(Boolean isApproved) { this.isApproved = isApproved; }
}