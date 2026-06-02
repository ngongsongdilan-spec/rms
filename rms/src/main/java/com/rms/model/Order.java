package com.rms.model;

import com.rms.enums.OrderStatus;
import com.rms.enums.OrderType;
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
    private String createdAt;

    @Enumerated(EnumType.STRING)
    private OrderStatus orderStatus = OrderStatus.PENDING;

    private String paymentStatus = "UNPAID";

    @Enumerated(EnumType.STRING)
    private OrderType orderType = OrderType.DINE_IN;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> items = new ArrayList<>();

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
    public void setTableNumber(int tableNumber) { if (tableNumber < 0) throw new IllegalArgumentException("Table number must be 0 or positive"); this.tableNumber = tableNumber; }
    public List<OrderItem> getItems() { return Collections.unmodifiableList(items); }
    public double getTotal() { return total; }
    public void setTotal(double total) { this.total = total; }
    public OrderStatus getOrderStatus() { return orderStatus; }
    public void setOrderStatus(OrderStatus orderStatus) { this.orderStatus = orderStatus; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public OrderType getOrderType() { return orderType; }
    public void setOrderType(OrderType orderType) { this.orderType = orderType; }
    public String getCreatedAt() { return createdAt; }
    public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public void addItem(Menu menu, int quantity) {
        try {
            if (menu == null) throw new IllegalArgumentException("Item cannot be null");
            if (!menu.isAvailable()) throw new IllegalStateException("Item not available");
            OrderItem existing = items.stream()
                .filter(oi -> oi.getMenu().getId().equals(menu.getId()))
                .findFirst().orElse(null);
            if (existing != null) {
                existing.setQuantity(existing.getQuantity() + quantity);
            } else {
                OrderItem oi = new OrderItem(menu, quantity);
                oi.setOrder(this);
                items.add(oi);
            }
        } catch (Exception e) { System.out.println("[Order] Error: " + e.getMessage()); }
    }

    public double calculateTotal() {
        this.total = items.stream().mapToDouble(OrderItem::getSubtotal).sum();
        return this.total;
    }

    public void displayOrder() {
        System.out.println("=== Order #" + orderIdStr + " ===");
        System.out.println("Customer: " + customerId + " | Table: " + tableNumber);
        System.out.println("Status: " + orderStatus + " | Payment: " + paymentStatus);
        System.out.println("Total: $" + String.format("%.2f", total));
    }
}
