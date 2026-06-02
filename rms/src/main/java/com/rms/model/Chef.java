package com.rms.model;

import com.rms.enums.OrderStatus;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@DiscriminatorValue("CHEF")
public class Chef extends Staff {

    @Transient
    private List<Order> pendingOrders = new ArrayList<>();

    public Chef() { super(); }

    public Chef(String username, String password, double salary) {
        super(username, password, "Kitchen", salary);
    }

    public List<Order> getPendingOrders() { return Collections.unmodifiableList(pendingOrders); }

    public void updateList(Order newOrder) {
        try {
            if (newOrder == null) throw new IllegalArgumentException("Order cannot be null");
            pendingOrders.add(newOrder);
            newOrder.setOrderStatus(OrderStatus.PREPARING);
            System.out.println("[Chef] Order #" + newOrder.getOrderId() + " added to kitchen queue");
        } catch (Exception e) {
            System.out.println("[Chef] Error updating order list: " + e.getMessage());
        }
    }

    public void cookFood(Order order) {
        try {
            if (!pendingOrders.contains(order)) throw new IllegalStateException("Order not in queue");
            System.out.println("[Chef] Cooking order #" + order.getOrderId());
            pendingOrders.remove(order);
            order.setOrderStatus(OrderStatus.SERVED);
        } catch (Exception e) {
            System.out.println("[Chef] Error cooking food: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Chef{staffID='" + getStaffID() + "', pendingOrders=" + pendingOrders.size() + "}";
    }
}
