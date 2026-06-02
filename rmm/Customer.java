import java.io.*;
import java.util.*;

public class Customer extends Account {

    private String customerID;
    private String name;
    private String phone;
    private List<order> orderHistory;

    public Customer() {
        super();
        this.customerID = "CUST-" + getId();
        this.orderHistory = new ArrayList<>();
    }

    public Customer(String username, String password, String name, String phone) {
        super(username, password);
        this.customerID = "CUST-" + getId();
        this.name = name;
        this.phone = phone;
        this.orderHistory = new ArrayList<>();
    }

    public String getCustomerID() {
        return customerID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<order> getOrderHistory() {
        return Collections.unmodifiableList(orderHistory);
    }

    public void placeOrder(order newOrder) {
        try {
            if (newOrder == null) {
                throw new IllegalArgumentException("Order cannot be null");
            }
            orderHistory.add(newOrder);
            System.out.println("[Customer] " + name + " placed order #" + newOrder.getOrderId());
        } catch (Exception e) {
            System.out.println("[Customer] Error placing order: " + e.getMessage());
        }
    }

    public void viewOrderStatus(int orderId) {
        try {
            for (order o : orderHistory) {
                if (o.getOrderId() == orderId) {
                    System.out.println("[Customer] Order #" + orderId + " status: " + o.getOrderStatus());
                    return;
                }
            }
            System.out.println("[Customer] Order #" + orderId + " not found");
        } catch (Exception e) {
            System.out.println("[Customer] Error checking order: " + e.getMessage());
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
