package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("FOOD")
public class Food extends Menu {

    private String foodType;
    private int portionSize = 1;
    private boolean isSpicy;

    public Food() { super(); }

    public Food(String name, double price, String description, String foodType) {
        super(name, price, description);
        this.foodType = foodType;
    }

    public String getFoodType() { return foodType; }
    public void setFoodType(String foodType) { this.foodType = foodType; }
    public int getPortionSize() { return portionSize; }
    public void setPortionSize(int portionSize) { if (portionSize < 1) throw new IllegalArgumentException("Portion size must be >= 1"); this.portionSize = portionSize; }
    public boolean isSpicy() { return isSpicy; }
    public void setSpicy(boolean spicy) { isSpicy = spicy; }

    @Override
    public String getCategory() { return "FOOD"; }

    public void order() {
        try {
            if (!isAvailable()) throw new IllegalStateException("Food item not available");
            System.out.println("[Food] Ordering: " + getName() + " - $" + String.format("%.2f", getPrice()));
        } catch (Exception e) { System.out.println("[Food] Error: " + e.getMessage()); }
    }
}
