package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("FOOD_INV")
public class FoodInventory extends Inventory {
    public FoodInventory() { super("Food Ingredients"); }
    public void addFoodIngredient(String name, int qty, double price) { addItem(name, qty, price); }
}
