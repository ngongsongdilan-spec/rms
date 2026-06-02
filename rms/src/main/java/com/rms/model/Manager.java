package com.rms.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Entity
@Table(name = "managers")
@DiscriminatorValue("MANAGER")
public class Manager extends Staff {

    private String managerID = "MGR-" + System.nanoTime();

    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "manager_id")
    private List<Staff> managedStaff = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "inventory_id")
    private Inventory inventory;

    public Manager() { super(); }

    public Manager(String username, String password, String department, double salary) {
        super(username, password, department, salary);
    }

    public String getManagerID() { return managerID; }
    public List<Staff> getManagedStaff() { return Collections.unmodifiableList(managedStaff); }

    public void addStaff(Staff newStaff) {
        try {
            if (newStaff == null) throw new IllegalArgumentException("Staff cannot be null");
            managedStaff.add(newStaff);
        } catch (Exception e) {
            System.out.println("[Manager] Error adding staff: " + e.getMessage());
        }
    }

    public void removeStaff(Staff staff) {
        try { managedStaff.remove(staff); }
        catch (Exception e) { System.out.println("[Manager] Error removing staff: " + e.getMessage()); }
    }

    public void manageInventory(Inventory inv) {
        try { this.inventory = inv; }
        catch (Exception e) { System.out.println("[Manager] Error managing inventory: " + e.getMessage()); }
    }

    @Override
    public void checkInfos() {
        super.checkInfos();
        System.out.println("[Manager] ManagerID: " + managerID + ", Staff count: " + managedStaff.size());
    }

    @Override
    public String toString() {
        return "Manager{managerID='" + managerID + "'}";
    }
}
