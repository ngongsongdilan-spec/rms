import java.io.*;
import java.util.*;

public class Drink extends menu {

    private String drinkType;
    private String sugarLevel;
    private boolean isIced;

    public Drink() {
        super();
        this.drinkType = "General";
        this.sugarLevel = "Normal";
    }

    public Drink(String name, double price, String description, String drinkType) {
        super(name, price, description);
        this.drinkType = drinkType;
        this.sugarLevel = "Normal";
        this.isIced = false;
    }

    public String getDrinkType() {
        return drinkType;
    }

    public void setDrinkType(String drinkType) {
        this.drinkType = drinkType;
    }

    public String getSugarLevel() {
        return sugarLevel;
    }

    public void setSugarLevel(String sugarLevel) {
        List<String> validLevels = Arrays.asList("None", "Low", "Normal", "Extra");
        if (!validLevels.contains(sugarLevel)) {
            throw new IllegalArgumentException("Invalid sugar level. Choose: None, Low, Normal, Extra");
        }
        this.sugarLevel = sugarLevel;
    }

    public boolean isIced() {
        return isIced;
    }

    public void setIced(boolean iced) {
        isIced = iced;
    }

    @Override
    public String getCategory() {
        return "DRINK";
    }

    public void sugarLevel() {
        System.out.println("[Drink] " + name + " - Sugar level: " + sugarLevel);
    }

    public void drinkByType() {
        System.out.println("[Drink] " + name + " - Type: " + drinkType + (isIced ? " (Iced)" : " (Hot)"));
    }

    @Override
    public String toString() {
        return "Drink{id='" + menuID + "', name='" + name + "', type='" + drinkType + "', sugar='" + sugarLevel + "', price=$" + String.format("%.2f", price) + "}";
    }
}
