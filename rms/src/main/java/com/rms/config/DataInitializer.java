package com.rms.config;

import com.rms.enums.OrderStatus;
import com.rms.model.*;
import com.rms.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initData(CustomerRepository customerRepo, StaffRepository staffRepo,
            MenuRepository menuRepo, OrderRepository orderRepo, PaymentRepository payRepo,
            TableRepository tableRepo, InventoryRepository invRepo,
            ReservationRepository reservationRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            System.out.println("=== Initializing RMS Data ===");

            createOrUpdateStaff(staffRepo, "admin@rms.com", "admin123", "management", 5000.00, Manager.class, passwordEncoder);
            createOrUpdateStaff(staffRepo, "waiter@rms.com", "waiter123", "floor", 2500.00, Waiter.class, passwordEncoder);
            createOrUpdateStaff(staffRepo, "chef@rms.com", "chef123", "kitchen", 3500.00, Chef.class, passwordEncoder);
            createOrUpdateStaff(staffRepo, "cashier@rms.com", "cashier123", "front desk", 2500.00, Cashier.class, passwordEncoder);

            if (customerRepo.count() == 0) {
                Customer alice = new Customer("alice@example.com", passwordEncoder.encode("alice123"), "Alice Johnson", "555-0100");
                Customer bob = new Customer("bob@example.com", passwordEncoder.encode("bob123"), "Bob Smith", "555-0200");
                customerRepo.saveAll(List.of(alice, bob));
            }

            if (menuRepo.count() == 0) {
                List<Menu> items = List.of(
                    // Cameroon Cuisine
                    createFood("Ndolé", 14.99, "Bitterleaf stew with groundnuts, shrimp, and meat", "Main Course", "Cameroonian", false, "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=400"),
                    createFood("Eru", 13.99, "Finely shredded leafy vegetable with waterleaf and cow skin", "Main Course", "Cameroonian", false, "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=400"),
                    createFood("Poulet DG", 16.99, "Cameroonian chicken stew with plantains and vegetables", "Main Course", "Cameroonian", false, "https://images.unsplash.com/photo-1598103442097-8b74394b95c6?w=400"),
                    createFood("Kwacoco", 10.99, "Steamed cocoyam pudding with fish and spices", "Main Course", "Cameroonian", false, "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=400"),
                    createFood("Beignets", 5.99, "Cameroonian fried doughnuts - light and fluffy", "Appetizer", "Cameroonian", true, "https://images.unsplash.com/photo-1551024601-bec78aea704b?w=400"),
                    createFood("Brochette", 8.99, "Spiced grilled beef skewers with peanut sauce", "Appetizer", "Cameroonian", false, "https://images.unsplash.com/photo-1555939594-58d7cb561ad1?w=400"),
                    createDrink("Folere", 3.49, "Hibiscus flower drink infused with ginger", "Beverage", "Cameroonian", "https://images.unsplash.com/photo-1544145945-f90425340c7e?w=400"),
                    createDrink("Bissap", 3.49, "Hibiscus iced tea popular in West Africa", "Beverage", "Cameroonian", "https://images.unsplash.com/photo-1544145945-f90425340c7e?w=400"),
                    // Italian
                    createFood("Margherita Pizza", 12.99, "Fresh mozzarella, tomatoes, and basil on a crispy thin crust", "Main Course", "Italian", false, "https://images.unsplash.com/photo-1574071318508-1cdbab80d002?w=400"),
                    createFood("Pasta Carbonara", 14.99, "Creamy spaghetti with pancetta, egg, and parmesan", "Pasta", "Italian", false, "https://images.unsplash.com/photo-1612874742237-6526221588e3?w=400"),
                    createFood("Caesar Salad", 8.99, "Crisp romaine lettuce with parmesan, croutons, and Caesar dressing", "Appetizer", "Italian", false, "https://images.unsplash.com/photo-1550304943-4f24f54ddde9?w=400"),
                    createDessert("Tiramisu", 7.99, "Classic Italian dessert with espresso-soaked ladyfingers", "Dessert", "Italian", "https://images.unsplash.com/photo-1571877227200-a0d98ea607e9?w=400"),
                    // Asian
                    createFood("Pad Thai", 13.99, "Stir-fried rice noodles with shrimp, peanuts, and tamarind sauce", "Noodles", "Thai", false, "https://images.unsplash.com/photo-1559314809-0d155014e29e?w=400"),
                    createFood("Sushi Roll", 15.99, "Fresh salmon and avocado maki roll with soy sauce", "Main Course", "Japanese", true, "https://images.unsplash.com/photo-1579871494447-9811cf80d66c?w=400"),
                    createFood("Chicken Curry", 14.49, "Aromatic coconut curry with tender chicken and jasmine rice", "Main Course", "Indian", false, "https://images.unsplash.com/photo-1631292784640-2b24be784d5d?w=400"),
                    // American
                    createFood("Grilled Salmon", 18.99, "Atlantic salmon fillet grilled to perfection with lemon butter sauce", "Seafood", "American", false, "https://images.unsplash.com/photo-1467003909585-2f8a72700288?w=400"),
                    createFood("BBQ Ribs", 17.99, "Slow-cooked pork ribs glazed with smoky barbecue sauce", "Main Course", "American", false, "https://images.unsplash.com/photo-1544025162-d76694265947?w=400"),
                    createDrink("Iced Tea", 3.99, "Refreshing house-brewed iced tea with a hint of lemon", "Beverage", "American", "https://images.unsplash.com/photo-1556679343-c7306c1976bc?w=400"),
                    createDrink("Fresh Orange Juice", 4.49, "Freshly squeezed oranges, no sugar added", "Beverage", "American", "https://images.unsplash.com/photo-1600271886742-f049cd451bba?w=400"),
                    createDessert("Chocolate Cake", 6.99, "Rich triple-layer chocolate cake with ganache frosting", "Dessert", "American", "https://images.unsplash.com/photo-1578985545062-69928b1d9587?w=400"),
                    createDessert("Apple Pie", 6.49, "Classic American apple pie with cinnamon and vanilla ice cream", "Dessert", "American", "https://images.unsplash.com/photo-1562007908-17c67e878c88?w=400")
                );
                menuRepo.saveAll(items);
            }

            if (tableRepo.count() == 0) {
                for (int i = 1; i <= 15; i++) tableRepo.save(new RestaurantTable(i, i <= 4 ? 2 : i <= 10 ? 4 : 6));
            }

            if (invRepo.count() == 0) {
                Inventory mainInv = new Inventory("General");
                mainInv.addItem("Tomato Sauce", 50, 2.50);
                mainInv.addItem("Mozzarella", 30, 4.00);
                invRepo.save(mainInv);
            }

            if (orderRepo.count() == 0) {
                List<Menu> allMenu = menuRepo.findAll();
                Menu ndole = findMenu(allMenu, "Ndol\u00e9");
                Menu pizza = findMenu(allMenu, "Margherita Pizza");
                Menu tea = findMenu(allMenu, "Iced Tea");
                Menu salmon = findMenu(allMenu, "Grilled Salmon");
                Menu juice = findMenu(allMenu, "Fresh Orange Juice");
                Menu pasta = findMenu(allMenu, "Pasta Carbonara");
                Menu cake = findMenu(allMenu, "Chocolate Cake");
                Menu eru = findMenu(allMenu, "Eru");

                if (pizza != null && tea != null) {
                    Order o1 = new Order("CUST-001", 1);
                    o1.addItem(pizza, 2); o1.addItem(tea, 2);
                    o1.calculateTotal(); o1.setOrderStatus(OrderStatus.PENDING);
                    orderRepo.save(o1);
                }
                if (salmon != null && juice != null) {
                    Order o2 = new Order("CUST-002", 3);
                    o2.addItem(salmon, 1); o2.addItem(juice, 1);
                    o2.calculateTotal(); o2.setOrderStatus(OrderStatus.PREPARING);
                    orderRepo.save(o2);
                }
                if (pasta != null && cake != null) {
                    Order o3 = new Order("CUST-003", 5);
                    o3.addItem(pasta, 1); o3.addItem(cake, 1);
                    o3.calculateTotal(); o3.setOrderStatus(OrderStatus.SERVED);
                    orderRepo.save(o3);
                }
                if (pizza != null && ndole != null && tea != null) {
                    Order o4 = new Order("CUST-004", 2);
                    o4.addItem(pizza, 1); o4.addItem(ndole, 1); o4.addItem(tea, 1);
                    o4.calculateTotal(); o4.setOrderStatus(OrderStatus.PAID);
                    o4.setPaymentStatus("PAID");
                    orderRepo.save(o4);
                }
                if (eru != null) {
                    Order o5 = new Order("CUST-005", 0);
                    o5.addItem(eru, 2);
                    o5.calculateTotal(); o5.setOrderStatus(OrderStatus.PENDING);
                    orderRepo.save(o5);
                }
            }

            System.out.println("=== RMS Data Initialization Complete ===");
        };
    }

    private Menu findMenu(List<Menu> items, String name) {
        return items.stream().filter(m -> m.getName().equals(name)).findFirst().orElse(null);
    }

    private Food createFood(String name, double price, String desc, String type, String cuisine, boolean prePrepared, String imageUrl) {
        Food f = new Food(name, price, desc, type);
        f.setCuisine(cuisine);
        f.setPrePrepared(prePrepared);
        f.setImageUrl(imageUrl);
        return f;
    }

    private Drink createDrink(String name, double price, String desc, String type, String cuisine, String imageUrl) {
        Drink d = new Drink(name, price, desc, type);
        d.setCuisine(cuisine);
        d.setImageUrl(imageUrl);
        return d;
    }

    private Dessert createDessert(String name, double price, String desc, String type, String cuisine, String imageUrl) {
        Dessert d = new Dessert(name, price, desc, type);
        d.setCuisine(cuisine);
        d.setImageUrl(imageUrl);
        return d;
    }

    private <T extends Staff> void createOrUpdateStaff(StaffRepository repo, String username, String password,
            String department, double salary, Class<T> clazz, PasswordEncoder passwordEncoder) {
        List<Staff> existing = repo.findAllByUsername(username);
        if (existing.isEmpty()) {
            try {
                T staff = clazz.getDeclaredConstructor().newInstance();
                staff.setUsername(username);
                staff.setPassword(passwordEncoder.encode(password));
                staff.setDepartment(department);
                staff.setSalary(salary);
                repo.save(staff);
                System.out.println("Created staff: " + username + " (" + department + ")");
            } catch (Exception e) {
                System.err.println("Failed to create staff " + username + ": " + e.getMessage());
            }
        } else {
            Staff primary = existing.get(0);
            primary.setDepartment(department);
            if (!primary.getPassword().startsWith("$2a$") && !primary.getPassword().startsWith("$2b$")) {
                primary.setPassword(passwordEncoder.encode(password));
            }
            repo.save(primary);
            if (existing.size() > 1) {
                repo.deleteAll(existing.subList(1, existing.size()));
                System.out.println("Cleaned up " + (existing.size() - 1) + " duplicate(s) for " + username);
            }
            System.out.println("Updated staff department: " + username + " -> " + department);
        }
    }
}
