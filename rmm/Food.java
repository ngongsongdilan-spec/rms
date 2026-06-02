import java.io.*;
import java.util.*;

public class Food extends menu {

    private String foodType;
    private int portionSize;
    private boolean isSpicy;

    public Food() {
        super();
        this.foodType = "General";
        this.portionSize = 1;
    }

    public Food(String name, double price, String description, String foodType) {
        super(name, price, description);
        this.foodType = foodType;
        this.portionSize = 1;
        this.isSpicy = false;
    }

    public String getFoodType() {
        return foodType;
    }

    public void setFoodType(String foodType) {
        this.foodType = foodType;
    }

    public int getPortionSize() {
        return portionSize;
    }

    public void setPortionSize(int portionSize) {
        if (portionSize < 1) {
            throw new IllegalArgumentException("Portion size must be at least 1");
        }
        this.portionSize = portionSize;
    }

    public boolean isSpicy() {
        return isSpicy;
    }

    public void setSpicy(boolean spicy) {
        isSpicy = spicy;
    }

    @Override
    public String getCategory() {
        return "FOOD";
    }

    public void order() {
        try {
            if (!isAvailable()) {
                throw new IllegalStateException("Food item '" + name + "' is not available");
            }
            System.out.println("[Food] Ordering: " + name + " (" + foodType + ") - $" + String.format("%.2f", price));
        } catch (Exception e) {
            System.out.println("[Food] Error ordering: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Food{id='" + menuID + "', name='" + name + "', type='" + foodType + "', price=$" + String.format("%.2f", price) + "}";
    }
}
