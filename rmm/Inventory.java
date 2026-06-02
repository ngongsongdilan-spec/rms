import java.io.*;
import java.util.*;

public class Inventory {

    protected int date;
    protected Map<String, Integer> stockItems;
    protected Map<String, Double> stockPrices;

    public Inventory() {
        this.date = 20260519;
        this.stockItems = new HashMap<>();
        this.stockPrices = new HashMap<>();
    }

    public int getDate() {
        return date;
    }

    public void setDate(int date) {
        this.date = date;
    }

    public Map<String, Integer> getStockItems() {
        return Collections.unmodifiableMap(stockItems);
    }

    public void addItem(String itemName, int quantity, double price) {
        try {
            if (itemName == null || itemName.trim().isEmpty()) {
                throw new IllegalArgumentException("Item name cannot be empty");
            }
            if (quantity < 0) {
                throw new IllegalArgumentException("Quantity cannot be negative");
            }
            if (price < 0) {
                throw new IllegalArgumentException("Price cannot be negative");
            }
            stockItems.put(itemName, quantity);
            stockPrices.put(itemName, price);
            System.out.println("[Inventory] Added: " + itemName + " (Qty: " + quantity + ", Price: $" + String.format("%.2f", price) + ")");
        } catch (Exception e) {
            System.out.println("[Inventory] Error adding item: " + e.getMessage());
        }
    }

    public void removeItem(String itemName) {
        try {
            if (stockItems.remove(itemName) != null) {
                stockPrices.remove(itemName);
                System.out.println("[Inventory] Removed: " + itemName);
            } else {
                System.out.println("[Inventory] Item not found: " + itemName);
            }
        } catch (Exception e) {
            System.out.println("[Inventory] Error removing item: " + e.getMessage());
        }
    }

    public void updateQuantity(String itemName, int quantity) {
        try {
            if (!stockItems.containsKey(itemName)) {
                throw new IllegalArgumentException("Item not in inventory: " + itemName);
            }
            stockItems.put(itemName, quantity);
            System.out.println("[Inventory] Updated " + itemName + " quantity to " + quantity);
        } catch (Exception e) {
            System.out.println("[Inventory] Error updating quantity: " + e.getMessage());
        }
    }

    public int getQuantity(String itemName) {
        return stockItems.getOrDefault(itemName, 0);
    }

    public double getPrice(String itemName) {
        return stockPrices.getOrDefault(itemName, 0.0);
    }

    public void displayInventory() {
        System.out.println("=== Inventory (Date: " + date + ") ===");
        if (stockItems.isEmpty()) {
            System.out.println("  No items in inventory");
        }
        for (Map.Entry<String, Integer> entry : stockItems.entrySet()) {
            String name = entry.getKey();
            int qty = entry.getValue();
            double price = stockPrices.getOrDefault(name, 0.0);
            System.out.println("  " + name + " - Qty: " + qty + ", Price: $" + String.format("%.2f", price));
        }
        System.out.println("====================================");
    }

    public void checkLowStock(int threshold) {
        System.out.println("[Inventory] Items below threshold (" + threshold + "):");
        boolean found = false;
        for (Map.Entry<String, Integer> entry : stockItems.entrySet()) {
            if (entry.getValue() < threshold) {
                System.out.println("  WARNING: " + entry.getKey() + " - Only " + entry.getValue() + " left");
                found = true;
            }
        }
        if (!found) {
            System.out.println("  All items are above threshold");
        }
    }

    @Override
    public String toString() {
        return "Inventory{date=" + date + ", items=" + stockItems.size() + "}";
    }
}
