import java.io.*;
import java.util.*;

public class waiter extends Staff {

    private List<Customer> servedCustomers;
    private List<order> takenOrders;

    public waiter() {
        super();
        this.servedCustomers = new ArrayList<>();
        this.takenOrders = new ArrayList<>();
    }

    public waiter(String username, String password, double salary) {
        super(username, password, "Floor", salary);
        this.servedCustomers = new ArrayList<>();
        this.takenOrders = new ArrayList<>();
    }

    public List<Customer> getServedCustomers() {
        return Collections.unmodifiableList(servedCustomers);
    }

    public void assignTable(Customer customer, Table table) {
        try {
            if (customer == null || table == null) {
                throw new IllegalArgumentException("Customer and table cannot be null");
            }
            if (!table.isFree()) {
                throw new IllegalStateException("Table " + table.getTableId() + " is already occupied");
            }
            super.assignTable(table);
            table.assignCustomer(customer);
            servedCustomers.add(customer);
            System.out.println("[Waiter] Customer " + customer.getName() + " seated at Table " + table.getTableId());
        } catch (Exception e) {
            System.out.println("[Waiter] Error assigning table: " + e.getMessage());
        }
    }

    public void serveFood(order order) {
        try {
            if (order == null) {
                throw new IllegalArgumentException("Order cannot be null");
            }
            if (!order.getOrderStatus().equals("READY")) {
                throw new IllegalStateException("Order #" + order.getOrderId() + " is not ready. Status: " + order.getOrderStatus());
            }
            order.setOrderStatus("SERVED");
            System.out.println("[Waiter] Serving Order #" + order.getOrderId() + " to Table " + order.getTableNumber());
        } catch (Exception e) {
            System.out.println("[Waiter] Error serving food: " + e.getMessage());
        }
    }

    public order takeOrder(Customer customer, List<menu> items, Table table) {
        try {
            if (customer == null || items == null || items.isEmpty()) {
                throw new IllegalArgumentException("Customer and items cannot be null/empty");
            }
            order newOrder = new order(customer.getCustomerID(), table.getTableId());
            for (menu item : items) {
                newOrder.addItem(item);
            }
            newOrder.calculateTotal();
            takenOrders.add(newOrder);
            customer.placeOrder(newOrder);
            System.out.println("[Waiter] Order taken from " + customer.getName() + " - Order #" + newOrder.getOrderId());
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
