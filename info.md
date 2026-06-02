1. Core Info Antigravity Needs
Define your app like this:

App Name: RMS (Restaurant Management System)
Roles: Admin, Waiter, Chef, Cashier
Main Features:

Auth (login/logout)

Dashboard (role-based)

Menu management

Order management

Kitchen tracking

Payment system

2. UI Pages (must be explicit)
[
  "LoginPage",
  "DashboardPage",
  "MenuPage",
  "CreateOrderPage",
  "OrdersPage",
  "KitchenPage",
  "PaymentPage",
  "UserManagementPage"
]
3. Model-Readable Schema File (IMPORTANT)
Give this to Antigravity 👇

{
  "app": "Restaurant Management System",
  "theme": {
    "primaryColor": "#2E7D32",
    "secondaryColor": "#FFC107",
    "darkMode": false
  },
  "roles": ["Admin", "Waiter", "Chef", "Cashier"],
  "entities": {
    "User": {
      "id": "number",
      "name": "string",
      "role": "string"
    },
    "MenuItem": {
      "id": "number",
      "name": "string",
      "price": "number",
      "category": "string",
      "available": "boolean"
    },
    "Order": {
      "id": "number",
      "tableNumber": "number",
      "status": "pending | preparing | served | paid",
      "items": "OrderItem[]",
      "total": "number"
    },
    "OrderItem": {
      "menuItemId": "number",
      "quantity": "number"
    },
    "Payment": {
      "id": "number",
      "orderId": "number",
      "amount": "number",
      "method": "cash | card | mobile"
    }
  },
  "pages": {
    "LoginPage": ["email", "password"],
    "DashboardPage": ["stats", "quickActions"],
    "MenuPage": ["list", "add", "edit"],
    "CreateOrderPage": ["selectItems", "cart", "submit"],
    "OrdersPage": ["orderList", "statusUpdate"],
    "KitchenPage": ["liveOrders"],
    "PaymentPage": ["bill", "pay"],
    "UserManagementPage": ["createUser", "assignRole"]
  }
}
4. Design Rules (to make it “professional”)
Use sidebar navigation

Use tables for data (orders, menu)

Use cards for dashboard

Color code statuses:

pending → orange

preparing → blue

served → green

paid → gray

Keep UI clean (no clutter)

