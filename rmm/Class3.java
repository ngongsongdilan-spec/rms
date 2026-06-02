import java.io.*;
import java.util.*;

public class Class3 extends Inventory {

    private String category;

    public Class3() {
        super();
        this.category = "Beverages";
    }

    public Class3(String category) {
        super();
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void addBeverage(String name, int quantity, double price) {
        try {
            addItem(name, quantity, price);
            System.out.println("[Class3] Beverage added to " + category);
        } catch (Exception e) {
            System.out.println("[Class3] Error: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "BeverageInventory{category='" + category + "', items=" + getStockItems().size() + "}";
    }
}
