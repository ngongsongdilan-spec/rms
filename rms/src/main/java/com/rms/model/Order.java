package com.rms.model;

import com.rms.enums.OrderStatus;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String orderIdStr = "ORD-" + System.currentTimeMillis();
    private String customerId;
    private int tableNumber;
    private double total = 0.0;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus = OrderStatus.PENDING;

    private String paymentStatus = "UNPAID";

    @ManyToMany
    @JoinTable(name = "order_menu_items", joinColumns = @JoinColumn(name = "order_id"), inverseJoinColumns = @JoinColumn(name = "menu_id"))
    private List<Menu> items = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "customer_entity_id")
    private Customer customer;

    public Order() {}

    public Order(String customerId, int tableNumber) {
        this();
        this.customerId = customerId;
        this.tableNumber = tableNumber;
    }

    public Long getId() { return id; }
    public String getOrderId() { return orderIdStr; }
    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }
    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { if (tableNumber < 1) throw new IllegalArgumentException("Table number must be positive"); this.tableNumber = tableNumber; }
    public List<Menu> getItems() { return Collections.unmodifiableList(items); }
    public double getTotal() { return total; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public void addItem(Menu item) {
        try {
            if (item == null) throw new IllegalArgumentException("Item cannot be null");
            if (!item.isAvailable()) throw new IllegalStateException("Item not available");
            items.add(item);
        } catch (Exception e) { System.out.println("[Order] Error: " + e.getMessage()); }
    }

    public double calculateTotal() {
        this.total = items.stream().mapToDouble(Menu::getPrice).sum();
        return this.total;
    }

    public void displayOrder() {
        System.out.println("=== Order #" + orderIdStr + " ===");
        System.out.println("Customer: " + customerId + " | Table: " + tableNumber);
        System.out.println("Status: " + orderStatus + " | Payment: " + paymentStatus);
        System.out.println("Total: $" + String.format("%.2f", total));
    }
}
