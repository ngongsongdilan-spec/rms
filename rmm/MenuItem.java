import java.io.*;
import java.util.*;

public class MenuItem {

    private String itemId;
    private String name;
    private double price;
    private String category;
    private static int idCounter = 1;

    public MenuItem() {
        this.itemId = "MI-" + idCounter++;
    }

    public MenuItem(String name, double price, String category) {
        this();
        this.name = name;
        setPrice(price);
        this.category = category;
    }

    public String getItemId() {
        return itemId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void displayInfo() {
        System.out.println("[MenuItem] " + itemId + " - " + name + " | " + category + " | $" + String.format("%.2f", price));
    }

    @Override
    public String toString() {
        return "MenuItem{id='" + itemId + "', name='" + name + "', category='" + category + "', price=$" + String.format("%.2f", price) + "}";
    }
}
