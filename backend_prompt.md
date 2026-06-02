You are a senior Java backend engineer.

Build a complete, production-ready backend for a "Restaurant Management System (RMS)" using Spring Boot, based on the provided JSON schema.

TECH STACK:
- Java 17+
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL or PostgreSQL
- Maven

ARCHITECTURE:
Follow clean architecture:
- controller (REST APIs)
- service (business logic)
- repository (data access)
- model (JPA entities)
- dto (data transfer objects)

CORE ENTITIES:
- User (id, name, role)
- MenuItem (id, name, price, category, available)
- Order (id, tableNumber, status, total)
- OrderItem (id, orderId, menuItemId, quantity)
- Payment (id, orderId, amount, method)

REQUIREMENTS:

1. ENTITY DESIGN
- Use proper JPA annotations (@Entity, @Id, @GeneratedValue)
- Define relationships:
  - One Order → Many OrderItems
  - Many OrderItems → One MenuItem
- Use ENUM for:
  - OrderStatus: PENDING, PREPARING, SERVED, PAID
  - PaymentMethod: CASH, CARD, MOBILE

2. REPOSITORIES
- Create JpaRepository interfaces for all entities

3. SERVICES
- Implement business logic:
  - createOrder()
  - updateOrderStatus()
  - calculateTotal()
  - processPayment()
- Keep logic out of controllers

4. CONTROLLERS (REST APIs)
Expose endpoints:

AUTH:
- POST /api/auth/login (mock)

MENU:
- GET /api/menu
- POST /api/menu
- PUT /api/menu/{id}
- DELETE /api/menu/{id}

ORDERS:
- POST /api/orders
- GET /api/orders
- GET /api/orders/{id}
- PUT /api/orders/{id}/status

KITCHEN:
- GET /api/orders?status=PREPARING

PAYMENTS:
- POST /api/payments

USERS:
- GET /api/users
- POST /api/users

5. DATA HANDLING
- Use DTOs for requests/responses
- Do NOT expose entities directly
- Validate inputs (@Valid)

6. DATABASE
- Auto-generate schema (hibernate ddl-auto=update)
- Use proper relationships (OneToMany, ManyToOne)

7. ERROR HANDLING
- Global exception handler (@ControllerAdvice)
- Return proper HTTP status codes

8. TESTING
- Ensure APIs work with Postman
- Return JSON responses only

9. PROJECT STRUCTURE

rms-backend/
 ├── controller/
 ├── service/
 ├── repository/
 ├── model/
 ├── dto/
 ├── exception/
 └── config/

10. OUTPUT
- Full working Spring Boot project
- Clean, readable, maintainable code
- Proper package structure
- Ready to connect to frontend

IMPORTANT:
- Keep code simple and scalable
- Do not over-engineer
- Follow best practices