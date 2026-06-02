package com.rms.model;

import jakarta.persistence.*;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "inventories")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "inv_type")
public class Inventory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int date = 20260519;
    private String category = "General";

    @ElementCollection
    @CollectionTable(name = "inventory_stock", joinColumns = @JoinColumn(name = "inventory_id"))
    @MapKeyColumn(name = "item_name")
    @Column(name = "quantity")
    protected Map<String, Integer> stockItems = new HashMap<>();

    @ElementCollection
    @CollectionTable(name = "inventory_prices", joinColumns = @JoinColumn(name = "inventory_id"))
    @MapKeyColumn(name = "item_name")
    @Column(name = "price")
    protected Map<String, Double> stockPrices = new HashMap<>();

    public Inventory() {}
    public Inventory(String category) { this.category = category; }

    public Long getId() { return id; }
    public int getDate() { return date; }
    public void setDate(int date) { this.date = date; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Map<String, Integer> getStockItems() { return Collections.unmodifiableMap(stockItems); }

    public void addItem(String itemName, int quantity, double price) {
        try {
            if (itemName == null || quantity < 0 || price < 0) throw new IllegalArgumentException("Invalid data");
            stockItems.put(itemName, quantity);
            stockPrices.put(itemName, price);
        } catch (Exception e) { System.out.println("[Inventory] Error: " + e.getMessage()); }
    }

    public void removeItem(String itemName) {
        stockItems.remove(itemName); stockPrices.remove(itemName);
    }

    public void updateQuantity(String itemName, int quantity) {
        if (stockItems.containsKey(itemName)) stockItems.put(itemName, quantity);
    }

    public int getQuantity(String itemName) { return stockItems.getOrDefault(itemName, 0); }
    public double getPrice(String itemName) { return stockPrices.getOrDefault(itemName, 0.0); }

    public void displayInventory() {
        System.out.println("=== Inventory (" + category + ") ===");
        stockItems.forEach((k, v) -> System.out.println("  " + k + " - Qty: " + v + ", Price: $" + String.format("%.2f", stockPrices.getOrDefault(k, 0.0))));
    }

    public void checkLowStock(int threshold) {
        stockItems.forEach((k, v) -> { if (v < threshold) System.out.println("  WARNING: " + k + " - Only " + v + " left"); });
    }
}
