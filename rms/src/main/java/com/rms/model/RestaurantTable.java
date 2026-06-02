package com.rms.model;

import jakarta.persistence.*;

@Entity
@Table(name = "restaurant_tables")
public class RestaurantTable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "table_id", unique = true)
    private int tableId;

    private int capacity;
    private boolean isFree = true;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer assignedCustomer;

    public RestaurantTable() {}

    public RestaurantTable(int tableId, int capacity) {
        this.tableId = tableId;
        this.capacity = capacity;
    }

    public Long getId() { return id; }
    public int getTableId() { return tableId; }
    public void setTableId(int tableId) { this.tableId = tableId; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive"); this.capacity = capacity; }
    public boolean isFree() { return isFree; }
    public void setOccupied(boolean occupied) { this.isFree = !occupied; if (!occupied) this.assignedCustomer = null; }
    public Customer getAssignedCustomer() { return assignedCustomer; }

    public void assignCustomer(Customer customer) {
        try {
            if (!isFree) throw new IllegalStateException("Table occupied");
            this.assignedCustomer = customer;
            this.isFree = false;
        } catch (Exception e) { System.out.println("[Table] Error: " + e.getMessage()); }
    }

    public void checkAvailability() { System.out.println("[Table] Table " + tableId + " - Capacity: " + capacity + " - " + (isFree ? "FREE" : "OCCUPIED")); }
    public void freeTable() { this.isFree = true; this.assignedCustomer = null; }
}
