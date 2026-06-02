# Restaurant Management System (RMS)
## An Object-Oriented Approach to Software Development

---

**Course:** Object-Oriented Programming  
**Project:** Restaurant Management System  
**Team Size:** 11 Members  
**Date:** June 2026  

---

# Table of Contents

1. [Introduction](#chapter-1-introduction)
2. [OOP Analysis & Design](#chapter-2-oop-analysis--design)
3. [OOP Concepts Applied](#chapter-3-oop-concepts-applied)
4. [System Architecture](#chapter-4-system-architecture)
5. [Implementation Details](#chapter-5-implementation-details)
6. [Testing & Results](#chapter-6-testing--results)
7. [Challenges & Lessons Learned](#chapter-7-challenges--lessons-learned)
8. [Conclusion & Future Work](#chapter-8-conclusion--future-work)
9. [Class Distribution for Team Members](#appendix-a-class-distribution-for-11-members)
10. [Complete Source Code Reference](#appendix-b-complete-source-code-reference)
11. [API Endpoint Documentation](#appendix-c-api-endpoint-documentation)

---

# Chapter 1: Introduction

## 1.1 Background of the Problem

Restaurants today face many challenges when running their daily operations. In a typical restaurant, staff members use pen and paper to take orders, the kitchen gets handwritten tickets, and the cashier calculates bills manually. This old-fashioned way of working causes many problems:

- **Orders get lost** when papers are misplaced
- **Long waiting times** because information travels slowly between the waiters, kitchen, and cashier
- **Billing mistakes** happen when humans calculate totals by hand
- **Inventory tracking** is difficult because nobody knows what ingredients are running low
- **No record keeping** means the manager cannot see what was sold or how much money was made

These problems make the restaurant lose money and frustrate customers. A computer system that automates these tasks can solve all these problems at once.

## 1.2 What is a Restaurant Management System (RMS)?

A Restaurant Management System (RMS) is a software application that helps restaurant staff manage their daily work. It replaces paper-based systems with a digital solution. The RMS we built handles:

- **User Accounts & Login:** Different staff members (Admin, Waiter, Chef, Cashier) can log in with their username and password
- **Menu Management:** Staff can view, add, edit, and remove menu items
- **Order Processing:** Waiters can take orders from customers, the kitchen can see what needs to be cooked, and the system tracks every order from start to finish
- **Payment Processing:** Cashiers can generate bills, accept payments (cash, card, or mobile), and print receipts
- **Table Management:** The system knows which tables are free and which are occupied
- **Reservations:** Customers can book tables in advance (walk-in or online)
- **Inventory Management:** The system tracks ingredients and supplies, and warns when stock is low
- **Kitchen Display:** Chefs see a live list of orders waiting to be cooked

## 1.3 Objectives of the System

We built this system with these goals:

1. **Automate manual tasks** so restaurant staff can focus on serving customers
2. **Reduce errors** by using a computer to calculate totals and track orders
3. **Provide role-based access** so each staff member only sees what they need
4. **Apply Object-Oriented Programming concepts** correctly and completely
5. **Create a user-friendly interface** that is easy to learn and use
6. **Build a scalable system** that can grow with the restaurant's needs

## 1.4 Scope of the System

### What the system DOES:
- Login and logout for Admin, Waiter, Chef, and Cashier roles
- Full menu CRUD (Create, Read, Update, Delete) operations
- Order creation, tracking, and status updates
- Kitchen order queue with live updates
- Payment processing with multiple methods
- Table assignment and management
- Reservation handling (walk-in and online)
- Inventory tracking with low-stock alerts
- Staff management (Admin only)

### What the system does NOT do:
- Process real credit card transactions (it simulates payments)
- Connect to external delivery services
- Handle payroll or employee scheduling
- Manage supplier orders automatically

## 1.5 Technologies Used

| Technology | Purpose |
|---|---|
| **Java 17** | Core programming language for OOP models |
| **Spring Boot 3** | Backend web framework for REST APIs |
| **Spring Data JPA** | Database access and object-relational mapping |
| **Spring Security** | Authentication and authorization |
| **JWT (JSON Web Tokens)** | Secure token-based login |
| **H2 Database / PostgreSQL** | Data storage |
| **HTML5, CSS3, JavaScript** | Frontend user interface |
| **Maven** | Build and dependency management |
| **BCrypt** | Password encryption |

---

**[IMAGE SPACE: Place a diagram showing the overall RMS ecosystem - users interacting with the system through web browsers connected to the Spring Boot backend which connects to the database]**

---

# Chapter 2: OOP Analysis & Design

## 2.1 Introduction to OOP Analysis

Before writing any code, we analyzed the restaurant's needs and designed the system using Object-Oriented principles. This means we identified:

- **Objects:** Things in the restaurant system (customers, menu items, orders, payments)
- **Classes:** Blueprints for creating objects (the `Customer` class creates customer objects)
- **Relationships:** How objects connect to each other (a Customer places an Order)
- **Behaviors:** What each object can do (an Order can calculate its total)

## 2.2 Use Case Diagram

A use case diagram shows who uses the system and what they can do.

```
                    +-------------------+
                    |   Restaurant RMS  |
                    +-------------------+
                    |                   |
        +-----------+-+              +--+-----------+
        |   Login      |              |   Logout      |
        +------+-------+              +------+--------+
               |                             |
    +----------+------+           +----------+------+
    |  Manage Menu    |           |  Take Order     |
    +-------+---------+           +-------+---------+
            |                             |
    +-------+---------+           +-------+---------+
    |  Process Payment|           |  Update Status  |
    +-----------------+           +-----------------+
```

**Actors (Users):**
- **Admin:** Full access - manages staff, menu, and all operations
- **Waiter:** Takes orders, assigns tables, serves food
- **Chef:** Views pending orders, marks items as cooked
- **Cashier:** Generates bills, processes payments, issues receipts

---

**[IMAGE SPACE: Place the full use case diagram with all actors and use cases]**

---

## 2.3 Class Diagram

The class diagram shows all the classes in our system and how they relate to each other. Here is the complete class hierarchy:

### Account Hierarchy (4 levels deep)
```
                    +-----------+
                    |  Account  |  (Base class - encapsulation)
                    +-----+-----+
                          |
            +-------------+-------------+
            |                           |
      +-----+-----+             +-------+------+
      |  Customer  |             |    Staff     |  (Abstract)
      +------------+             +-------+------+
                                        |
                    +-------------------+-------------------+
                    |                   |                   |
              +-----+-----+       +-----+-----+       +----+------+
              |  Manager   |       |   Chef    |       |  Cashier  |
              +------------+       +-----------+       +-----------+
                                        |
                                  +-----+------+
                                  |   waiter   |
                                  +------------+
```

### Menu Hierarchy
```
            +-----------+
            |    menu   |  (Abstract base)
            +-----+-----+
                  |
      +-----------+-----------+-----------+
      |           |           |           |
  +---+----+  +---+----+  +---+----+  +---+----+
  |  Food   |  |  Drink  |  |Dessert |  |MenuItem|
  +---------+  +---------+  +--------+  +--------+
```

### Payment Hierarchy
```
            +-----------+
            |  Payment  |  (Abstract base)
            +-----+-----+
                  |
          +-------+-------+
          |               |
  +-------+------+  +------+-------+
  |OfflinePayment|  |OnlinePayment |
  +--------------+  +--------------+
```

### Reservation Hierarchy
```
            +-------------+
            |  Rservation |  (Abstract base)
            +------+------+
                   |
          +--------+--------+
          |                 |
  +-------+-------+  +------+-------+
  |OfflineReserv. |  |OnlineReserv. |
  +---------------+  +--------------+
```

### Inventory Hierarchy
```
            +-------------+
            |  Inventory  |  (Base class)
            +------+------+
                   |
      +------------+------------+
      |            |            |
  +---+----+  +---+----+  +----+----+
  | Class2  |  | Class3  |  | Class4  |
  | (Food)  |  |(Beverage)|  |(Supply) |
  +---------+  +---------+  +---------+
```

### Other Key Classes
- **order:** Manages the order lifecycle (items, totals, status)
- **Table:** Represents a physical table in the restaurant
- **Class1:** Main driver class that runs all demonstrations

---

**[IMAGE SPACE: Place the complete UML class diagram showing all classes and their relationships]**

---

## 2.4 Sequence Diagrams

### Order Flow Sequence
```
Customer    Waiter        Chef        Cashier
   |          |            |            |
   |--order-->|            |            |
   |          |--update--->|            |
   |          |            |--cook----->|
   |          |<--serve----|            |
   |          |            |            |
   |          |            |---pay----->|
   |          |            |            |
```

### Payment Flow Sequence
```
Waiter      Cashier     PaymentSystem
   |           |            |
   |--bill---->|            |
   |           |--process-->|
   |           |<--confirm--|
   |<--receipt-|            |
```

---

**[IMAGE SPACE: Place sequence diagrams for order flow and payment flow]**

---

## 2.5 Note on Semester 1 Work

The analysis phase (use case diagrams, initial class diagrams, and sequence diagrams) was completed during the first semester of our OOP course. In the second semester, we implemented all the code, added the Spring Boot backend, built the web frontend, and connected everything together.

---

# Chapter 3: OOP Concepts Applied
## *(Core Chapter — 7 pages)*

This chapter is the heart of our report. We explain each OOP concept, show how we used it in our code, and provide actual code examples with line numbers.

---

## 3.1 Encapsulation

### What is Encapsulation?

Encapsulation means keeping data (variables) private and only allowing access through public methods (getters and setters). This protects the data from being changed in unexpected ways. Think of it like a bank account — you cannot just walk into the vault and take money. You must go through the teller (getter) or fill out a form (setter) first.

### How We Implemented Encapsulation

Every class in our system uses private fields with public getters and setters. The setters include **validation logic** that checks if the new value is valid before accepting it.

### Example 1: Account.java (lines 6-10, 31-47)

```java
// File: rmm/Account.java, Lines 6-10
public class Account {
    private int id;           // Private field - cannot be accessed directly
    private String username;  // Private field
    private String password;  // Private field
    private static int idCounter = 1;
    private static List<Account> allAccounts = new ArrayList<>();
```

The fields `id`, `username`, and `password` are marked as `private`. This means no other class can change them directly. To access them, you must use the public getters and setters.

```java
// File: rmm/Account.java, Lines 31-47
public void setUsername(String username) {
    if (username == null || username.trim().isEmpty()) {
        throw new IllegalArgumentException("Username cannot be empty");
    }
    this.username = username;
}

public void setPassword(String password) {
    if (password == null || password.length() < 4) {
        throw new IllegalArgumentException("Password must be at least 4 characters");
    }
    this.password = password;
}
```

The setter `setUsername()` checks if the username is empty. The setter `setPassword()` checks if the password is at least 4 characters long. If validation fails, it throws an error. This prevents bad data from entering the system.

### Example 2: menu.java (lines 44-48)

```java
// File: rmm/menu.java, Lines 44-48
public void setPrice(double price) {
    if (price < 0) {
        throw new IllegalArgumentException("Price cannot be negative");
    }
    this.price = price;
}
```

The menu system rejects negative prices. A restaurant should never have items with negative prices, so encapsulation prevents this error.

### Example 3: Payment.java (lines 32-36)

```java
// File: rmm/Payment.java, Lines 32-36
public void setAmount(double amount) {
    if (amount <= 0) {
        throw new IllegalArgumentException("Payment amount must be positive");
    }
    this.amount = amount;
}
```

Payments must have positive amounts. This prevents someone from processing a payment of $0 or a negative amount.

### Protecting Collections

We also protect lists by returning unmodifiable versions:

```java
// File: rmm/Account.java, Lines 67-69
public static List<Account> getAllAccounts() {
    return Collections.unmodifiableList(allAccounts);
}
```

This returns a list that other classes can read but cannot modify. If someone tries to add or remove items from this list, Java will throw an error.

---

**[IMAGE SPACE: Place a diagram showing the encapsulation concept - private fields with public getter/setter methods acting as gatekeepers]**

---

## 3.2 Inheritance

### What is Inheritance?

Inheritance allows a class to use the properties and methods of another class. The **parent class** (also called superclass) contains common code. The **child class** (also called subclass) inherits that code and adds its own specific features.

Think of inheritance like a family tree. A parent has certain traits (eye color, height), and children inherit those traits while also having their own unique traits.

### Inheritance Hierarchy 1: Account → Customer, Staff → Manager/Chef/Waiter/Cashier

This is our deepest hierarchy with 4 levels:

```
Level 1: Account        (Base - login, basic info)
Level 2: Staff          (Extends Account - department, salary)
Level 3: Manager        (Extends Account - manages other staff)
         Chef           (Extends Staff - kitchen operations)
         Cashier        (Extends Staff - payment processing)
Level 4: waiter         (Extends Staff - table service)
```

**Code for Customer.java (line 4):**
```java
// File: rmm/Customer.java, Line 4
public class Customer extends Account {
```

**Code for Chef.java (line 4):**
```java
// File: rmm/Chef.java, Line 4
public class Chef extends Staff {
```

**Code for waiter.java (line 4):**
```java
// File: rmm/waiter.java, Line 4
public class waiter extends Staff {
```

When `Customer` extends `Account`, the `Customer` class automatically gets:
- The `id`, `username`, and `password` fields
- The `login()` method
- The `checkInfos()` method
- The `toString()` method

The `Customer` class then adds its own features:
- `customerID`, `name`, `phone` fields
- `orderHistory` list
- `placeOrder()` method
- `viewOrderStatus()` method

### Inheritance Hierarchy 2: menu → Food / Drink / Deserted

```java
// File: rmm/Food.java, Line 4
public class Food extends menu {}

// File: rmm/Drink.java, Line 4
public class Drink extends menu {}

// File: rmm/Deserted.java, Line 4
public class Deserted extends menu {}
```

The abstract `menu` class provides common properties (name, price, description, availability). Each subclass adds specific properties:
- **Food:** foodType, portionSize, isSpicy
- **Drink:** drinkType, sugarLevel, isIced
- **Deserted:** sugary, dessertType

### Inheritance Hierarchy 3: Payment → OfflinePayment / Onlinepayment

```java
// File: rmm/OfflinePayment.java, Line 4
public class OfflinePayment extends Payment {}

// File: rmm/Onlinepayment.java, Line 4
public class Onlinepayment extends Payment {}
```

### Inheritance Hierarchy 4: Rservation → OfflineReservation / onlineReservation

```java
// File: rmm/OfflineReservation.java, Line 4
public class OfflineReservation extends Rservation {}

// File: rmm/onlineReservation.java, Line 4
public class onlineReservation extends Rservation {}
```

### Inheritance Hierarchy 5: Inventory → Class2 / Class3 / Class4

```java
// File: rmm/Class2.java, Line 4
public class Class2 extends Inventory {}

// File: rmm/Class3.java, Line 4
public class Class3 extends Inventory {}

// File: rmm/Class4.java, Line 4
public class Class4 extends Inventory {}
```

### Benefits of Using Inheritance

1. **Code Reuse:** Common code is written once in the parent class and used by all children
2. **Organization:** Related classes are grouped together logically
3. **Maintenance:** Fixing a bug in the parent class fixes it in all children
4. **Extensibility:** New subclasses can be added without changing existing code

---

**[IMAGE SPACE: Place the full inheritance hierarchy tree diagram showing all parent-child relationships]**

---

## 3.3 Polymorphism

### What is Polymorphism?

Polymorphism means "many forms." It allows different classes to be treated as the same type. For example, a `Manager` can call `addStaff()` with any type of `Staff` — a `Chef`, a `Cashier`, or a `waiter`. They are all treated as `Staff` even though they have different behaviors.

There are two types of polymorphism:
1. **Method Overriding:** A child class changes the behavior of a parent method
2. **Method Overloading:** A class has multiple methods with the same name but different parameters

### Polymorphism Example 1: Staff subclasses override checkInfos()

```java
// File: rmm/Customer.java, Lines 78-82
@Override
public void checkInfos() {
    super.checkInfos();  // Calls Account's version first
    System.out.println("[Customer] Name: " + name + ", Phone: " + phone + ", Orders: " + orderHistory.size());
}
```

The `@Override` annotation tells Java that this method replaces the parent's version. `Customer.checkInfos()` calls the parent's version with `super.checkInfos()` and then adds customer-specific information.

### Polymorphism Example 2: Manager.addStaff() accepts any Staff type

```java
// File: rmm/Manager.java, Lines 30-40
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
```

The parameter type is `Staff` (the parent class), but you can pass any subclass:
```java
manager.addStaff(new Chef("chef_mario", "chef123", 3500.00));    // Chef is a Staff
manager.addStaff(new Cashier("sarah_cash", "cash123", 2500.00)); // Cashier is a Staff
manager.addStaff(new waiter("john_wait", "wait123", 2200.00));   // waiter is a Staff
```

This is polymorphism in action. The method works with any `Staff` type.

### Polymorphism Example 3: order.addItem() accepts any menu type

```java
// File: rmm/order.java, Lines 56-69
public void addItem(menu item) {
    try {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        if (!item.isAvailable()) {
            throw new IllegalStateException("Item '" + item.getName() + "' is not available");
        }
        items.add(item);
        System.out.println("[Order] Added " + item.getName() + " to Order #" + orderId);
    } catch (Exception e) {
        System.out.println("[Order] Error adding item: " + e.getMessage());
    }
}
```

An order can contain any menu type — Food, Drink, or Deserted. They are all treated as `menu` objects.

### Polymorphism Example 4: Cashier.issueReceipt() accepts any Payment type

```java
// File: rmm/Cashier.java, Lines 36-50
public void issueReceipt(Payment payment) {
    try {
        if (payment == null) {
            throw new IllegalArgumentException("Payment cannot be null");
        }
        processedPayments.add(payment);
        System.out.println("[Cashier] === RECEIPT ===");
        System.out.println("[Cashier] Payment ID: " + payment.getPaymentId());
        System.out.println("[Cashier] Amount: $" + String.format("%.2f", payment.getAmount()));
        System.out.println("[Cashier] Method: " + payment.getPaymentType());  // Polymorphic call!
        System.out.println("[Cashier] ===============");
    } catch (Exception e) {
        System.out.println("[Cashier] Error issuing receipt: " + e.getMessage());
    }
}
```

When `payment.getPaymentType()` is called, Java determines at runtime which version to use:
- If the payment is `OfflinePayment`, it returns `"OFFLINE - CASH"` or `"OFFLINE - CARD"`
- If the payment is `Onlinepayment`, it returns `"ONLINE - PayPal"` or `"ONLINE - Credit Card"`

### Method Overloading: Multiple Constructors

Method overloading means having multiple methods (or constructors) with the same name but different parameters.

```java
// File: rmm/Account.java, Lines 12-21
public Account() {
    this.id = idCounter++;
    allAccounts.add(this);
}

public Account(String username, String password) {
    this();  // Calls the no-arg constructor
    this.username = username;
    this.password = password;
}
```

The first constructor takes no arguments (creates a blank account). The second constructor takes username and password. Java knows which one to call based on the arguments you pass.

---

**[IMAGE SPACE: Place a diagram showing polymorphism - one method call behaving differently for different object types]**

---

## 3.4 Abstraction

### What is Abstraction?

Abstraction means hiding complex implementation details and showing only the essential features to the user. An abstract class cannot be instantiated directly — you must create a subclass and implement the abstract methods.

Think of a TV remote control. You press the "volume up" button, but you don't need to understand how the remote sends infrared signals to the TV. The complex details are abstracted away.

### Abstract Class 1: menu (abstract getCategory())

```java
// File: rmm/menu.java, Line 67
public abstract String getCategory();
```

The `menu` class declares `getCategory()` as abstract but does NOT implement it. Each subclass must implement it:

```java
// File: rmm/Food.java, Lines 50-53
@Override
public String getCategory() {
    return "FOOD";
}

// File: rmm/Drink.java, Lines 51-54
@Override
public String getCategory() {
    return "DRINK";
}

// File: rmm/Deserted.java, Lines 37-40
@Override
public String getCategory() {
    return "DESSERT";
}
```

This forces every menu item to have a category. The system uses this in the `toString()` method:

```java
// File: rmm/menu.java, Lines 81-84
@Override
public String toString() {
    return getCategory() + "{id='" + menuID + "', name='" + name + "', price=$" + 
           String.format("%.2f", price) + ", available=" + available + "}";
}
```

The `toString()` method calls `getCategory()` which behaves differently depending on the actual type of the object.

### Abstract Class 2: Payment (abstract getPaymentType(), process())

```java
// File: rmm/Payment.java, Lines 43-45
public abstract String getPaymentType();
public abstract void process();
```

**OfflinePayment implementation (rmm/OfflinePayment.java, lines 22-37):**
```java
@Override
public String getPaymentType() {
    return "OFFLINE - " + paymentMethod;
}

@Override
public void process() {
    try {
        System.out.println("[OfflinePayment] Processing $" + String.format("%.2f", amount) + 
                          " via " + paymentMethod);
        this.status = "COMPLETED";
        System.out.println("[OfflinePayment] Payment #" + paymentId + " completed");
    } catch (Exception e) {
        System.out.println("[OfflinePayment] Error processing payment: " + e.getMessage());
        this.status = "FAILED";
    }
}
```

**Onlinepayment implementation (rmm/Onlinepayment.java, lines 28-42):**
```java
@Override
public String getPaymentType() {
    return "ONLINE - " + platform;
}

@Override
public void process() {
    try {
        System.out.println("[OnlinePayment] Processing $" + String.format("%.2f", amount) + 
                          " via " + platform);
        confirmPayment();
    } catch (Exception e) {
        System.out.println("[OnlinePayment] Error processing payment: " + e.getMessage());
        this.status = "FAILED";
    }
}
```

### Abstract Class 3: Rservation (abstract confirmReservation())

```java
// File: rmm/Rservation.java, Line 63
public abstract void confirmReservation();
```

**OfflineReservation implementation (rmm/OfflineReservation.java, lines 37-52):**
```java
@Override
public void confirmReservation() {
    try {
        if (customerName == null || customerName.isEmpty()) {
            throw new IllegalArgumentException("Customer name is required");
        }
        if (date == null || time == null) {
            throw new IllegalArgumentException("Date and time are required");
        }
        this.status = "CONFIRMED";
        System.out.println("[OfflineReservation] Reservation #" + reservationId + 
                          " confirmed for " + customerName);
    } catch (Exception e) {
        System.out.println("[OfflineReservation] Confirmation failed: " + e.getMessage());
        this.status = "FAILED";
    }
}
```

**onlineReservation implementation (rmm/onlineReservation.java, lines 39-54):**
```java
@Override
public void confirmReservation() {
    try {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }
        this.status = "CONFIRMED";
        System.out.println("[OnlineReservation] Reservation #" + reservationId + 
                          " confirmed. Ref: " + bookingReference);
    } catch (Exception e) {
        System.out.println("[OnlineReservation] Confirmation failed: " + e.getMessage());
        this.status = "FAILED";
    }
}
```

---

**[IMAGE SPACE: Place a diagram showing abstraction - abstract classes with their concrete implementations]**

---

## 3.5 Exception Handling

### What is Exception Handling?

Exception handling allows a program to deal with errors gracefully instead of crashing. In Java, we use `try-catch` blocks:
- The `try` block contains code that might cause an error
- The `catch` block handles the error if it occurs

### How We Implemented Exception Handling

Every method in our system that could fail is wrapped in a try-catch block. Here is a typical pattern:

```java
// File: rmm/Manager.java, Lines 30-40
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
```

This pattern is used in almost every file in the project. Benefits:
- The program never crashes from invalid input
- Users see helpful error messages instead of technical stack traces
- The system continues running even if one operation fails

### Input Validation

We also validate input data before using it:

```java
// Account.java: Password must be at least 4 characters
if (password == null || password.length() < 4) {
    throw new IllegalArgumentException("Password must be at least 4 characters");
}

// menu.java: Price cannot be negative
if (price < 0) {
    throw new IllegalArgumentException("Price cannot be negative");
}

// Table.java: Capacity must be positive
if (capacity <= 0) {
    throw new IllegalArgumentException("Capacity must be positive");
}
```

In the Spring Boot backend, we use a `GlobalExceptionHandler` (rms/.../exception/GlobalExceptionHandler.java) that catches all exceptions and returns proper HTTP error responses:

```java
// GlobalExceptionHandler.java
@ExceptionHandler(ResourceNotFoundException.class)
public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex) {
    ErrorResponse error = new ErrorResponse(
        HttpStatus.NOT_FOUND.value(),
        ex.getMessage(),
        LocalDateTime.now()
    );
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
}
```

---

## 3.6 Collections Framework

### What are Collections?

Collections are data structures that store groups of objects. Java provides many collection types including:
- **ArrayList:** An ordered list that can grow and shrink
- **HashMap:** Key-value pairs for fast lookups
- **HashSet:** A set of unique items

### How We Used Collections

**ArrayList for storing accounts (Account.java, line 10):**
```java
private static List<Account> allAccounts = new ArrayList<>();
```

**ArrayList for storing menu items (order.java, line 17):**
```java
private List<menu> items;
```

**HashMap for inventory tracking (Inventory.java, lines 8-9):**
```java
protected Map<String, Integer> stockItems;    // Item name → Quantity
protected Map<String, Double> stockPrices;     // Item name → Price
```

**Unmodifiable lists for encapsulation (Account.java, line 68):**
```java
public static List<Account> getAllAccounts() {
    return Collections.unmodifiableList(allAccounts);
}
```

---

## 3.7 Static Members

### What are Static Members?

Static members belong to the **class itself**, not to individual objects. All objects share the same static variable. Static members are useful for things like counters and shared lists.

### How We Used Static Members

**Auto-increment ID counter (Account.java, line 9):**
```java
private static int idCounter = 1;
```
Every time a new `Account` is created, the counter increments. This ensures every account has a unique ID.

**Global account list (Account.java, line 10):**
```java
private static List<Account> allAccounts = new ArrayList<>();
```
All accounts are stored in one shared list that can be accessed from anywhere.

**Same pattern in other classes:**
```java
// menu.java, Line 11
private static int idCounter = 1;

// Payment.java, Line 9
private static int idCounter = 1;

// order.java, Line 13
private static int idCounter = 1;

// Rservation.java, Line 11
private static int idCounter = 1;
```

Each class has its own counter so IDs are unique within each type.

---

## 3.8 Method Overloading

Multiple constructors with different parameters:

```java
// Account.java, Lines 12-21
public Account() { ... }                          // No parameters
public Account(String username, String password) { ... }  // Two parameters

// order.java, Lines 15-27
public order() { ... }                            // No parameters  
public order(String customerId, int tableNumber) { ... }  // Two parameters

// menu.java, Lines 13-23
public menu() { ... }                             // No parameters
public menu(String name, double price, String description) { ... }  // Three parameters
```

---

## 3.9 toString() Override

Every class overrides `toString()` to provide a meaningful description:

```java
// Account.java, Lines 72-74
@Override
public String toString() {
    return "Account{id=" + id + ", username='" + username + "'}";
}

// order.java, Lines 138-140
@Override
public String toString() {
    return "Order{id=" + orderId + ", customer='" + customerId + 
           "', status='" + orderStatus + "', total=$" + 
           String.format("%.2f", total) + "}";
}

// menu.java, Lines 82-84
@Override
public String toString() {
    return getCategory() + "{id='" + menuID + "', name='" + name + 
           "', price=$" + String.format("%.2f", price) + 
           ", available=" + available + "}";
}
```

---

**[IMAGE SPACE: Place a summary table infographic showing all OOP concepts mapped to code examples]**

---

# Chapter 4: System Architecture

## 4.1 Overall Architecture

Our RMS uses a **three-tier architecture**:

```
+-----------+      +-----------+      +-----------+
|  Browser  | <--> |  REST API | <--> | Database  |
| (Frontend)|      | (Backend) |      | (H2/PGSQL)|
+-----------+      +-----------+      +-----------+
```

**Frontend (Browser):** HTML, CSS, and JavaScript — runs in the user's browser
**Backend (REST API):** Spring Boot Java application — runs on a server
**Database:** H2 (development) or PostgreSQL (production) — stores all data

## 4.2 Frontend Architecture

The frontend is organized into these folders:

```
rms/
  index.html           - Main entry point
  css/styles.css       - All styling
  js/
    router.js          - Page navigation (SPA router)
    types/models.js    - Authentication model
    data/mockData.js   - Sample data for testing
    components/ui.js   - Reusable UI components
    layouts/
      appLayout.js     - Sidebar + topbar layout
    pages/
      allPages.js      - All page components
```

### Key Frontend Features:
- **Single Page Application (SPA):** Navigation happens without page reloads
- **Role-based UI:** Different menu items appear based on the user's role
- **8 Pages:** Login, Dashboard, Menu, Create Order, Orders, Kitchen, Payments, Users
- **Responsive Design:** Works on desktop and tablet
- **Status Badges:** Color-coded (pending=orange, preparing=blue, served=green, paid=gray)

### How the Router Works (rms/js/router.js):
The router intercepts navigation clicks and shows/hides pages dynamically. It uses `hash-based routing` where the URL changes like `index.html#dashboard`.

---

**[IMAGE SPACE: Place a screenshot of the login page]**

---

## 4.3 Backend Architecture

The backend follows a **layered architecture**:

```
rms/src/main/java/com/rms/
  controller/    - REST API endpoints
  service/       - Business logic
  repository/    - Database access
  model/         - JPA entities (data models)
  dto/           - Data Transfer Objects
  security/      - JWT authentication
  config/        - Application configuration
  exception/     - Error handling
  enums/         - Constants (OrderStatus, PaymentMethod, Role)
```

### Request Flow:
```
Browser Request
      ↓
  [Controller] - Receives HTTP request, validates input
      ↓
  [Service]    - Business logic, validation, calculations
      ↓
  [Repository] - Database queries (Spring Data JPA)
      ↓
  [Database]   - H2/PostgreSQL
      ↓
  Response goes back up through the layers
```

---

**[IMAGE SPACE: Place architecture diagram showing the request flow]**

---

## 4.4 How OOP Models Connect to the Backend

The classes in `rmm/` (our Semester 1 OOP work) were reused as JPA entities in the Spring Boot backend under `rms/src/main/java/com/rms/model/`. The backend versions include JPA annotations:

```java
// Pure OOP version (rmm/Account.java)
public class Account {
    private int id;
    private String username;
    private String password;
    // ...
}

// JPA entity version (rms/model/Account.java)
@MappedSuperclass
public abstract class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String username;
    
    @Column(nullable = false)
    private String password;
    // ...
}
```

The JPA versions add:
- `@Entity` - Marks the class as a database table
- `@Id` - Marks the primary key
- `@GeneratedValue` - Auto-generates IDs
- `@Column` - Database column configuration
- `@ManyToOne`, `@OneToMany` - Database relationships
- `@Inheritance` - Maps inheritance hierarchies to tables

---

## 4.5 API Endpoints

| Method | Endpoint | Purpose | Access |
|---|---|---|---|
| POST | `/api/auth/login` | User login (returns JWT token) | Public |
| POST | `/api/auth/register` | Register new customer | Public |
| GET | `/api/menu` | List all menu items | Public |
| GET | `/api/menu?available=true` | List available items only | Public |
| GET | `/api/menu/{id}` | Get one menu item | Public |
| POST | `/api/menu` | Create new menu item | Admin |
| PUT | `/api/menu/{id}` | Update menu item | Admin |
| DELETE | `/api/menu/{id}` | Delete menu item | Admin |
| POST | `/api/orders` | Create new order | Waiter, Admin |
| GET | `/api/orders` | List all orders | Staff |
| GET | `/api/orders?status=PREPARING` | Filter by status | Staff |
| GET | `/api/orders/{id}` | Get one order | Staff |
| PUT | `/api/orders/{id}/status` | Update order status | Staff |
| POST | `/api/payments` | Process payment | Cashier, Admin |
| GET | `/api/payments` | List payments | Staff |
| GET | `/api/users` | List all users | Admin |
| POST | `/api/users/staff` | Create staff member | Admin |

---

**[IMAGE SPACE: Place a table of API endpoints with descriptions]**

---

# Chapter 5: Implementation Details

## 5.1 Authentication & Roles

### Login Flow

The login system works in three layers:

**1. Frontend (JavaScript):** The login page collects email and password, sends them to the backend API, and stores the returned JWT token.

**2. Backend (Spring Boot):** The `AuthController` receives the login request, the `AuthService` checks credentials against the database, and if valid, generates a JWT token containing the username and role.

**3. Security:** The `JwtAuthenticationFilter` intercepts every subsequent request, validates the JWT token, and sets the user's security context.

### Role-Based Behavior

Each role has different permissions:

| Role | Can Do |
|---|---|
| **Admin** | Everything — manage menu, orders, payments, users, kitchen |
| **Waiter** | Create orders, update order status, view menu |
| **Chef** | View kitchen queue, mark orders as prepared |
| **Cashier** | Process payments, view order history |

The JavaScript frontend checks the user's role and shows/hides navigation items accordingly:

```javascript
// From appLayout.js
const items = [
    { id: "users", label: "Users", roles: ["Admin"] },           // Only Admin sees this
    { id: "createOrder", label: "New Order", roles: ["Waiter", "Admin"] },
    { id: "kitchen", label: "Kitchen", roles: ["Chef", "Admin"] },
    { id: "payment", label: "Payments", roles: ["Cashier", "Admin"] },
];
```

---

## 5.2 Menu Management

### Class Hierarchy

The menu system uses a 4-class hierarchy:

```
menu (abstract base class)
  ├── Food    (Italian, Salad, Seafood, etc.)
  ├── Drink   (Cold, Hot, with sugar levels)
  └── Deserted (Cake, Italian, with sugary option)
```

### Key Features

- Each item has a unique ID (auto-generated), name, price, description, and availability status
- Prices cannot be negative (enforced by encapsulation)
- Items can be marked as unavailable (e.g., "Garlic Bread" is out of stock)
- The `MenuItem.java` class provides a flat alternative without inheritance

### MenuItem.java (Flat Alternative)

```java
public class MenuItem {
    private String itemId;
    private String name;
    private double price;
    private String category;
}
```

This simpler class is used when inheritance is not needed.

---

## 5.3 Order Processing

### Full Order Lifecycle

The order system manages the complete journey of a customer's meal:

```
1. TAKING THE ORDER
   Waiter greets customer, takes their food/drink choices
   → Creates an order object with items
   
2. KITCHEN PREPARATION  
   Chef receives the order in the kitchen queue
   → Updates order status to "PREPARING"
   → Cooks the food items
   
3. SERVING
   Waiter picks up the prepared food
   → Updates status to "SERVED"
   → Delivers to the customer's table
   
4. PAYMENT
   Cashier generates the bill
   → Customer pays (cash, card, or mobile)
   → Status becomes "PAID"
```

### Code: order.java

The `order` class (141 lines) is one of our largest classes. It manages:

```java
// Core fields
private int orderId;           // Unique order ID
private String customerId;     // Who placed the order
private int tableNumber;       // Where the customer is sitting
private List<menu> items;      // What was ordered
private double total;          // Total cost
private String orderStatus;    // PENDING → PREPARING → READY → SERVED → PAID
private String paymentStatus;  // UNPAID or PAID

// Key methods
public void addItem(menu item)       // Add item to order
public void removeItem(menu item)    // Remove item from order
public double calculateTotal()       // Sum up all item prices
public void displayOrder()           // Print full order details
```

---

## 5.4 Payment System

### Payment Hierarchy

```
Payment (abstract base)
  ├── OfflinePayment (CASH, CARD — in-person payment)
  └── Onlinepayment (PayPal, Credit Card — digital payment)
```

### How Payment Works

**Step 1:** The cashier generates a bill using `generateBills(order)`:
```java
public double generateBills(order order) {
    double total = order.calculateTotal();
    System.out.println("[Cashier] Bill generated - Total: $" + total);
    return total;
}
```

**Step 2:** The customer chooses a payment method:
- **Offline (Cash/Card):** Customer pays at the counter
- **Online (PayPal/etc.):** Customer pays through a digital platform

**Step 3:** The cashier calls `processPayment(order, payment)`:
```java
public void processPayment(order order, Payment payment) {
    double bill = generateBills(order);
    if (Math.abs(payment.getAmount() - bill) > 0.01) {
        throw new IllegalArgumentException("Payment amount does not match bill");
    }
    payment.process();
    issueReceipt(payment);
    order.setPaymentStatus("PAID");
}
```

**Step 4:** A receipt is printed with payment details.

---

## 5.5 Reservation System

### Reservation Hierarchy

```
Rservation (abstract base)
  ├── OfflineReservation (walk-in customer)
  └── onlineReservation (email booking)
```

### Walk-in Reservation (OfflineReservation)

A customer arrives at the restaurant without booking. The host:
1. Creates an `OfflineReservation` with the customer's name and phone
2. Assigns an available table
3. Confirms the reservation

```java
OfflineReservation walkIn = new OfflineReservation("2026-05-20", "19:00", 4, "Bob", "555-0200");
walkIn.create();  // Creates and confirms
```

### Online Reservation (onlineReservation)

A customer books online through email:
1. Checks availability for the requested date and time
2. Creates a reservation with a booking reference number
3. Optionally pays a deposit
4. Confirms the reservation

```java
onlineReservation onlineBook = new onlineReservation("2026-05-21", "20:00", 2, "bob@email.com");
onlineBook.checkAvailability("2026-05-21", "20:00");
onlineBook.confirmReservation();
```

---

## 5.6 Inventory Management

### Inventory Hierarchy

```
Inventory (base)
  ├── Class2 (Food Ingredients — Tomato Sauce, Mozzarella, Salmon)
  ├── Class3 (Beverages — Coffee Beans, Milk)
  └── Class4 (Supplies — Dish Soap, Napkins)
```

### Key Features

- **Stock Tracking:** Each inventory category tracks item quantities and prices
- **Low-Stock Alerts:** The `checkLowStock(threshold)` method warns when items are running low
- **Full CRUD:** Items can be added, removed, and updated

### Code: checkLowStock()

```java
public void checkLowStock(int threshold) {
    System.out.println("[Inventory] Items below threshold (" + threshold + "):");
    for (Map.Entry<String, Integer> entry : stockItems.entrySet()) {
        if (entry.getValue() < threshold) {
            System.out.println("  WARNING: " + entry.getKey() + 
                              " - Only " + entry.getValue() + " left");
        }
    }
}
```

---

**[IMAGE SPACE: Place screenshots of each major feature — order flow, payment, kitchen view]**

---

# Chapter 6: Testing & Results

## 6.1 Console Output Testing

The main driver class (`Class1.java`) runs all features of the system in sequence:

```
========================================
  RESTAURANT MANAGEMENT SYSTEM (RMS)
========================================

--- Initializing RMS ---
System initialized with:
  - 10 tables
  - 7 menu items
  - 4 staff members
  - 5 inventory items

--- Account & Login Demo ---
[Account] Login successful for admin
[Account] Login failed for hacker

--- Menu Catalog ---
Food{id='ITEM-1', name='Margherita Pizza', price=$12.99}
Drink{id='ITEM-4', name='Iced Tea', price=$3.99}
Dessert{id='ITEM-6', name='Chocolate Cake', price=$6.99}

--- Order Flow Demo ---
[Waiter] Customer Alice seated at Table 1
[Order] Added Margherita Pizza to Order #1
[Chef] Order #1 added to kitchen queue
[Chef] Cooking order #1
[Waiter] Serving Order #1 to Table 1

--- Payment Demo ---
[OfflinePayment] Processing $23.97 via CASH
[Cashier] === RECEIPT ===
[Cashier] Payment ID: 1
[Cashier] Amount: $23.97
[Cashier] Method: OFFLINE - CASH

--- Reservation Demo ---
[OfflineReservation] Creating walk-in reservation for Bob Smith
[OnlineReservation] Slot is available
[OnlineReservation] Reservation confirmed. Ref: BOOK-...

--- Inventory Demo ---
[Inventory] Items below threshold (25):
  WARNING: Mozzarella - Only 30 left (after Tomato Sauce at 50)
```

---

**[IMAGE SPACE: Place a screenshot of the full console output from Class1.java]**

---

## 6.2 Web UI Screenshots

The web interface includes these pages:

### Login Page
- Clean login form with email and password fields
- Lists demo account credentials for easy testing

### Dashboard
- 4 stat cards: Total Orders, Pending Orders, Revenue, Menu Items
- Quick action buttons based on user role
- Recent orders table

### Menu Page
- Table showing all menu items with price and availability
- Filter by category buttons
- Add/Edit/Disable functionality
- Validation on forms

### Create Order Page
- Two-panel layout: menu items on left, cart on right
- Quantity selector with +/- buttons
- Table number input
- Total calculation

### Orders Page
- Filter by status (All, Pending, Preparing, Served, Paid)
- Action buttons to update status
- Color-coded status badges

### Kitchen Page
- Card-based layout showing pending and preparing orders
- Count of pending/preparing orders
- "Start Preparing" and "Mark Served" buttons

### Payment Page
- Orders ready for payment
- Payment modal with bill breakdown
- Payment method selection
- Recent payments history

### User Management Page (Admin only)
- Table of all users with roles
- Add/Edit/Delete user functionality
- Role assignment

---

**[IMAGE SPACE: Place screenshots of each web page — login, dashboard, menu, orders, kitchen, payment, users]**

---

## 6.3 Test Scenarios

We tested these scenarios to verify the system works correctly:

### Scenario 1: Successful Login
- **Input:** email=admin@rms.com, password=admin123
- **Expected:** Login successful, redirect to dashboard
- **Result:** ✓ Passed

### Scenario 2: Failed Login
- **Input:** email=admin@rms.com, password=wrongpassword
- **Expected:** Error message "Invalid email or password"
- **Result:** ✓ Passed

### Scenario 3: Menu CRUD
- **Create:** Added "Garlic Bread" → Success
- **Read:** Listed all 10 menu items → Success
- **Update:** Changed price of Pizza from $12.99 to $13.99 → Success
- **Delete:** Removed "Bruschetta" → Success

### Scenario 4: Full Order Flow
- Waiter creates order with Pizza + Iced Tea
- Chef sees order in kitchen, starts preparing
- Chef marks as cooked
- Waiter serves to table
- Cashier processes payment
- Status: pending → preparing → served → paid ✓

### Scenario 5: Payment Validation
- **Input:** Payment amount $20.00 for bill of $23.97
- **Expected:** Error "Payment amount does not match bill"
- **Result:** ✓ Passed

### Scenario 6: Inventory Low-Stock Alert
- Set threshold to 25
- System correctly identified "Mozzarella" (qty: 30) and "Salmon Fillet" (qty: 20) as below threshold

---

## 6.4 Edge Cases Handled

| Edge Case | How We Handle It |
|---|---|
| **Null inputs** | Every method checks for null and throws IllegalArgumentException |
| **Negative prices** | setPrice() rejects negative values |
| **Empty usernames** | setUsername() rejects empty strings |
| **Short passwords** | setPassword() requires minimum 4 characters |
| **Occupied tables** | assignTable() checks isFree() before assigning |
| **Amount mismatch** | processPayment() compares bill to payment amount |
| **Unavailable items** | addItem() checks isAvailable() before adding to order |
| **Already cancelled** | cancelReservation() checks if already cancelled |
| **Empty order list** | displayOrder() shows helpful message |
| **Invalid sugar level** | setSugarLevel() validates against allowed values |

---

# Chapter 7: Challenges & Lessons Learned

## 7.1 Technical Challenges

### Challenge 1: "Table" class name conflict with JPA @Table annotation

**Problem:** When we migrated the pure OOP `Table.java` class to a Spring Boot JPA entity, we discovered that `@Table` is a JPA annotation used to specify database table names. Having a class named `Table` caused conflicts.

**Solution:** We renamed the JPA entity to `RestaurantTable`:
```java
@Entity
@Table(name = "restaurant_tables")
public class RestaurantTable {
    // ...
}
```

The original `rmm/Table.java` (pure OOP) kept its name since it doesn't use JPA annotations.

### Challenge 2: @MappedSuperclass couldn't be queried directly

**Problem:** The `Account` class was marked as `@MappedSuperclass`, which means it's not a database table itself. We couldn't write `accountRepository.findAll()` because there was no repository for `Account`.

**Solution:** We created separate repositories for each concrete class:
```java
public interface CustomerRepository extends JpaRepository<Customer, Long> {}
public interface StaffRepository extends JpaRepository<Staff, Long> {}
```

### Challenge 3: IDENTITY strategy returned null IDs

**Problem:** With `GenerationType.IDENTITY`, the database generates IDs. But the ID field was `null` inside the constructor, causing errors when we tried to use it.

**Solution:** We switched to field initialization using `System.nanoTime()`:
```java
private String staffID = "STAFF-" + System.nanoTime();
```

This generates unique IDs at object creation time, before the constructor runs.

### Challenge 4: PostgreSQL setup complexity

**Problem:** Setting up PostgreSQL required installing the database, creating users, and configuring connections. Every team member had different setups.

**Solution:** We added H2 in-memory database as the default for development:
```properties
# application.properties
spring.datasource.url=jdbc:h2:mem:rmsdb
```
PostgreSQL remains available for production deployment.

### Challenge 5: Ensuring encapsulation across all classes

**Problem:** With 25+ classes and many collections, it was easy to accidentally expose internal data.

**Solution:** We used `Collections.unmodifiableList()` for all returned collections and added validation in every setter:
```java
public List<Staff> getManagedStaff() {
    return Collections.unmodifiableList(managedStaff);
}
```

## 7.2 Lessons Learned

### Lesson 1: Plan the Class Hierarchy First

Before we wrote any code, we should have drawn the complete class diagram. Mid-project changes to the inheritance hierarchy caused us to refactor several classes. Starting with a clear design saves time.

### Lesson 2: Test Edge Cases Early

We found that many bugs happened at boundary conditions (zero items, null values, negative numbers). Writing tests for these edge cases early would have caught problems sooner.

### Lesson 3: Team Communication is Key

With 11 team members working on different classes, we needed clear communication about:
- What each class does
- How classes connect to each other
- What method signatures look like
- What data types are used

We used a shared document to track all class interfaces.

### Lesson 4: Validation in Every Setter

Putting validation logic directly in setter methods ensures that NO object can ever be in an invalid state. This principle (called "always be valid") made our system much more robust.

### Lesson 5: Learn by Building

Building a real system (not just exercises) taught us OOP concepts much better than theory alone. Seeing how inheritance, polymorphism, and encapsulation work together in a complete application gave us a deep understanding.

---

**[IMAGE SPACE: Place a table of challenges and solutions]**

---

# Chapter 8: Conclusion & Future Work

## 8.1 Conclusion

Our Restaurant Management System successfully demonstrates all major Object-Oriented Programming concepts in a working application:

| OOP Concept | Where We Used It |
|---|---|
| **Encapsulation** | Private fields with validated getters/setters in ALL classes |
| **Inheritance** | 5 class hierarchies (Account, menu, Payment, Rservation, Inventory) |
| **Polymorphism** | Method overriding (checkInfos(), toString()), polymorphic parameters |
| **Abstraction** | 3 abstract classes (menu, Payment, Rservation) |
| **Exception Handling** | Try-catch blocks in every method |
| **Collections** | ArrayList, HashMap, unmodifiable wrappers |
| **Static Members** | ID counters, global account list |
| **Method Overloading** | Multiple constructors per class |
| **toString()** | Overridden in every class |

The system is fully functional with:
- A pure OOP Java model (25 classes in `rmm/`)
- A Spring Boot REST API backend (15+ classes in `rms/`)
- A modern web frontend (HTML/CSS/JS with 8 pages)
- JWT-based authentication with role-based access control

## 8.2 System Objectives Met

- ✅ Automates restaurant operations (ordering, payment, inventory)
- ✅ Reduces errors with input validation and automated calculations
- ✅ Role-based access for Admin, Waiter, Chef, and Cashier
- ✅ Demonstrates all OOP concepts with real code
- ✅ User-friendly web interface
- ✅ Scalable architecture that can grow

## 8.3 Future Enhancements

### Real-Time Kitchen Display System
Connect the kitchen page to a physical display screen that updates in real-time when new orders arrive, using WebSocket technology.

### Mobile App Version
Build a React Native or Flutter mobile app so waiters can take orders on tablets and chefs can see orders on their phones.

### AI-Powered Order Recommendations
Use machine learning to suggest menu items based on what customers typically order together (e.g., "Customers who ordered Pizza also ordered Iced Tea").

### Customer Loyalty Program
Add a customer rewards system where frequent diners earn points and get discounts.

### Online Ordering Integration
Connect the system to a public website where customers can place takeout orders directly.

### Advanced Reporting
Generate daily, weekly, and monthly sales reports with charts and analytics.

---

**[IMAGE SPACE: Place a final diagram showing the completed system]**

---

# Appendix A: Class Distribution for 11 Team Members

Each team member is assigned at least one primary class to master. They must understand their class completely — every field, method, constructor, and how it connects to other classes.

---

## Member 1: Account.java (Base Class)

**File:** `rmm/Account.java` (75 lines)

**Responsibility:** Master the base class of the entire system. Understand encapsulation (private fields), static members (idCounter, allAccounts), login logic, and exception handling.

**Key Concepts to Learn:**
- Private fields and why they are private
- Getters and setters with validation
- Static variables vs instance variables
- Collections.unmodifiableList() for encapsulation
- Constructor chaining (this())
- Login logic with NullPointerException handling
- toString() override

**Key Questions to Answer:**
- Why are the fields private?
- What does the static keyword do?
- How does the login() method handle errors?
- Why do we return `Collections.unmodifiableList()`?

**Code to Memorize:**
```java
public Account(String username, String password) {
    this();  // Calls the no-arg constructor first
    this.username = username;
    this.password = password;
}
```

---

## Member 2: Customer.java (extends Account)

**File:** `rmm/Customer.java` (88 lines)

**Responsibility:** Master how a child class inherits from Account. Understand super() constructor calls, overriding methods, and adding new fields.

**Key Concepts to Learn:**
- Inheritance using `extends`
- Calling parent constructor with `super()`
- Overriding `checkInfos()` with `@Override`
- Adding new fields (customerID, name, phone, orderHistory)
- List management (placeOrder, viewOrderStatus)

**Key Questions to Answer:**
- What does Customer inherit from Account?
- Why does Customer call `super()` in its constructor?
- What does `@Override` mean?
- How is encapsulation maintained for Customer's fields?

---

## Member 3: Staff.java (extends Account)

**File:** `rmm/Staff.java` (89 lines)

**Responsibility:** Master the staff base class that Manager, Chef, Cashier, and waiter all inherit from. Understand the department/salary system and table assignment.

**Key Concepts to Learn:**
- Abstract concept (Staff itself is not abstract but serves as a base)
- Protected fields (assignedTables can be accessed by subclasses)
- Salary validation (cannot be negative)
- Table assignment logic with occupancy checking
- The `takeOrder()` method signature

**Key Questions to Answer:**
- Why is `assignedTables` protected instead of private?
- How does `assignTable()` check if a table is free?
- Why is salary validated in the setter?
- What other classes extend Staff?

---

## Member 4: Manager.java (extends Account, manages Staff)

**File:** `rmm/Manager.java` (81 lines)

**Responsibility:** Master the manager's role in the system. Understand how Manager manages multiple Staff objects (polymorphism) and connects to Inventory.

**Key Concepts to Learn:**
- Polymorphism: `addStaff(Staff newStaff)` accepts any Staff type
- List management: adding and removing staff
- Inventory connection: `manageInventory(Inventory inv)`
- Iterating through staff list: `viewAllStaff()`

**Key Questions to Answer:**
- What types of objects can be passed to `addStaff()`?
- How does the Manager connect to Inventory?
- What does `Collections.unmodifiableList()` do here?
- How is `checkInfos()` overridden?

---

## Member 5: waiter.java (extends Staff)

**File:** `rmm/waiter.java` (81 lines)

**Responsibility:** Master the waiter's role — taking orders, assigning tables to customers, and serving food. This is the most interactive class.

**Key Concepts to Learn:**
- Calling parent methods: `super.assignTable(table)`
- Creating orders: `takeOrder()` creates a new `order` object
- State validation: checking `order.getOrderStatus().equals("READY")` before serving
- Customer management: `servedCustomers` list
- Polymorphic parameters: `List<menu> items`

**Key Questions to Answer:**
- What happens in `takeOrder()` step by step?
- Why does `serveFood()` check if the order is "READY"?
- How does `assignTable()` differ from Staff's version?
- How does the waiter create an order?

---

## Member 6: Chef.java (extends Staff)

**File:** `rmm/Chef.java` (69 lines)

**Responsibility:** Master the chef's workflow — receiving orders in the kitchen queue, cooking food, and updating order status.

**Key Concepts to Learn:**
- Kitchen queue management: `pendingOrders` list
- State machine: order status moves from PENDING → PREPARING → READY
- Validation: checking if order is in queue before cooking
- Iterating through items: `for (menu item : order.getItems())`

**Key Questions to Answer:**
- What does `updateList()` do to the order status?
- How does `cookFood()` validate the order is in the queue?
- What status does the order get after cooking?
- How does `displayPendingOrders()` work?

---

## Member 7: Cashier.java (extends Staff)

**File:** `rmm/Cashier.java` (70 lines)

**Responsibility:** Master the cashier's role — generating bills, processing payments, and issuing receipts. Understand how Cashier connects to Payment.

**Key Concepts to Learn:**
- Bill generation: `generateBills(order)` calculates total
- Payment validation: checking amount matches bill
- Polymorphism: `issueReceipt(Payment payment)` accepts any Payment type
- Receipt printing with formatted output
- State updates: setting payment status to "PAID"

**Key Questions to Answer:**
- How does `generateBills()` get the total?
- What happens if the payment amount doesn't match the bill?
- How does `issueReceipt()` use polymorphism?
- What does `processPayment()` do step by step?

---

## Member 8: menu, Food, Drink, Deserted (Menu Hierarchy)

**Files:** `rmm/menu.java` (85 lines), `rmm/Food.java` (70 lines), `rmm/Drink.java` (68 lines), `rmm/Deserted.java` (54 lines)

**Responsibility:** Master the complete menu hierarchy from abstract base to concrete food types.

**menu.java (Abstract Base):**
- Abstract method: `getCategory()`
- Common fields: menuID, name, price, description, available
- Price validation: cannot be negative
- Static ID counter for auto-generation

**Food.java:**
- Specific fields: foodType, portionSize, isSpicy
- Overrides: `getCategory()` returns "FOOD"
- Custom method: `order()` with availability check

**Drink.java:**
- Specific fields: drinkType, sugarLevel, isIced
- Sugar level validation (None, Low, Normal, Extra)
- Custom methods: `sugarLevel()`, `drinkByType()`

**Deserted.java:**
- Specific fields: sugary, dessertType
- Custom methods: `sortByType()`, `displayDessertInfo()`

**Key Questions to Answer:**
- Why is `menu` abstract?
- What must every menu subclass implement?
- How is price validation enforced?
- How does the system know an item's category?

---

## Member 9: Payment, OfflinePayment, Onlinepayment (Payment Hierarchy)

**Files:** `rmm/Payment.java` (64 lines), `rmm/OfflinePayment.java` (43 lines), `rmm/Onlinepayment.java` (61 lines)

**Responsibility:** Master the payment processing system from abstract base to concrete payment types.

**Payment.java (Abstract Base):**
- Abstract methods: `getPaymentType()`, `process()`
- Common fields: paymentId, amount, status
- Amount validation: must be positive
- Static ID counter

**OfflinePayment.java:**
- Cash/Card payments made in person
- Implementation: `process()` completes immediately
- Payment type: "OFFLINE - CASH" or "OFFLINE - CARD"

**Onlinepayment.java:**
- Digital payments (PayPal, Credit Card)
- Additional fields: transactionId, platform
- Implementation: `process()` calls `confirmPayment()`
- Payment type: "ONLINE - PayPal"

**Key Questions to Answer:**
- Why are `getPaymentType()` and `process()` abstract?
- How do offline and online payments differ?
- What is a transaction ID?
- How does `process()` behave differently in each subclass?

---

## Member 10: order.java + Table.java

**Files:** `rmm/order.java` (141 lines), `rmm/Table.java` (87 lines)

**Responsibility:** Master the order lifecycle and table management — two core operational classes.

**order.java:**
- Full order lifecycle management
- Items list with add/remove operations
- `calculateTotal()` sums prices
- `displayOrder()` shows complete order details
- Status tracking (order status + payment status)

**Table.java:**
- Table capacity and availability
- Customer assignment with validation
- `checkAvailability()` and `freeTable()`
- Occupied state management

**Key Concepts to Learn:**
- How an order progresses through statuses
- Item availability check before adding
- Table state management (free ↔ occupied)
- Total calculation logic

**Key Questions to Answer:**
- What statuses does an order go through?
- How does `calculateTotal()` work?
- What happens if you add an unavailable item?
- How does the system prevent assigning an occupied table?

---

## Member 11: Rservation, OfflineReservation, onlineReservation, Inventory, Class2, Class3, Class4

**Files:** `rmm/Rservation.java` (82 lines), `rmm/OfflineReservation.java` (67 lines), `rmm/onlineReservation.java` (74 lines), `rmm/Inventory.java` (112 lines), `rmm/Class2.java` (39 lines), `rmm/Class3.java` (39 lines), `rmm/Class4.java` (39 lines)

**Responsibility:** Master the reservation system and inventory management — two separate hierarchies.

**Reservation System:**
- Abstract: `Rservation` with abstract `confirmReservation()`
- Walk-in: `OfflineReservation` for in-person bookings
- Online: `onlineReservation` with email and booking reference
- Cancellation logic with state checking

**Inventory System:**
- Base: `Inventory` with HashMap storage
- Food Ingredients: `Class2` adds `addFoodIngredient()`
- Beverages: `Class3` adds `addBeverage()`
- Supplies: `Class4` adds `addSupply()`
- Low-stock alerts with configurable threshold

**Key Questions to Answer:**
- How does `confirmReservation()` differ between walk-in and online?
- What is a booking reference and how is it generated?
- How does `checkLowStock()` identify items below threshold?
- What data structure stores inventory items?

---

## Summary Table: 11 Members, 25 Classes

| Member | Primary Class | Related Classes | Focus Area |
|---|---|---|---|
| **M1** | Account | — | Encapsulation, Static Members |
| **M2** | Customer | Account | Inheritance, Super Calls |
| **M3** | Staff | Account | Protected Fields, Table Assignment |
| **M4** | Manager | Staff, Inventory | Polymorphism, Staff Management |
| **M5** | waiter | Staff, Customer, order, Table | Order Taking, Table Service |
| **M6** | Chef | Staff, order | Kitchen Operations, Status Flow |
| **M7** | Cashier | Staff, Payment, order | Billing, Receipts |
| **M8** | menu | Food, Drink, Deserted | Abstract Classes, Menu Hierarchy |
| **M9** | Payment | OfflinePayment, Onlinepayment | Abstract Methods, Payment Types |
| **M10** | order | Table | Order Lifecycle, Table Management |
| **M11** | Rservation + Inventory | OfflineReservation, onlineReservation, Class2, Class3, Class4 | Reservations, Inventory |

---

# Appendix B: Complete Source Code Reference

All source code is available in the project directory:

**Pure OOP Model (rmm/):**
| File | Lines | Purpose |
|---|---|---|
| `Account.java` | 75 | Base class with login |
| `Customer.java` | 88 | Customer accounts |
| `Staff.java` | 89 | Staff base class |
| `Manager.java` | 81 | Manager operations |
| `Chef.java` | 69 | Kitchen operations |
| `Cashier.java` | 70 | Payment processing |
| `waiter.java` | 81 | Table service |
| `menu.java` | 85 | Abstract menu base |
| `Food.java` | 70 | Food items |
| `Drink.java` | 68 | Drink items |
| `Deserted.java` | 54 | Dessert items |
| `MenuItem.java` | 65 | Flat menu item |
| `Payment.java` | 64 | Abstract payment base |
| `OfflinePayment.java` | 43 | Cash/card payment |
| `Onlinepayment.java` | 61 | Digital payment |
| `Rservation.java` | 82 | Abstract reservation base |
| `OfflineReservation.java` | 67 | Walk-in reservation |
| `onlineReservation.java` | 74 | Online reservation |
| `order.java` | 141 | Order management |
| `Table.java` | 87 | Table management |
| `Inventory.java` | 112 | Inventory base |
| `Class2.java` | 39 | Food ingredients inventory |
| `Class3.java` | 39 | Beverages inventory |
| `Class4.java` | 39 | Supplies inventory |
| `Class1.java` | 226 | Main driver class |

**Spring Boot Backend (rms/src/main/java/com/rms/):**
| Layer | Files | Purpose |
|---|---|---|
| `model/` | 17 files | JPA entities |
| `dto/` | 15 files | Data transfer objects |
| `repository/` | 7 files | Database access |
| `service/` | 5 files | Business logic |
| `controller/` | 5 files | REST endpoints |
| `security/` | 3 files | JWT authentication |
| `config/` | 3 files | Application config |
| `exception/` | 6 files | Error handling |
| `enums/` | 3 files | Constants |

**Frontend (rms/):**
| File | Purpose |
|---|---|
| `index.html` | Entry point |
| `css/styles.css` | All styling |
| `js/router.js` | SPA routing |
| `js/types/models.js` | Authentication |
| `js/data/mockData.js` | Sample data |
| `js/components/ui.js` | Reusable components |
| `js/layouts/appLayout.js` | Sidebar + header |
| `js/pages/allPages.js` | All page components |

---

# Appendix C: API Endpoint Documentation

### Authentication
| Method | Endpoint | Request Body | Response |
|---|---|---|---|
| POST | `/api/auth/login` | `{ "email": "...", "password": "..." }` | `{ "token": "...", "role": "...", "name": "..." }` |
| POST | `/api/auth/register` | `{ "email": "...", "password": "...", "name": "...", "phone": "..." }` | `{ "id": 1, "token": "..." }` |

### Menu
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/menu` | List all items |
| GET | `/api/menu?available=true` | List available items only |
| GET | `/api/menu/{id}` | Get one item |
| POST | `/api/menu` | Create item |
| PUT | `/api/menu/{id}` | Update item |
| DELETE | `/api/menu/{id}` | Delete item |

### Orders
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/orders` | List all orders |
| GET | `/api/orders?status=PREPARING` | Filter by status |
| GET | `/api/orders/{id}` | Get one order |
| POST | `/api/orders` | Create order |
| PUT | `/api/orders/{id}/status` | Update status |

### Payments
| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/payments` | Process payment |
| GET | `/api/payments` | List payments |

### Users
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/users` | List all users (Admin only) |
| POST | `/api/users/staff` | Create staff (Admin only) |
| PUT | `/api/users/{type}/{id}` | Update user (Admin only) |
| DELETE | `/api/users/{type}/{id}` | Delete user (Admin only) |

---

## End of Report

---

*Report prepared for OOP Course — June 2026*
*Restaurant Management System — Team of 11 Members*
