package com.rms.model;

import com.rms.enums.OrderStatus;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@DiscriminatorValue("WAITER")
public class Waiter extends Staff {

    @Transient
    private List<Customer> servedCustomers = new ArrayList<>();

    @Transient
    private List<Order> takenOrders = new ArrayList<>();

    public Waiter() { super(); }

    public Waiter(String username, String password, double salary) {
        super(username, password, "Floor", salary);
    }

    public List<Customer> getServedCustomers() { return Collections.unmodifiableList(servedCustomers); }

    public void assignTable(Customer customer, RestaurantTable table) {
        try {
            if (customer == null || table == null) throw new IllegalArgumentException("Customer and table cannot be null");
            if (!table.isFree()) throw new IllegalStateException("Table " + table.getTableId() + " is already occupied");
            super.assignTable(table);
            table.assignCustomer(customer);
            servedCustomers.add(customer);
            System.out.println("[Waiter] Customer " + customer.getName() + " seated at Table " + table.getTableId());
        } catch (Exception e) {
            System.out.println("[Waiter] Error assigning table: " + e.getMessage());
        }
    }

    public void serveFood(Order order) {
        try {
            if (order == null) throw new IllegalArgumentException("Order cannot be null");
            if (order.getOrderStatus() != OrderStatus.PREPARING) throw new IllegalStateException("Order is not ready");
            order.setOrderStatus(OrderStatus.SERVED);
            System.out.println("[Waiter] Serving Order #" + order.getOrderId());
        } catch (Exception e) {
            System.out.println("[Waiter] Error serving food: " + e.getMessage());
        }
    }

    public Order takeOrder(Customer customer, List<Menu> items, RestaurantTable table) {
        try {
            if (customer == null || items == null || items.isEmpty()) throw new IllegalArgumentException("Invalid order data");
            Order newOrder = new Order(customer.getCustomerID(), table.getTableId());
            for (Menu item : items) newOrder.addItem(item, 1);
            newOrder.calculateTotal();
            takenOrders.add(newOrder);
            customer.placeOrder(newOrder);
            System.out.println("[Waiter] Order taken from " + customer.getName());
            return newOrder;
        } catch (Exception e) {
            System.out.println("[Waiter] Error taking order: " + e.getMessage());
            return null;
        }
    }

    @Override
    public String toString() {
        return "Waiter{staffID='" + getStaffID() + "', tablesAssigned=" + assignedTables.size() + "}";
    }
}
