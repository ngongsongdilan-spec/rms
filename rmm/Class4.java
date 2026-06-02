import java.io.*;
import java.util.*;

public class Class4 extends Inventory {

    private String category;

    public Class4() {
        super();
        this.category = "Supplies";
    }

    public Class4(String category) {
        super();
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void addSupply(String name, int quantity, double price) {
        try {
            addItem(name, quantity, price);
            System.out.println("[Class4] Supply added to " + category);
        } catch (Exception e) {
            System.out.println("[Class4] Error: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "SupplyInventory{category='" + category + "', items=" + getStockItems().size() + "}";
    }
}
