const Auth = {
  currentUser: null,

  init() {
    const saved = localStorage.getItem("rms_user");
    if (saved) {
      this.currentUser = JSON.parse(saved);
    }
  },

  async login(email, password) {
    try {
      const result = await API.login(email, password);
      if (result.success) {
        this.currentUser = result.user;
        localStorage.setItem("rms_user", JSON.stringify(result.user));
      }
      return result;
    } catch (err) {
      return { success: false, error: err.message || "Login failed" };
    }
  },

  async register(name, email, password) {
    try {
      const result = await API.register(name, email, password);
      if (result.success) {
        this.currentUser = result.user;
        localStorage.setItem("rms_user", JSON.stringify(result.user));
      }
      return result;
    } catch (err) {
      return { success: false, error: err.message || "Registration failed" };
    }
  },

  logout() {
    this.currentUser = null;
    localStorage.removeItem("rms_user");
    localStorage.removeItem("rms_cart");
    Router.navigate("login");
  },

  isAuthenticated() {
    return this.currentUser !== null;
  },

  hasRole(...roles) {
    return this.currentUser && roles.includes(this.currentUser.role);
  }
};

const Currency = {
  rates: { USD: 1, XAF: 655.957 },

  get preference() {
    return localStorage.getItem("rms_currency") || "USD";
  },

  set preference(c) {
    localStorage.setItem("rms_currency", c);
  },

  toggle() {
    this.preference = this.preference === "USD" ? "XAF" : "USD";
  },

  symbol() {
    return this.preference === "XAF" ? "FCFA" : "$";
  },

  convert(usdAmount) {
    if (this.preference === "XAF") {
      return Math.round(usdAmount * this.rates.XAF);
    }
    return usdAmount;
  },

  format(usdAmount) {
    const val = this.convert(usdAmount);
    if (this.preference === "XAF") {
      return val.toLocaleString() + " FCFA";
    }
    return "$" + val.toFixed(2);
  }
};

const Cart = {
  key: "rms_cart",

  get items() {
    try { return JSON.parse(localStorage.getItem(this.key)) || []; }
    catch { return []; }
  },

  set items(val) {
    localStorage.setItem(this.key, JSON.stringify(val));
  },

  add(menuItem, quantity = 1) {
    const items = this.items;
    const existing = items.find(i => i.menuItemId === menuItem.id);
    if (existing) {
      existing.quantity += quantity;
    } else {
      items.push({
        menuItemId: menuItem.id,
        name: menuItem.name,
        price: menuItem.price,
        imageUrl: menuItem.imageUrl || "",
        quantity
      });
    }
    this.items = items;
  },

  updateQty(idx, delta) {
    const items = this.items;
    items[idx].quantity += delta;
    if (items[idx].quantity <= 0) items.splice(idx, 1);
    this.items = items;
  },

  clear() {
    localStorage.removeItem(this.key);
  },

  get total() {
    return this.items.reduce((s, i) => s + i.price * i.quantity, 0);
  },

  get count() {
    return this.items.reduce((s, i) => s + i.quantity, 0);
  }
};
