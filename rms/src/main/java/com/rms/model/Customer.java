package com.rms.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "customers")
public class Customer extends Account {

    private String customerID = "CUST-" + System.nanoTime();

    private String name;
    private String phone;

    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<Order> orderHistory = new ArrayList<>();


    public Customer() { super(); }

    public Customer(String username, String password, String name, String phone) {
        super(username, password);
        this.name = name;
        this.phone = phone;
    }

    public String getCustomerID() { return customerID; }
    public String getName() { return name; }
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Name cannot be empty");
        this.name = name;
    }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public List<Order> getOrderHistory() { return Collections.unmodifiableList(orderHistory); }

    public void placeOrder(Order newOrder) {
        try {
            if (newOrder == null) throw new IllegalArgumentException("Order cannot be null");
            orderHistory.add(newOrder);
            System.out.println("[Customer] " + name + " placed order #" + newOrder.getOrderId());
        } catch (Exception e) {
            System.out.println("[Customer] Error placing order: " + e.getMessage());
        }
    }

    @Override
    public void checkInfos() {
        super.checkInfos();
        System.out.println("[Customer] Name: " + name + ", Phone: " + phone + ", Orders: " + orderHistory.size());
    }

    @Override
    public String toString() {
        return "Customer{customerID='" + customerID + "', name='" + name + "'}";
    }
}
