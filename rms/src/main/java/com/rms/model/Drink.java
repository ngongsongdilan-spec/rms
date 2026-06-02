package com.rms.model;

import jakarta.persistence.*;
import java.util.Arrays;

@Entity
@DiscriminatorValue("DRINK")
public class Drink extends Menu {

    private String drinkType;
    private String sugarLevel = "Normal";
    private boolean isIced;

    public Drink() { super(); }

    public Drink(String name, double price, String description, String drinkType) {
        super(name, price, description);
        this.drinkType = drinkType;
    }

    public String getDrinkType() { return drinkType; }
    public void setDrinkType(String drinkType) { this.drinkType = drinkType; }
    public String getSugarLevel() { return sugarLevel; }
    public void setSugarLevel(String sugarLevel) {
        if (!Arrays.asList("None", "Low", "Normal", "Extra").contains(sugarLevel)) throw new IllegalArgumentException("Invalid sugar level");
        this.sugarLevel = sugarLevel;
    }
    public boolean isIced() { return isIced; }
    public void setIced(boolean iced) { isIced = iced; }

    @Override
    public String getCategory() { return "DRINK"; }

    public void sugarLevel() { System.out.println("[Drink] " + getName() + " - Sugar: " + sugarLevel); }
    public void drinkByType() { System.out.println("[Drink] " + getName() + " - Type: " + drinkType); }
}
