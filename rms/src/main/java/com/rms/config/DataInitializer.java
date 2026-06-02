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
    public CommandLineRunner initData(CustomerRepository customerRepo, StaffRepository staffRepo, MenuRepository menuRepo, OrderRepository orderRepo, PaymentRepository payRepo, TableRepository tableRepo, InventoryRepository invRepo, PasswordEncoder passwordEncoder) {
        return args -> {
            System.out.println("=== Initializing RMS Data ===");

            createOrUpdateStaff(staffRepo, "admin@rms.com", "admin123", "management", 5000.00, Manager.class, passwordEncoder);
            createOrUpdateStaff(staffRepo, "waiter@rms.com", "waiter123", "floor", 2500.00, Waiter.class, passwordEncoder);
            createOrUpdateStaff(staffRepo, "chef@rms.com", "chef123", "kitchen", 3500.00, Chef.class, passwordEncoder);
            createOrUpdateStaff(staffRepo, "cashier@rms.com", "cashier123", "front desk", 2500.00, Cashier.class, passwordEncoder);

            if (menuRepo.count() == 0) {
                Food pizza = new Food("Margherita Pizza", 12.99, "Fresh mozzarella, tomatoes, and basil on a crispy thin crust", "Italian");
                Food salad = new Food("Caesar Salad", 8.99, "Crisp romaine lettuce with parmesan, croutons, and Caesar dressing", "Salad");
                Food salmon = new Food("Grilled Salmon", 18.99, "Atlantic salmon fillet grilled to perfection with lemon butter sauce", "Seafood");
                Food pasta = new Food("Pasta Carbonara", 14.99, "Creamy spaghetti with pancetta, egg, and parmesan cheese", "Pasta");
                Drink tea = new Drink("Iced Tea", 3.99, "Refreshing house-brewed iced tea with a hint of lemon", "Cold");
                Drink juice = new Drink("Fresh Orange Juice", 4.49, "Freshly squeezed oranges, no sugar added", "Cold");
                Dessert cake = new Dessert("Chocolate Cake", 6.99, "Rich triple-layer chocolate cake with ganache frosting", "Cake");
                Dessert tiramisu = new Dessert("Tiramisu", 7.99, "Classic Italian dessert with espresso-soaked ladyfingers and mascarpone", "Italian");
                menuRepo.saveAll(List.of(pizza, salad, salmon, pasta, tea, juice, cake, tiramisu));
            }

            if (tableRepo.count() == 0) {
                for (int i = 1; i <= 10; i++) tableRepo.save(new RestaurantTable(i, i <= 4 ? 2 : 4));
            }

            if (invRepo.count() == 0) {
                Inventory mainInv = new Inventory("General");
                mainInv.addItem("Tomato Sauce", 50, 2.50);
                mainInv.addItem("Mozzarella", 30, 4.00);
                invRepo.save(mainInv);
            }

            if (orderRepo.count() == 0) {
                List<Menu> allMenu = menuRepo.findAll();
                Menu pizza = allMenu.stream().filter(m -> m.getName().equals("Margherita Pizza")).findFirst().orElse(null);
                Menu tea = allMenu.stream().filter(m -> m.getName().equals("Iced Tea")).findFirst().orElse(null);
                Menu salmon = allMenu.stream().filter(m -> m.getName().equals("Grilled Salmon")).findFirst().orElse(null);
                Menu juice = allMenu.stream().filter(m -> m.getName().equals("Fresh Orange Juice")).findFirst().orElse(null);
                Menu pasta = allMenu.stream().filter(m -> m.getName().equals("Pasta Carbonara")).findFirst().orElse(null);
                Menu cake = allMenu.stream().filter(m -> m.getName().equals("Chocolate Cake")).findFirst().orElse(null);
                Menu salad = allMenu.stream().filter(m -> m.getName().equals("Caesar Salad")).findFirst().orElse(null);

                if (pizza != null && tea != null) {
                    Order o1 = new Order("CUST-001", 1);
                    o1.addItem(pizza); o1.addItem(tea); o1.calculateTotal();
                    o1.setOrderStatus(OrderStatus.PENDING);
                    orderRepo.save(o1);
                }
                if (salmon != null && juice != null) {
                    Order o2 = new Order("CUST-002", 3);
                    o2.addItem(salmon); o2.addItem(juice); o2.calculateTotal();
                    o2.setOrderStatus(OrderStatus.PREPARING);
                    orderRepo.save(o2);
                }
                if (pasta != null && cake != null) {
                    Order o3 = new Order("CUST-003", 5);
                    o3.addItem(pasta); o3.addItem(cake); o3.calculateTotal();
                    o3.setOrderStatus(OrderStatus.SERVED);
                    orderRepo.save(o3);
                }
                if (pizza != null && salad != null && tea != null) {
                    Order o4 = new Order("CUST-004", 2);
                    o4.addItem(pizza); o4.addItem(salad); o4.addItem(tea); o4.calculateTotal();
                    o4.setOrderStatus(OrderStatus.PAID);
                    o4.setPaymentStatus("PAID");
                    orderRepo.save(o4);
                }
            }

            System.out.println("=== RMS Data Initialization Complete ===");
        };
    }

    private <T extends Staff> void createOrUpdateStaff(StaffRepository repo, String username, String password, String department, double salary, Class<T> clazz, PasswordEncoder passwordEncoder) {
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
