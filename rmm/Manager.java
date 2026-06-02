import java.io.*;
import java.util.*;

public class Manager extends Account {

    private String managerID;
    private List<Staff> managedStaff;
    private Inventory inventory;

    public Manager() {
        super();
        this.managerID = "MGR-" + getId();
        this.managedStaff = new ArrayList<>();
    }

    public Manager(String username, String password, String name) {
        super(username, password);
        this.managerID = "MGR-" + getId();
        this.managedStaff = new ArrayList<>();
    }

    public String getManagerID() {
        return managerID;
    }

    public List<Staff> getManagedStaff() {
        return Collections.unmodifiableList(managedStaff);
    }

    public void addStaff(Staff newStaff) {
        try {
            if (newStaff == null) {
                throw new IllegalArgumentException("Staff cannot be null");
            }
            managedStaff.add(newStaff);
            System.out.println("[Manager] " + managerID + " added staff: " + newStaff.getStaffID());
        } catch (Exception e) {
            System.out.println("[Manager] Error adding staff: " + e.getMessage());
        }
    }

    public void removeStaff(Staff staff) {
        try {
            if (managedStaff.remove(staff)) {
                System.out.println("[Manager] Removed staff: " + staff.getStaffID());
            } else {
                System.out.println("[Manager] Staff not found in list");
            }
        } catch (Exception e) {
            System.out.println("[Manager] Error removing staff: " + e.getMessage());
        }
    }

    public void manageInventory(Inventory inv) {
        try {
            this.inventory = inv;
            System.out.println("[Manager] " + managerID + " managing inventory");
            inv.displayInventory();
        } catch (Exception e) {
            System.out.println("[Manager] Error managing inventory: " + e.getMessage());
        }
    }

    public void viewAllStaff() {
        System.out.println("[Manager] Staff under " + managerID + ":");
        for (Staff s : managedStaff) {
            System.out.println("  - " + s.getStaffID() + " (" + s.getDepartment() + ")");
        }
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
