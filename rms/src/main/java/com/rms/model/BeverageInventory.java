package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("BEV_INV")
public class BeverageInventory extends Inventory {
    public BeverageInventory() { super("Beverages"); }
    public void addBeverage(String name, int qty, double price) { addItem(name, qty, price); }
}
