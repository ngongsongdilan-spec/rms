import java.io.*;
import java.util.*;

public class order {

    private int orderId;
    private String customerId;
    private int tableNumber;
    private List<menu> items;
    private double total;
    private String orderStatus;
    private String paymentStatus;
    private static int idCounter = 1;

    public order() {
        this.orderId = idCounter++;
        this.items = new ArrayList<>();
        this.total = 0.0;
        this.orderStatus = "PENDING";
        this.paymentStatus = "UNPAID";
    }

    public order(String customerId, int tableNumber) {
        this();
        this.customerId = customerId;
        this.tableNumber = tableNumber;
    }

    public int getOrderId() {
        return orderId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        if (tableNumber < 1) {
            throw new IllegalArgumentException("Table number must be positive");
        }
        this.tableNumber = tableNumber;
    }

    public List<menu> getItems() {
        return Collections.unmodifiableList(items);
    }

    public void addItem(menu item) {
        try {
            if (item == null) {
                throw new IllegalArgumentException("Item cannot be null");
            }
            if (!item.isAvailable()) {
                throw new IllegalStateException("Item '" + item.getName() + "' is not available");
            }
            items.add(item);
            System.out.println("[Order] Added " + item.getName() + " to Order #" + orderId);
        } catch (Exception e) {
            System.out.println("[Order] Error adding item: " + e.getMessage());
        }
    }

    public void removeItem(menu item) {
        try {
            if (items.remove(item)) {
                System.out.println("[Order] Removed " + item.getName() + " from Order #" + orderId);
                calculateTotal();
            } else {
                System.out.println("[Order] Item not found in order");
            }
        } catch (Exception e) {
            System.out.println("[Order] Error removing item: " + e.getMessage());
        }
    }

    public double calculateTotal() {
        try {
            this.total = 0.0;
            for (menu item : items) {
                this.total += item.getPrice();
            }
            return this.total;
        } catch (Exception e) {
            System.out.println("[Order] Error calculating total: " + e.getMessage());
            return 0.0;
        }
    }

    public double getTotal() {
        return total;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public void orderStatus() {
        System.out.println("[Order] Order #" + orderId + " status: " + orderStatus);
    }

    public void paymentStatus() {
        System.out.println("[Order] Order #" + orderId + " payment: " + paymentStatus);
    }

    public void displayOrder() {
        System.out.println("=== Order #" + orderId + " ===");
        System.out.println("Customer: " + customerId + " | Table: " + tableNumber);
        System.out.println("Status: " + orderStatus + " | Payment: " + paymentStatus);
        System.out.println("Items:");
        for (menu item : items) {
            System.out.println("  - " + item.getName() + " ($" + String.format("%.2f", item.getPrice()) + ")");
        }
        System.out.println("Total: $" + String.format("%.2f", total));
        System.out.println("========================");
    }

    @Override
    public String toString() {
        return "Order{id=" + orderId + ", customer='" + customerId + "', status='" + orderStatus + "', total=$" + String.format("%.2f", total) + "}";
    }
}
