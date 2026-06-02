package com.rms.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "staff")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "staff_type", discriminatorType = DiscriminatorType.STRING)
public abstract class Staff extends Account {

    private String staffID = "STAFF-" + System.nanoTime();

    private String department;
    private double salary;

    @ManyToMany(cascade = CascadeType.PERSIST)
    @JoinTable(name = "staff_tables", joinColumns = @JoinColumn(name = "staff_id"), inverseJoinColumns = @JoinColumn(name = "table_id"))
    protected List<RestaurantTable> assignedTables = new ArrayList<>();


    public Staff() { super(); }

    public Staff(String username, String password, String department, double salary) {
        super(username, password);
        this.department = department;
        this.salary = salary;
    }

    public String getStaffID() { return staffID; }
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (salary < 0) throw new IllegalArgumentException("Salary cannot be negative");
        this.salary = salary;
    }
    public List<RestaurantTable> getAssignedTables() { return Collections.unmodifiableList(assignedTables); }

    public void assignTable(RestaurantTable table) {
        try {
            if (table == null) throw new IllegalArgumentException("Table cannot be null");
            if (!table.isFree()) throw new IllegalStateException("Table " + table.getTableId() + " is not free");
            assignedTables.add(table);
            table.setOccupied(true);
            System.out.println("[Staff] Table " + table.getTableId() + " assigned to " + getStaffID());
        } catch (Exception e) {
            System.out.println("[Staff] Error assigning table: " + e.getMessage());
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
