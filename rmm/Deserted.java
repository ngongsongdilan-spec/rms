import java.io.*;
import java.util.*;

public class Deserted extends menu {

    private boolean sugary;
    private String dessertType;

    public Deserted() {
        super();
        this.sugary = true;
        this.dessertType = "General";
    }

    public Deserted(String name, double price, String description, String dessertType) {
        super(name, price, description);
        this.dessertType = dessertType;
        this.sugary = true;
    }

    public boolean isSugary() {
        return sugary;
    }

    public void setSugary(boolean sugary) {
        this.sugary = sugary;
    }

    public String getDessertType() {
        return dessertType;
    }

    public void setDessertType(String dessertType) {
        this.dessertType = dessertType;
    }

    @Override
    public String getCategory() {
        return "DESSERT";
    }

    public void sortByType() {
        System.out.println("[Dessert] " + name + " - Type: " + dessertType + (sugary ? " (Sugary)" : " (Sugar-free)"));
    }

    public void displayDessertInfo() {
        System.out.println("[Dessert] " + name + " | $" + String.format("%.2f", price) + " | " + dessertType + " | Sugary: " + sugary);
    }

    @Override
    public String toString() {
        return "Dessert{id='" + menuID + "', name='" + name + "', type='" + dessertType + "', price=$" + String.format("%.2f", price) + "}";
    }
}
