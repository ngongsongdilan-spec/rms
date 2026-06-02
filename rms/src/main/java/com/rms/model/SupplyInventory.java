package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("SUPPLY_INV")
public class SupplyInventory extends Inventory {
    public SupplyInventory() { super("Cleaning Supplies"); }
    public void addSupply(String name, int qty, double price) { addItem(name, qty, price); }
}
