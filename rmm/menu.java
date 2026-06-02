import java.io.*;
import java.util.*;

public abstract class menu {

    protected String menuID;
    protected String name;
    protected double price;
    protected String description;
    protected boolean available;
    private static int idCounter = 1;

    public menu() {
        this.menuID = "ITEM-" + idCounter++;
        this.available = true;
    }

    public menu(String name, double price, String description) {
        this();
        this.name = name;
        setPrice(price);
        this.description = description;
    }

    public String getMenuID() {
        return menuID;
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public abstract String getCategory();

    public void addItem(String name, double price, String description) {
        try {
            this.name = name;
            setPrice(price);
            this.description = description;
            this.available = true;
            System.out.println("[Menu] Item added: " + name + " ($" + String.format("%.2f", price) + ")");
        } catch (Exception e) {
            System.out.println("[Menu] Error adding item: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return getCategory() + "{id='" + menuID + "', name='" + name + "', price=$" + String.format("%.2f", price) + ", available=" + available + "}";
    }
}
