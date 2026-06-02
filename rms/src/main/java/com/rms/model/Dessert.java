package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("DESSERT")
public class Dessert extends Menu {

    private boolean sugary = true;
    private String dessertType;

    public Dessert() { super(); }

    public Dessert(String name, double price, String description, String dessertType) {
        super(name, price, description);
        this.dessertType = dessertType;
    }

    public boolean isSugary() { return sugary; }
    public void setSugary(boolean sugary) { this.sugary = sugary; }
    public String getDessertType() { return dessertType; }
    public void setDessertType(String dessertType) { this.dessertType = dessertType; }

    @Override
    public String getCategory() { return "DESSERT"; }

    public void sortByType() { System.out.println("[Dessert] " + getName() + " - Type: " + dessertType); }
    public void displayDessertInfo() { System.out.println("[Dessert] " + getName() + " | $" + String.format("%.2f", getPrice())); }
}
