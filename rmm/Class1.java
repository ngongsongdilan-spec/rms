import java.io.*;
import java.util.*;

public class Class1 {

    private static List<Table> tables;
    private static List<menu> menuCatalog;
    private static Manager manager;
    private static List<Staff> staffList;
    private static Inventory mainInventory;

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  RESTAURANT MANAGEMENT SYSTEM (RMS)");
        System.out.println("========================================\n");

        try {
            initializeSystem();
            demonstrateAccounts();
            demonstrateMenu();
            demonstrateTables();
            demonstrateOrderFlow();
            demonstratePayment();
            demonstrateReservation();
            demonstrateInventory();
            System.out.println("\n========================================");
            System.out.println("  ALL DEMONSTRATIONS COMPLETE");
            System.out.println("========================================");
        } catch (Exception e) {
            System.out.println("\n[Main] Fatal error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void initializeSystem() {
        System.out.println("--- Initializing RMS ---\n");
        tables = new ArrayList<>();
        menuCatalog = new ArrayList<>();
        staffList = new ArrayList<>();
        mainInventory = new Inventory();

        manager = new Manager("admin", "admin123", "Head Manager");

        Staff chef = new Chef("chef_mario", "chef123", 3500.00);
        Staff cashier = new Cashier("sarah_cash", "cash123", 2500.00);
        Staff waiter1 = new waiter("john_wait", "wait123", 2200.00);

        manager.addStaff(chef);
        manager.addStaff(cashier);
        manager.addStaff(waiter1);
        staffList.add(chef);
        staffList.add(cashier);
        staffList.add(waiter1);

        for (int i = 1; i <= 10; i++) {
            tables.add(new Table(i, i <= 4 ? 2 : i <= 7 ? 4 : 6));
        }

        menuCatalog.add(new Food("Margherita Pizza", 12.99, "Classic tomato and mozzarella", "Italian"));
        menuCatalog.add(new Food("Caesar Salad", 8.99, "Romaine lettuce with croutons", "Salad"));
        menuCatalog.add(new Food("Grilled Salmon", 18.99, "Fresh Atlantic salmon", "Seafood"));
        menuCatalog.add(new Drink("Iced Tea", 3.99, "Freshly brewed", "Cold"));
        menuCatalog.add(new Drink("Fresh Orange Juice", 4.49, "Squeezed daily", "Cold"));
        menuCatalog.add(new Deserted("Chocolate Cake", 6.99, "Rich dark chocolate", "Cake"));
        menuCatalog.add(new Deserted("Tiramisu", 7.99, "Classic Italian dessert", "Italian"));

        mainInventory.addItem("Tomato Sauce", 50, 2.50);
        mainInventory.addItem("Mozzarella", 30, 4.00);
        mainInventory.addItem("Salmon Fillet", 20, 12.00);
        mainInventory.addItem("Tea Bags", 100, 0.50);
        mainInventory.addItem("Orange", 40, 1.00);

        System.out.println("System initialized with:");
        System.out.println("  - 10 tables");
        System.out.println("  - 7 menu items");
        System.out.println("  - 4 staff members");
        System.out.println("  - 5 inventory items\n");
    }

    private static void demonstrateAccounts() {
        System.out.println("--- Account & Login Demo ---\n");

        Customer customer = new Customer("customer1", "pass123", "Alice Johnson", "555-0100");
        customer.checkInfos();

        System.out.println();
        manager.login("admin", "admin123");
        manager.checkInfos();
        manager.viewAllStaff();

        System.out.println();
        Account badLogin = new Account("hacker", "wrongpass");
        badLogin.login("hacker", "wrongpass");

        System.out.println();
    }

    private static void demonstrateMenu() {
        System.out.println("--- Menu Catalog ---\n");

        System.out.println("Available items:");
        for (menu item : menuCatalog) {
            System.out.println("  " + item);
        }

        System.out.println();
        Food pizza = (Food) menuCatalog.get(0);
        pizza.order();

        Drink tea = (Drink) menuCatalog.get(3);
        tea.sugarLevel();
        tea.drinkByType();

        Deserted cake = (Deserted) menuCatalog.get(5);
        cake.sortByType();
        System.out.println();
    }

    private static void demonstrateTables() {
        System.out.println("--- Table Management ---\n");

        for (Table t : tables) {
            t.checkAvailability();
        }

        System.out.println();
    }

    private static void demonstrateOrderFlow() {
        System.out.println("--- Order Flow Demo ---\n");

        Customer customer = new Customer("alice", "pass123", "Alice Johnson", "555-0100");
        waiter waiter1 = (waiter) staffList.get(2);
        Chef chef = (Chef) staffList.get(0);

        Table table1 = tables.get(0);
        waiter1.assignTable(customer, table1);

        List<menu> selectedItems = new ArrayList<>();
        selectedItems.add(menuCatalog.get(0));
        selectedItems.add(menuCatalog.get(3));
        selectedItems.add(menuCatalog.get(5));

        order newOrder = waiter1.takeOrder(customer, selectedItems, table1);

        if (newOrder != null) {
            newOrder.displayOrder();

            chef.updateList(newOrder);
            chef.displayPendingOrders();

            chef.cookFood(newOrder);

            waiter1.serveFood(newOrder);

            System.out.println();
        }
    }

    private static void demonstratePayment() {
        System.out.println("--- Payment Demo ---\n");

        Cashier cashier = (Cashier) staffList.get(1);

        OfflinePayment cashPay = new OfflinePayment(23.97, "CASH");
        cashPay.process();
        cashier.issueReceipt(cashPay);

        System.out.println();

        Onlinepayment onlinePay = new Onlinepayment(18.99, "PayPal");
        onlinePay.process();
        cashier.issueReceipt(onlinePay);

        System.out.println();
    }

    private static void demonstrateReservation() {
        System.out.println("--- Reservation Demo ---\n");

        OfflineReservation walkIn = new OfflineReservation("2026-05-20", "19:00", 4, "Bob Smith", "555-0200");
        walkIn.create();

        System.out.println();

        onlineReservation onlineBook = new onlineReservation("2026-05-21", "20:00", 2, "bob@email.com");
        onlineBook.checkAvailability("2026-05-21", "20:00");
        onlineBook.confirmReservation();

        System.out.println();

        walkIn.cancelReservation();
        System.out.println();
    }

    private static void demonstrateInventory() {
        System.out.println("--- Inventory Demo ---\n");

        manager.manageInventory(mainInventory);

        System.out.println();

        Class2 foodInv = new Class2("Food Ingredients");
        foodInv.addFoodIngredient("Chicken Breast", 25, 8.00);
        foodInv.addFoodIngredient("Pasta", 40, 1.50);
        foodInv.displayInventory();

        System.out.println();

        Class3 bevInv = new Class3("Beverages");
        bevInv.addBeverage("Coffee Beans", 15, 10.00);
        bevInv.addBeverage("Milk", 30, 2.00);
        bevInv.displayInventory();

        System.out.println();

        Class4 supplyInv = new Class4("Cleaning Supplies");
        supplyInv.addSupply("Dish Soap", 20, 3.00);
        supplyInv.addSupply("Napkins", 200, 0.05);
        supplyInv.displayInventory();

        System.out.println();

        mainInventory.checkLowStock(25);
    }
}
