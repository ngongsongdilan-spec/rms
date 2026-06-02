[✓] 
Implement Account.java (base class - Encapsulation)
[✓] 
Implement Customer.java (extends Account)
[✓] 
Implement Staff.java (extends Account)
[✓] 
Implement Manager.java (extends Account)
[✓] 
Implement Cashier.java (extends Staff - Polymorphism)
[✓] 
Implement Chef.java (extends Staff - Polymorphism)
[✓] 
Implement waiter.java (extends Staff - Polymorphism)
[✓] 
Implement Payment.java (base - Abstraction)
[✓] 
Implement OfflinePayment.java (extends Payment)
[✓] 
Implement Onlinepayment.java (extends Payment)
[✓] 
Implement Rservation.java (base - Reservation)
[✓] 
Implement OfflineReservation.java (extends Rservation)
[✓] 
Implement onlineReservation.java (extends Rservation)
[✓] 
Implement menu.java (base)
[✓] 
Implement Food.java (extends menu)
[✓] 
Implement Drink.java (extends menu)
[✓] 
Implement Deserted.java (extends menu - Dessert)
[✓] 
Implement order.java
[✓] 
Implement Table.java
[✓] 
Implement Inventory.java (base - Inheritance)
[✓] 
Implement Class2, Class3, Class4 (extend Inventory)
[✓] 
Implement menu item.java (renamed to MenuItem)
[✓] 
Implement Class1.java (Main driver class)

To Run (in new terminal)
cd C:\Users\BIG BROTHER\Desktop\OOP\rms
& "C:\Users\BIG BROTHER\maven\bin\mvn.cmd" spring-boot:run
The backend uses your rmm/ OOP classes as the domain models with JPA annotations. The frontend (index.html) connects to it automatically.

What Was Fixed
- 
Account was @MappedSuperclass - can't be queried directly → switched to CustomerRepository + StaffRepository
- 
Table entity name conflicted with JPA @Table annotation → renamed to RestaurantTable
- 
getId() returned null in constructors with IDENTITY strategy → used field initialization with System.nanoTime()
- 
Removed stale repository/service files from old models
- 
Switched from PostgreSQL to H2 in-memory DB (no database setup needed)
Working API Endpoints
Method	Endpoint	Status
POST	/api/auth/login	Working
GET/POST/PUT/DELETE	/api/menu	Working
GET/POST	/api/orders	Working
PUT	/api/orders/{id}/status	Working
GET/POST	/api/payments	Working
GET	/h2-console	DB browser

Get-NetTCPConnection -LocalPort 8080 -ErrorAction SilentlyContinue | Where-Object { $_.OwningProcess -ne 0 } | Select-Object -ExpandProperty OwningProcess -Unique | ForEach-Object { Stop-Process -Id $_ -Force }; mvn spring-boot:run