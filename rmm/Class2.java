import java.io.*;
import java.util.*;

public class Class2 extends Inventory {

    private String category;

    public Class2() {
        super();
        this.category = "Food Ingredients";
    }

    public Class2(String category) {
        super();
        this.category = category;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void addFoodIngredient(String name, int quantity, double price) {
        try {
            addItem(name, quantity, price);
            System.out.println("[Class2] Food ingredient added to " + category);
        } catch (Exception e) {
            System.out.println("[Class2] Error: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "FoodInventory{category='" + category + "', items=" + getStockItems().size() + "}";
    }
}
