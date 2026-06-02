package com.rms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class MenuItemRequest {
    @NotBlank(message = "Name required")
    private String name;
    @NotNull(message = "Price required") @Positive(message = "Price must be positive")
    private Double price;
    @NotBlank(message = "Category required")
    private String category;
    private Boolean available = true;
    private String imageUrl;
    private String cuisine;
    private Boolean prePrepared = false;

    public MenuItemRequest() {}
    public MenuItemRequest(String name, Double price, String category, Boolean available) { this.name = name; this.price = price; this.category = category; this.available = available; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; } public void setPrice(Double price) { this.price = price; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public Boolean getAvailable() { return available; } public void setAvailable(Boolean available) { this.available = available; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCuisine() { return cuisine; } public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public Boolean getPrePrepared() { return prePrepared; } public void setPrePrepared(Boolean prePrepared) { this.prePrepared = prePrepared; }
}
