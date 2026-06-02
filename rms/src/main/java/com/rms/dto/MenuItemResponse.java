package com.rms.dto;

public class MenuItemResponse {
    private Long id;
    private String menuID;
    private String name;
    private Double price;
    private String description;
    private String category;
    private Boolean available;
    private String imageUrl;
    private String cuisine;
    private Boolean prePrepared;

    public MenuItemResponse() {}
    public MenuItemResponse(Long id, String menuID, String name, Double price, String description, String category, Boolean available, String imageUrl, String cuisine, Boolean prePrepared) {
        this.id = id; this.menuID = menuID; this.name = name; this.price = price; this.description = description;
        this.category = category; this.available = available; this.imageUrl = imageUrl;
        this.cuisine = cuisine; this.prePrepared = prePrepared;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getMenuID() { return menuID; } public void setMenuID(String menuID) { this.menuID = menuID; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public Double getPrice() { return price; } public void setPrice(Double price) { this.price = price; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getCategory() { return category; } public void setCategory(String category) { this.category = category; }
    public Boolean getAvailable() { return available; } public void setAvailable(Boolean available) { this.available = available; }
    public String getImageUrl() { return imageUrl; } public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCuisine() { return cuisine; } public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public Boolean getPrePrepared() { return prePrepared; } public void setPrePrepared(Boolean prePrepared) { this.prePrepared = prePrepared; }
}
