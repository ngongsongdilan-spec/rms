# Restaurant Management System (RMS) — OOP Report Structure

**Title:** *Restaurant Management System: An Object-Oriented Approach to Software Development*

---

## Chapter 1: Introduction (1–2 pages)
- Background of the problem (manual restaurant operations inefficiencies)
- Objectives of the system
- Scope (what the system does / doesn't do)
- Technologies used (Java, Spring Boot, HTML/CSS/JS, H2/PostgreSQL)

---

## Chapter 2: OOP Analysis & Design (2–3 pages)
*Reuse Semester 1 work here*
- Use case diagram
- Class diagram
- Sequence diagrams (order flow, payment flow)
- Brief note that this was completed in the first semester

---

## Chapter 3: OOP Concepts Applied (5–7 pages — **core of the report**)

Map every OOP concept to actual code with line numbers:

| OOP Concept | Your Implementation | File(s) |
|---|---|---|
| **Encapsulation** | Private fields + getters/setters with validation (e.g. `setPrice()` rejects negatives, `setPassword()` enforces min length) | `Account.java:6–10,42–46`, `menu.java:44–48`, `Payment.java:32–36` |
| **Inheritance** | `Account → Customer, Staff → Manager / Chef / Waiter / Cashier` (4-level hierarchy); `menu → Food / Drink / Deserted`; `Payment → OfflinePayment / Onlinepayment`; `Rservation → OfflineReservation / onlineReservation`; `Inventory → Class2 / Class3 / Class4` | `Customer.java:4`, `Chef.java:4`, `Food.java:4`, `OfflinePayment.java:4`, `Class2.java:4` |
| **Polymorphism** | Staff subclasses override `checkInfos()`; `manager.addStaff()` accepts any `Staff`; `order.addItem()` accepts any `menu`; `cashier.issueReceipt()` accepts any `Payment` | `Customer.java:79`, `Manager.java:30`, `order.java:56`, `Cashier.java:36` |
| **Abstraction** | Abstract classes `menu` (abstract `getCategory()`), `Payment` (abstract `getPaymentType()`, `process()`), `Rservation` (abstract `confirmReservation()`) | `menu.java:67`, `Payment.java:43–45`, `Rservation.java:63` |
| **Exception Handling** | Try-catch blocks + input validation + custom error messages in every method | Nearly every `.java` file |
| **Collections** | `ArrayList<Account>`, `ArrayList<menu>`, `HashMap<String, Integer>`, `Collections.unmodifiableList()` for encapsulation | `Account.java:10`, `order.java:17`, `Inventory.java:8–9` |
| **Static Members** | `idCounter` for auto-increment IDs, `allAccounts` global account list | `Account.java:9–10`, `menu.java:11`, `Payment.java:9` |
| **Method Overloading** | Multiple constructors (default + parameterized) in `Account`, `order`, `menu`, etc. | `Account.java:12–21`, `order.java:15–27` |
| **toString() Override** | All classes override `toString()` for meaningful object representation | `Account.java:72`, `order.java:138`, `menu.java:82` |

**Pro tip:** Include a class hierarchy diagram and 2–3 annotated code snippets per concept.

---

## Chapter 4: System Architecture (2–3 pages)
- **Frontend**: HTML/CSS/JS (`rms/`) — role-based UI with 8 pages (Login, Dashboard, Menu, Orders, Kitchen, Payment, User Management)
- **Backend**: Spring Boot REST API — layered architecture: Controller → Service → Repository → Database
- How pure OOP models (`rmm/`) were reused as JPA entities in the Spring Boot backend
- Architecture diagram: Browser ↔ REST API ↔ Controller ↔ Service ↔ Repository ↔ DB
- API endpoints table

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/auth/login` | Authentication |
| GET/POST/PUT/DELETE | `/api/menu` | Menu CRUD |
| GET/POST | `/api/orders` | Order management |
| PUT | `/api/orders/{id}/status` | Update order status |
| GET/POST | `/api/payments` | Payment processing |
| GET/POST | `/api/users` | User management |

---

## Chapter 5: Implementation Details (4–5 pages)

### 5.1 Authentication & Roles
- Login flow in `Account.java`
- Role-based behavior: Admin, Waiter, Chef, Cashier each have distinct methods

### 5.2 Menu Management
- Abstract `menu` class → `Food`, `Drink`, `Deserted`
- `MenuItem.java` as a flat alternative for menu items

### 5.3 Order Processing
- Full lifecycle: `takeOrder()` → `updateList()` → `cookFood()` → `serveFood()` → payment
- `order.java` manages items, calculates totals, tracks status

### 5.4 Payment System
- Abstract `Payment` → `OfflinePayment` (CASH/CARD) and `Onlinepayment` (PayPal, etc.)
- `Cashier.java` generates bills, validates amounts, issues receipts

### 5.5 Reservation System
- Abstract `Rservation` → `OfflineReservation` (walk-in) and `onlineReservation` (email booking)
- Availability checking and cancellation flow

### 5.6 Inventory Management
- `Inventory` base class → `Class2` (Food Ingredients), `Class3` (Beverages), `Class4` (Supplies)
- Stock tracking, low-stock threshold alerts

---

## Chapter 6: Testing & Results (2 pages)
- Screenshots of console output from `Class1.java` (all demos running)
- Screenshots of the web UI (Login, Dashboard, Orders, Kitchen, Payment pages)
- Test scenarios covered:
  - Successful login / failed login
  - Menu CRUD operations
  - Full order flow (take → cook → serve → pay)
  - Offline and online payment processing
  - Walk-in and online reservations
  - Inventory low-stock alerts
- Edge cases handled: null inputs, negative prices, occupied tables, amount mismatch

---

## Chapter 7: Challenges & Lessons Learned (1–2 pages)

| Challenge | Solution |
|---|---|
| `Table` class name conflicted with JPA `@Table` annotation | Renamed to `RestaurantTable` |
| `@MappedSuperclass` couldn't be queried directly | Used separate repositories per concrete class |
| IDENTITY strategy + constructor returned `null` IDs | Used `System.nanoTime()` for field initialization |
| PostgreSQL setup complexity | Switched to H2 in-memory DB for development |
| Ensuring encapsulation across all classes | Used `Collections.unmodifiableList()` for all exposed collections |

Lessons learned about OOP principles, team collaboration, and full-stack development.

---

## Chapter 8: Conclusion & Future Work (1 page)
- System meets all stated objectives
- OOP principles were effectively applied and demonstrated
- Future enhancements:
  - Real-time kitchen display system
  - Mobile app version
  - AI-powered order recommendations
  - Customer loyalty program

---

## Appendices
- **Appendix A:** Complete source code listing (or GitHub link)
- **Appendix B:** API endpoint documentation
- **Appendix C:** User manual / screenshots

---

## Task Distribution for Group Members

| Member | Chapters | What They Write About |
|---|---|---|
| **Member 1** | Ch 1, Ch 4 | Introduction + System Architecture (frontend, backend layers, API) |
| **Member 2** | Ch 3 (Inheritance, Encapsulation) | Account/Staff/Customer hierarchy, getters/setters, validation in `Account.java`, `menu.java`, `Staff.java` |
| **Member 3** | Ch 3 (Polymorphism, Abstraction) | Abstract classes (`Payment`, `Rservation`, `menu`), overridden methods, polymorphic behavior in `Manager.addStaff()`, `Cashier.issueReceipt()` |
| **Member 4** | Ch 5 (Order, Payment, Reservation) | Order lifecycle (`order.java`), payment types (offline/online), reservation system |
| **Member 5** | Ch 5 (Menu, Inventory), Ch 6 | Menu hierarchy (Food/Drink/Dessert), inventory management (Class2/3/4), testing + screenshots |
| **All** | Ch 7, Ch 8 | Each contributes 1–2 challenges faced; collaborate on conclusion |

**Workflow:**
1. Each member writes their assigned chapters independently
2. One member (team lead) does final formatting, Table of Contents, and language consistency
3. Review meeting to ensure smooth transitions between chapters
4. Final proofread before submission
