import java.io.*;
import java.util.*;

public class Staff extends Account {

    private String staffID;
    private String department;
    private double salary;
    protected List<Table> assignedTables;

    public Staff() {
        super();
        this.staffID = "STAFF-" + getId();
        this.assignedTables = new ArrayList<>();
    }

    public Staff(String username, String password, String department, double salary) {
        super(username, password);
        this.staffID = "STAFF-" + getId();
        this.department = department;
        this.salary = salary;
        this.assignedTables = new ArrayList<>();
    }

    public String getStaffID() {
        return staffID;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
    }

    public List<Table> getAssignedTables() {
        return Collections.unmodifiableList(assignedTables);
    }

    public void assignTable(Table table) {
        try {
            if (table == null) {
                throw new IllegalArgumentException("Table cannot be null");
            }
            if (!table.isFree()) {
                throw new IllegalStateException("Table " + table.getTableId() + " is not free");
            }
            assignedTables.add(table);
            table.setOccupied(true);
            System.out.println("[Staff] Table " + table.getTableId() + " assigned to " + getStaffID());
        } catch (Exception e) {
            System.out.println("[Staff] Error assigning table: " + e.getMessage());
        }
    }

    public void takeOrder(Customer customer, menu selectedMenu) {
        try {
            if (customer == null || selectedMenu == null) {
                throw new IllegalArgumentException("Customer and menu cannot be null");
            }
            System.out.println("[Staff] " + getStaffID() + " taking order from " + customer.getName());
        } catch (Exception e) {
            System.out.println("[Staff] Error taking order: " + e.getMessage());
        }
    }

    @Override
    public void checkInfos() {
        super.checkInfos();
        System.out.println("[Staff] StaffID: " + staffID + ", Department: " + department + ", Salary: $" + salary);
    }

    @Override
    public String toString() {
        return "Staff{staffID='" + staffID + "', department='" + department + "'}";
    }
}
