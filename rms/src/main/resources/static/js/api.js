const API = {
  BASE_URL: "",

  getToken() {
    const user = Auth.currentUser;
    return user ? user.token : null;
  },

  headers(extra = {}) {
    const h = { "Content-Type": "application/json", ...extra };
    const token = this.getToken();
    if (token) h["Authorization"] = "Bearer " + token;
    return h;
  },

  async request(method, path, body = null) {
    const opts = { method, headers: this.headers() };
    if (body) opts.body = JSON.stringify(body);
    const res = await fetch(this.BASE_URL + path, opts);
    if (res.status === 204) return null;
    const data = await res.json();
    if (!res.ok) throw new Error(data.message || data.error || "Request failed");
    return data;
  },

  get(path) { return this.request("GET", path); },
  post(path, body) { return this.request("POST", path, body); },
  put(path, body) { return this.request("PUT", path, body); },
  del(path) { return this.request("DELETE", path); },

  // Auth
  async login(email, password) {
    const data = await this.post("/api/auth/login", { email, password });
    return { success: true, user: { id: data.id, name: data.name, email: data.email, role: data.role, token: data.token } };
  },

  async register(name, email, password) {
    const data = await this.post("/api/auth/register", { name, email, password, phone: "" });
    return { success: true, user: { id: data.id, name: data.name, email: data.email, role: data.role, token: data.token } };
  },

  // Menu
  getMenu(availableOnly = false) {
    return this.get("/api/menu" + (availableOnly ? "?available=true" : ""));
  },

  createMenuItem(item) { return this.post("/api/menu", item); },
  updateMenuItem(id, item) { return this.put("/api/menu/" + id, item); },
  deleteMenuItem(id) { return this.del("/api/menu/" + id); },

  // Orders
  getOrders(status) {
    return this.get("/api/orders" + (status ? "?status=" + status : ""));
  },

  getMyOrders() { return this.get("/api/orders/my"); },
  getOrder(id) { return this.get("/api/orders/" + id); },

  createOrder(orderData) { return this.post("/api/orders", orderData); },
  updateOrderStatus(id, status) { return this.put("/api/orders/" + id + "/status", { status }); },

  // Payments
  getPayments() { return this.get("/api/payments"); },
  processPayment(data) { return this.post("/api/payments", data); },

  // Reservations
  getReservations() { return this.get("/api/reservations"); },
  getMyReservations() { return this.get("/api/reservations/my"); },
  createReservation(data) { return this.post("/api/reservations", data); },
  updateReservation(id, data) { return this.put("/api/reservations/" + id, data); },
  cancelReservation(id) { return this.del("/api/reservations/" + id); },

  // Users
  getUsers() { return this.get("/api/users"); },
  createStaff(data) { return this.post("/api/users/staff", data); },
  updateUser(type, id, data) { return this.put("/api/users/" + type + "/" + id, data); },
  deleteUser(type, id) { return this.del("/api/users/" + type + "/" + id); }
};
