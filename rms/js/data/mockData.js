const mockUsers = [
  { id: 1, name: "Admin User", email: "admin@rms.com", password: "admin123", role: "Admin" },
  { id: 2, name: "John Waiter", email: "waiter@rms.com", password: "waiter123", role: "Waiter" },
  { id: 3, name: "Chef Mario", email: "chef@rms.com", password: "chef123", role: "Chef" },
  { id: 4, name: "Sarah Cashier", email: "cashier@rms.com", password: "cashier123", role: "Cashier" },
  { id: 5, name: "Alice Johnson", email: "alice@example.com", password: "alice123", role: "Customer" },
  { id: 6, name: "Bob Smith", email: "bob@example.com", password: "bob123", role: "Customer" }
];

const mockMenuItems = [
  { id: 1, name: "Margherita Pizza", price: 12.99, category: "Main Course", available: true },
  { id: 2, name: "Caesar Salad", price: 8.99, category: "Appetizer", available: true },
  { id: 3, name: "Grilled Salmon", price: 18.99, category: "Main Course", available: true },
  { id: 4, name: "Chocolate Cake", price: 6.99, category: "Dessert", available: true },
  { id: 5, name: "Iced Tea", price: 3.99, category: "Beverage", available: true },
  { id: 6, name: "Garlic Bread", price: 5.49, category: "Appetizer", available: false },
  { id: 7, name: "Pasta Carbonara", price: 14.99, category: "Main Course", available: true },
  { id: 8, name: "Tiramisu", price: 7.99, category: "Dessert", available: true },
  { id: 9, name: "Fresh Orange Juice", price: 4.49, category: "Beverage", available: true },
  { id: 10, name: "Bruschetta", price: 6.49, category: "Appetizer", available: true }
];

const mockOrders = [
  { id: 1001, tableNumber: 5, status: "pending", items: [{ menuItemId: 1, quantity: 2 }, { menuItemId: 5, quantity: 2 }], total: 33.96, createdAt: "2026-05-19T10:30:00" },
  { id: 1002, tableNumber: 3, status: "preparing", items: [{ menuItemId: 3, quantity: 1 }, { menuItemId: 2, quantity: 1 }], total: 27.98, createdAt: "2026-05-19T10:15:00" },
  { id: 1003, tableNumber: 8, status: "served", items: [{ menuItemId: 7, quantity: 2 }, { menuItemId: 9, quantity: 1 }], total: 34.47, createdAt: "2026-05-19T09:45:00" },
  { id: 1004, tableNumber: 1, status: "paid", items: [{ menuItemId: 4, quantity: 3 }, { menuItemId: 8, quantity: 2 }], total: 36.95, createdAt: "2026-05-19T09:00:00" },
  { id: 1005, tableNumber: 12, status: "pending", items: [{ menuItemId: 10, quantity: 1 }, { menuItemId: 1, quantity: 1 }], total: 19.48, createdAt: "2026-05-19T11:00:00" }
];

const mockPayments = [
  { id: 1, orderId: 1004, amount: 36.95, method: "card" },
  { id: 2, orderId: 1003, amount: 34.47, method: "cash" }
];

const mockReservations = [
  { id: 1, customerId: 5, date: "2026-06-05", time: "19:00", guests: 4, status: "confirmed", createdAt: "2026-05-20T10:00:00" },
  { id: 2, customerId: 5, date: "2026-06-10", time: "20:00", guests: 2, status: "pending", createdAt: "2026-05-25T14:30:00" }
];

function getMenuName(menuItemId) {
  const item = mockMenuItems.find(i => i.id === menuItemId);
  return item ? item.name : "Unknown";
}

function getMenuPrice(menuItemId) {
  const item = mockMenuItems.find(i => i.id === menuItemId);
  return item ? item.price : 0;
}

function getOrderItems(order) {
  return order.items.map(item => ({
    ...item,
    name: getMenuName(item.menuItemId),
    price: getMenuPrice(item.menuItemId),
    subtotal: getMenuPrice(item.menuItemId) * item.quantity
  }));
}
