import java.io.*;
import java.util.*;

public class Chef extends Staff {

    private List<order> pendingOrders;
    private List<menu> cookedItems;

    public Chef() {
        super();
        this.pendingOrders = new ArrayList<>();
        this.cookedItems = new ArrayList<>();
    }

    public Chef(String username, String password, double salary) {
        super(username, password, "Kitchen", salary);
        this.pendingOrders = new ArrayList<>();
        this.cookedItems = new ArrayList<>();
    }

    public List<order> getPendingOrders() {
        return Collections.unmodifiableList(pendingOrders);
    }

    public void updateList(order newOrder) {
        try {
            if (newOrder == null) {
                throw new IllegalArgumentException("Order cannot be null");
            }
            pendingOrders.add(newOrder);
            newOrder.setOrderStatus("PREPARING");
            System.out.println("[Chef] Order #" + newOrder.getOrderId() + " added to kitchen queue");
        } catch (Exception e) {
            System.out.println("[Chef] Error updating order list: " + e.getMessage());
        }
    }

    public void cookFood(order order) {
        try {
            if (!pendingOrders.contains(order)) {
                throw new IllegalStateException("Order #" + order.getOrderId() + " is not in the kitchen queue");
            }
            System.out.println("[Chef] Cooking order #" + order.getOrderId());
            for (menu item : order.getItems()) {
                cookedItems.add(item);
                System.out.println("[Chef] Cooked: " + item.getMenuID());
            }
            pendingOrders.remove(order);
            order.setOrderStatus("READY");
        } catch (Exception e) {
            System.out.println("[Chef] Error cooking food: " + e.getMessage());
        }
    }

    public void displayPendingOrders() {
        System.out.println("[Chef] Pending orders:");
        if (pendingOrders.isEmpty()) {
            System.out.println("  No pending orders");
        }
        for (order o : pendingOrders) {
            System.out.println("  Order #" + o.getOrderId() + " - Status: " + o.getOrderStatus());
        }
    }

    @Override
    public String toString() {
        return "Chef{staffID='" + getStaffID() + "', pendingOrders=" + pendingOrders.size() + "}";
    }
}
