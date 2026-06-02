import java.io.*;
import java.util.*;

public class Table {

    private int tableId;
    private int capacity;
    private boolean isFree;
    private Customer assignedCustomer;

    public Table() {
        this.isFree = true;
    }

    public Table(int tableId, int capacity) {
        this.tableId = tableId;
        this.capacity = capacity;
        this.isFree = true;
        this.assignedCustomer = null;
    }

    public int getTableId() {
        return tableId;
    }

    public void setTableId(int tableId) {
        this.tableId = tableId;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.capacity = capacity;
    }

    public boolean isFree() {
        return isFree;
    }

    public void setOccupied(boolean occupied) {
        this.isFree = !occupied;
        if (occupied == false) {
            this.assignedCustomer = null;
        }
    }

    public Customer getAssignedCustomer() {
        return assignedCustomer;
    }

    public void assignCustomer(Customer customer) {
        try {
            if (!isFree) {
                throw new IllegalStateException("Table " + tableId + " is already occupied");
            }
            this.assignedCustomer = customer;
            this.isFree = false;
            System.out.println("[Table] Customer " + customer.getName() + " assigned to Table " + tableId);
        } catch (Exception e) {
            System.out.println("[Table] Error assigning customer: " + e.getMessage());
        }
    }

    public void checkAvailability() {
        System.out.println("[Table] Table " + tableId + " - Capacity: " + capacity + " - " + (isFree ? "FREE" : "OCCUPIED"));
    }

    public void freeTable() {
        try {
            this.isFree = true;
            this.assignedCustomer = null;
            System.out.println("[Table] Table " + tableId + " is now free");
        } catch (Exception e) {
            System.out.println("[Table] Error freeing table: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Table{id=" + tableId + ", capacity=" + capacity + ", free=" + isFree + "}";
    }
}
