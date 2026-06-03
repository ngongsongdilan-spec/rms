package com.rms.model;

import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "item_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String menuID = "ITEM-" + System.currentTimeMillis();
    private String name;
    private double price;
    private String description;
    private boolean available = true;
    @Column(length = 1000)
    private String imageUrl;
    private String cuisine;
    private boolean prePrepared;

    public Menu() {}

    public Menu(String name, double price, String description) {
        this.name = name;
        setPrice(price);
        this.description = description;
    }

    public Long getId() { return id; }
    public String getMenuID() { return menuID; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }
    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price < 0) throw new IllegalArgumentException("Price cannot be negative");
        this.price = price;
    }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }
    public boolean isPrePrepared() { return prePrepared; }
    public void setPrePrepared(boolean prePrepared) { this.prePrepared = prePrepared; }

    public abstract String getCategory();

    public void addItem(String name, double price, String description) {
        try {
            this.name = name; setPrice(price); this.description = description; this.available = true;
        } catch (Exception e) { System.out.println("[Menu] Error: " + e.getMessage()); }
    }

    @Override
    public String toString() {
        return getCategory() + "{id='" + menuID + "', name='" + name + "', price=$" + String.format("%.2f", price) + "}";
    }
}
