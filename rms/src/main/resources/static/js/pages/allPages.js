const Pages = {
  HomePage: {
    render() {
      const categories = [...new Set(mockMenuItems.filter(i => i.available).map(i => i.category))];
      return `
        <div class="public-layout">
          <header class="public-header">
            <div class="public-header-inner">
              <div class="public-brand">
                <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="var(--primary)" stroke-width="2"><path d="M3 3h18v18H3zM12 8v8m-4-4h8"/></svg>
                <div><h1>RMS</h1><span>Restaurant Management System</span></div>
              </div>
              <nav class="public-nav">
                <a href="#" class="active" onclick="event.preventDefault(); document.querySelector('.hero').scrollIntoView({behavior:'smooth'})">Menu</a>
                <a href="#" onclick="event.preventDefault(); Router.navigate('register')">Register</a>
                <a href="#" onclick="event.preventDefault(); Router.navigate('login')">Sign In</a>
              </nav>
            </div>
          </header>
          <main>
            <section class="hero">
              <div class="hero-content">
                <h1>Our Menu</h1>
                <p>Fresh ingredients, expertly prepared, delivered with care.</p>
              </div>
            </section>
            <section class="menu-section">
              <div class="menu-filters">
                <button class="filter-btn active" data-category="all">All</button>
                ${categories.map(c => `<button class="filter-btn" data-category="${c}">${c}</button>`).join("")}
              </div>
              <div class="menu-grid" id="menu-grid">
                ${this.renderMenuCards(mockMenuItems.filter(i => i.available))}
              </div>
            </section>
          </main>
          <footer class="public-footer">
            <p>&copy; 2026 RMS - Restaurant Management System. All rights reserved.</p>
          </footer>
        </div>`;
    },

    renderMenuCards(items) {
      if (items.length === 0) return '<p class="empty-message">No menu items available.</p>';
      return items.map(i => `
        <div class="menu-card" data-category="${i.category}">
          <div class="menu-card-body">
            <div class="menu-card-header">
              <h3>${i.name}</h3>
              <span class="menu-card-price">$${i.price.toFixed(2)}</span>
            </div>
            <span class="menu-card-category">${i.category}</span>
          </div>
        </div>`).join("");
    },

    init() {
      document.querySelectorAll(".filter-btn").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".filter-btn").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const cat = btn.dataset.category;
          const filtered = cat === "all"
            ? mockMenuItems.filter(i => i.available)
            : mockMenuItems.filter(i => i.available && i.category === cat);
          document.getElementById("menu-grid").innerHTML = this.renderMenuCards(filtered);
        });
      });
    }
  },

  LoginPage: {
    render() {
      return `
        <div class="login-container">
          <div class="card login-card">
            <h1>RMS</h1>
            <p class="subtitle">Restaurant Management System</p>
            <form id="login-form">
              <div class="input-group">
                <label for="email">Email</label>
                <input type="email" id="email" placeholder="Enter your email" required>
                <span class="error-msg" id="email-error"></span>
              </div>
              <div class="input-group">
                <label for="password">Password</label>
                <input type="password" id="password" placeholder="Enter your password" required>
                <span class="error-msg" id="password-error"></span>
              </div>
              <div id="login-error" style="color: var(--error); font-size: 13px; margin-bottom: 12px; display: none;"></div>
              <button type="submit" class="btn btn-primary btn-lg" id="login-btn">Sign In</button>
            </form>
            <div style="margin-top: 20px; text-align: center;">
              <span style="font-size: 13px; color: var(--text-secondary);">Don't have an account?</span>
              <a href="#" onclick="event.preventDefault(); Router.navigate('register')" style="color: var(--primary); font-weight: 500; font-size: 13px; margin-left: 4px;">Register here</a>
            </div>
            <div style="margin-top: 24px; padding-top: 20px; border-top: 1px solid var(--border);">
              <p style="font-size: 12px; color: var(--text-secondary); margin-bottom: 8px; font-weight: 500;">Demo Accounts (click to login):</p>
              <div style="display: flex; flex-direction: column; gap: 4px;">
                <a href="#" onclick="event.preventDefault(); document.getElementById('email').value='admin@rms.com'; document.getElementById('password').value='admin123'; document.getElementById('login-btn').click()" style="font-size: 12px; color: var(--primary); padding: 4px 8px; border-radius: 4px; transition: background 0.15s;" onmouseover="this.style.background='var(--bg)'" onmouseout="this.style.background='transparent'">admin@rms.com / admin123</a>
                <a href="#" onclick="event.preventDefault(); document.getElementById('email').value='waiter@rms.com'; document.getElementById('password').value='waiter123'; document.getElementById('login-btn').click()" style="font-size: 12px; color: var(--primary); padding: 4px 8px; border-radius: 4px; transition: background 0.15s;" onmouseover="this.style.background='var(--bg)'" onmouseout="this.style.background='transparent'">waiter@rms.com / waiter123</a>
                <a href="#" onclick="event.preventDefault(); document.getElementById('email').value='chef@rms.com'; document.getElementById('password').value='chef123'; document.getElementById('login-btn').click()" style="font-size: 12px; color: var(--primary); padding: 4px 8px; border-radius: 4px; transition: background 0.15s;" onmouseover="this.style.background='var(--bg)'" onmouseout="this.style.background='transparent'">chef@rms.com / chef123</a>
                <a href="#" onclick="event.preventDefault(); document.getElementById('email').value='cashier@rms.com'; document.getElementById('password').value='cashier123'; document.getElementById('login-btn').click()" style="font-size: 12px; color: var(--primary); padding: 4px 8px; border-radius: 4px; transition: background 0.15s;" onmouseover="this.style.background='var(--bg)'" onmouseout="this.style.background='transparent'">cashier@rms.com / cashier123</a>
                <a href="#" onclick="event.preventDefault(); document.getElementById('email').value='alice@example.com'; document.getElementById('password').value='alice123'; document.getElementById('login-btn').click()" style="font-size: 12px; color: var(--primary); padding: 4px 8px; border-radius: 4px; transition: background 0.15s;" onmouseover="this.style.background='var(--bg)'" onmouseout="this.style.background='transparent'">alice@example.com / alice123 <span style="font-size: 10px; color: var(--text-secondary);">(Customer)</span></a>
              </div>
            </div>
          </div>
        </div>`;
    },

    init() {
      const form = document.getElementById("login-form");
      form.addEventListener("submit", (e) => {
        e.preventDefault();
        const email = document.getElementById("email").value;
        const password = document.getElementById("password").value;
        const errorEl = document.getElementById("login-error");
        const btn = document.getElementById("login-btn");

        btn.disabled = true;
        btn.textContent = "Signing in...";

        setTimeout(() => {
          const result = Auth.login(email, password);
          if (result.success) {
            Router.navigate("dashboard");
          } else {
            errorEl.textContent = result.error;
            errorEl.style.display = "block";
            btn.disabled = false;
            btn.textContent = "Sign In";
          }
        }, 500);
      });
    }
  },

  RegisterPage: {
    render() {
      return `
        <div class="login-container">
          <div class="card login-card">
            <h1>RMS</h1>
            <p class="subtitle">Create Your Account</p>
            <form id="register-form">
              <div class="input-group">
                <label for="reg-name">Full Name</label>
                <input type="text" id="reg-name" placeholder="Enter your name" required>
              </div>
              <div class="input-group">
                <label for="reg-email">Email</label>
                <input type="email" id="reg-email" placeholder="Enter your email" required>
                <span class="error-msg" id="reg-email-error"></span>
              </div>
              <div class="input-group">
                <label for="reg-password">Password</label>
                <input type="password" id="reg-password" placeholder="Create a password (min 4 chars)" required>
              </div>
              <div class="input-group">
                <label for="reg-confirm">Confirm Password</label>
                <input type="password" id="reg-confirm" placeholder="Confirm your password" required>
              </div>
              <div id="register-error" style="color: var(--error); font-size: 13px; margin-bottom: 12px; display: none;"></div>
              <button type="submit" class="btn btn-primary btn-lg" id="register-btn">Create Account</button>
            </form>
            <div style="margin-top: 20px; text-align: center;">
              <span style="font-size: 13px; color: var(--text-secondary);">Already have an account?</span>
              <a href="#" onclick="event.preventDefault(); Router.navigate('login')" style="color: var(--primary); font-weight: 500; font-size: 13px; margin-left: 4px;">Sign In</a>
            </div>
          </div>
        </div>`;
    },

    init() {
      const form = document.getElementById("register-form");
      form.addEventListener("submit", (e) => {
        e.preventDefault();
        const name = document.getElementById("reg-name").value;
        const email = document.getElementById("reg-email").value;
        const password = document.getElementById("reg-password").value;
        const confirm = document.getElementById("reg-confirm").value;
        const errorEl = document.getElementById("register-error");
        const btn = document.getElementById("register-btn");

        if (password !== confirm) {
          errorEl.textContent = "Passwords do not match";
          errorEl.style.display = "block";
          return;
        }
        if (password.length < 4) {
          errorEl.textContent = "Password must be at least 4 characters";
          errorEl.style.display = "block";
          return;
        }

        btn.disabled = true;
        btn.textContent = "Creating account...";

        setTimeout(() => {
          const result = Auth.register(name, email, password);
          if (result.success) {
            Components.toast("Account created! Welcome " + name);
            Router.navigate("dashboard");
          } else {
            errorEl.textContent = result.error;
            errorEl.style.display = "block";
            btn.disabled = false;
            btn.textContent = "Create Account";
          }
        }, 500);
      });
    }
  },

  DashboardPage: {
    render() {
      const user = Auth.currentUser;

      if (user.role === "Customer") {
        const myOrders = mockOrders.filter(o => o.customerEmail === user.email);
        const myReservations = mockReservations.filter(r => r.customerId === user.id);
        const upcomingReservations = myReservations.filter(r => r.status !== "cancelled");

        return `
          <div class="stats-grid">
            <div class="card stat-card">
              <div class="stat-icon green"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/></svg></div>
              <div><div class="stat-value">${myOrders.length}</div><div class="stat-label">My Orders</div></div>
            </div>
            <div class="card stat-card">
              <div class="stat-icon blue"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2"/><path d="M16 2v4M8 2v4M3 10h18"/></svg></div>
              <div><div class="stat-value">${upcomingReservations.length}</div><div class="stat-label">Reservations</div></div>
            </div>
            <div class="card stat-card">
              <div class="stat-icon amber"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/></svg></div>
              <div><div class="stat-value">${myOrders.filter(o => o.status === "pending").length}</div><div class="stat-label">Pending</div></div>
            </div>
            <div class="card stat-card">
              <div class="stat-icon red"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 6h16M4 12h16M4 18h16"/></svg></div>
              <div><div class="stat-value">${mockMenuItems.length}</div><div class="stat-label">Menu Items</div></div>
            </div>
          </div>
          <div class="card">
            <h3 class="mb-4">Quick Actions</h3>
            <div class="flex gap-3 flex-wrap">
              <button class="btn btn-primary" onclick="Router.navigate('customerMenu')">Place New Order</button>
              <button class="btn btn-outline" onclick="Router.navigate('customerReservations')">Make Reservation</button>
            </div>
          </div>
          <div class="card mt-4">
            <h3 class="mb-4">My Recent Orders</h3>
            <div class="table-container">
              <table>
                <thead><tr><th>Order ID</th><th>Items</th><th>Total</th><th>Status</th></tr></thead>
                <tbody>
                  ${myOrders.length === 0 ? '<tr><td colspan="4" style="text-align:center;color:var(--text-secondary);">No orders yet</td></tr>' :
                    myOrders.slice(0, 5).map(o => `
                      <tr>
                        <td>#${o.id}</td>
                        <td>${o.items.reduce((sum, i) => sum + i.quantity, 0)} item(s)</td>
                        <td>$${o.total.toFixed(2)}</td>
                        <td>${Components.statusBadge(o.status)}</td>
                      </tr>`).join("")}
                </tbody>
              </table>
            </div>
          </div>
          <div class="card mt-4">
            <h3 class="mb-4">Upcoming Reservations</h3>
            <div class="table-container">
              <table>
                <thead><tr><th>Date</th><th>Time</th><th>Guests</th><th>Status</th></tr></thead>
                <tbody>
                  ${upcomingReservations.length === 0 ? '<tr><td colspan="4" style="text-align:center;color:var(--text-secondary);">No reservations yet</td></tr>' :
                    upcomingReservations.slice(0, 5).map(r => `
                      <tr>
                        <td>${r.date}</td>
                        <td>${r.time}</td>
                        <td>${r.guests}</td>
                        <td>${Components.statusBadge(r.status)}</td>
                      </tr>`).join("")}
                </tbody>
              </table>
            </div>
          </div>`;
      }

      const totalOrders = mockOrders.length;
      const pendingOrders = mockOrders.filter(o => o.status === "pending").length;
      const totalRevenue = mockOrders.filter(o => o.status === "paid").reduce((sum, o) => sum + o.total, 0);
      const menuItems = mockMenuItems.length;

      let statsHtml = `
        <div class="stats-grid">
          <div class="card stat-card">
            <div class="stat-icon green"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/></svg></div>
            <div><div class="stat-value">${totalOrders}</div><div class="stat-label">Total Orders</div></div>
          </div>
          <div class="card stat-card">
            <div class="stat-icon amber"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/></svg></div>
            <div><div class="stat-value">${pendingOrders}</div><div class="stat-label">Pending Orders</div></div>
          </div>
          <div class="card stat-card">
            <div class="stat-icon blue"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 1v22M17 5H9.5a3.5 3.5 0 000 7h5a3.5 3.5 0 010 7H6"/></svg></div>
            <div><div class="stat-value">$${totalRevenue.toFixed(2)}</div><div class="stat-label">Today's Revenue</div></div>
          </div>
          <div class="card stat-card">
            <div class="stat-icon red"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 6h16M4 12h16M4 18h16"/></svg></div>
            <div><div class="stat-value">${menuItems}</div><div class="stat-label">Menu Items</div></div>
          </div>
        </div>`;

      let quickActions = "";
      if (user.role === "Admin" || user.role === "Waiter") {
        quickActions += `<button class="btn btn-primary" onclick="Router.navigate('createOrder')">New Order</button>`;
      }
      if (user.role === "Admin") {
        quickActions += `<button class="btn btn-outline" onclick="Router.navigate('menu')">Manage Menu</button>`;
        quickActions += `<button class="btn btn-outline" onclick="Router.navigate('users')">Manage Users</button>`;
      }
      if (user.role === "Chef") {
        quickActions += `<button class="btn btn-primary" onclick="Router.navigate('kitchen')">View Kitchen</button>`;
      }
      if (user.role === "Cashier") {
        quickActions += `<button class="btn btn-primary" onclick="Router.navigate('payment')">Process Payment</button>`;
      }

      return `
        ${statsHtml}
        <div class="card">
          <h3 class="mb-4">Quick Actions</h3>
          <div class="flex gap-3 flex-wrap">${quickActions}</div>
        </div>
        <div class="card mt-4">
          <h3 class="mb-4">Recent Orders</h3>
          <div class="table-container">
            <table>
              <thead><tr><th>Order ID</th><th>Table</th><th>Status</th><th>Total</th></tr></thead>
              <tbody>
                ${mockOrders.slice(0, 5).map(o => `
                  <tr>
                    <td>#${o.id}</td>
                    <td>Table ${o.tableNumber}</td>
                    <td>${Components.statusBadge(o.status)}</td>
                    <td>$${o.total.toFixed(2)}</td>
                  </tr>`).join("")}
              </tbody>
            </table>
          </div>
        </div>`;
    },

    init() {}
  },

  MenuPage: {
    render() {
      const categories = [...new Set(mockMenuItems.map(i => i.category))];
      return `
        <div class="flex justify-between items-center mb-6">
          <div class="flex gap-2">
            <button class="btn btn-outline btn-sm filter-btn active" data-category="all">All</button>
            ${categories.map(c => `<button class="btn btn-outline btn-sm filter-btn" data-category="${c}">${c}</button>`).join("")}
          </div>
          <button class="btn btn-primary" onclick="Pages.MenuPage.openAddModal()">Add Item</button>
        </div>
        <div class="card">
          <div class="table-container">
            <table id="menu-table">
              <thead><tr><th>ID</th><th>Name</th><th>Category</th><th>Price</th><th>Available</th><th>Actions</th></tr></thead>
              <tbody id="menu-tbody">${this.renderRows(mockMenuItems)}</tbody>
            </table>
          </div>
        </div>
        ${this.getModalHtml()}`;
    },

    renderRows(items) {
      if (items.length === 0) return `<tr><td colspan="6">${Components.emptyState("No items", "No menu items found.")}</td></tr>`;
      return items.map(i => `
        <tr data-category="${i.category}">
          <td>${i.id}</td>
          <td><strong>${i.name}</strong></td>
          <td>${i.category}</td>
          <td>$${i.price.toFixed(2)}</td>
          <td>${i.available ? '<span style="color: var(--success);">&#10004;</span>' : '<span style="color: var(--error);">&#10008;</span>'}</td>
          <td>
            <button class="btn btn-outline btn-sm" onclick="Pages.MenuPage.openEditModal(${i.id})">Edit</button>
            <button class="btn btn-danger btn-sm" onclick="Pages.MenuPage.toggleAvailable(${i.id})">${i.available ? "Disable" : "Enable"}</button>
          </td>
        </tr>`).join("");
    },

    getModalHtml() {
      const formFields = (item = {}) => `
        <div class="input-group mb-4"><label>Name</label><input id="modal-name" value="${item.name || ""}" required></div>
        <div class="input-group mb-4"><label>Category</label>
          <select id="modal-category"><option ${item.category === "Appetizer" ? "selected" : ""}>Appetizer</option><option ${item.category === "Main Course" ? "selected" : ""}>Main Course</option><option ${item.category === "Dessert" ? "selected" : ""}>Dessert</option><option ${item.category === "Beverage" ? "selected" : ""}>Beverage</option></select>
        </div>
        <div class="input-group mb-4"><label>Price ($)</label><input type="number" step="0.01" id="modal-price" value="${item.price || ""}" required></div>`;

      return Components.modal("menu-modal", "Add Menu Item", formFields(),
        `<button class="btn btn-outline" onclick="Components.closeModal('menu-modal')">Cancel</button>
         <button class="btn btn-primary" id="menu-modal-save">Save</button>`);
    },

    init() {
      document.querySelectorAll(".filter-btn").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".filter-btn").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const cat = btn.dataset.category;
          const filtered = cat === "all" ? mockMenuItems : mockMenuItems.filter(i => i.category === cat);
          document.getElementById("menu-tbody").innerHTML = this.renderRows(filtered);
        });
      });

      document.getElementById("menu-modal-save").addEventListener("click", () => {
        const name = document.getElementById("modal-name").value;
        const category = document.getElementById("modal-category").value;
        const price = parseFloat(document.getElementById("modal-price").value);
        if (!name || !price) { Components.toast("Please fill all fields", "error"); return; }
        const newId = Math.max(...mockMenuItems.map(i => i.id)) + 1;
        mockMenuItems.push({ id: newId, name, category, price, available: true });
        Components.closeModal("menu-modal");
        Components.toast("Menu item added");
        Router.render();
      });
    },

    openAddModal() {
      document.getElementById("menu-modal").querySelector("h3").textContent = "Add Menu Item";
      document.getElementById("modal-name").value = "";
      document.getElementById("modal-price").value = "";
      Components.openModal("menu-modal");
    },

    openEditModal(id) {
      const item = mockMenuItems.find(i => i.id === id);
      if (!item) return;
      document.getElementById("menu-modal").querySelector("h3").textContent = "Edit Menu Item";
      document.getElementById("modal-name").value = item.name;
      document.getElementById("modal-category").value = item.category;
      document.getElementById("modal-price").value = item.price;
      document.getElementById("menu-modal-save").onclick = () => {
        item.name = document.getElementById("modal-name").value;
        item.category = document.getElementById("modal-category").value;
        item.price = parseFloat(document.getElementById("modal-price").value);
        Components.closeModal("menu-modal");
        Components.toast("Menu item updated");
        Router.render();
      };
      Components.openModal("menu-modal");
    },

    toggleAvailable(id) {
      const item = mockMenuItems.find(i => i.id === id);
      if (item) { item.available = !item.available; Components.toast(`Item ${item.available ? "enabled" : "disabled"}`); Router.render(); }
    }
  },

  CreateOrderPage: {
    cart: [],

    render() {
      const categories = [...new Set(mockMenuItems.filter(i => i.available).map(i => i.category))];
      const cartTotal = this.cart.reduce((sum, item) => sum + item.price * item.quantity, 0);

      return `
        <div style="display: grid; grid-template-columns: 1fr 380px; gap: 24px;">
          <div class="card">
            <h3 class="mb-4">Menu Items</h3>
            <div class="flex gap-2 mb-4">
              <button class="btn btn-outline btn-sm menu-filter active" data-category="all">All</button>
              ${categories.map(c => `<button class="btn btn-outline btn-sm menu-filter" data-category="${c}">${c}</button>`).join("")}
            </div>
            <div class="table-container">
              <table>
                <thead><tr><th>Name</th><th>Category</th><th>Price</th><th>Action</th></tr></thead>
                <tbody id="order-menu-tbody">${this.renderMenuRows(mockMenuItems.filter(i => i.available))}</tbody>
              </table>
            </div>
          </div>
          <div class="card" style="position: sticky; top: 96px; height: fit-content;">
            <h3 class="mb-4">Cart</h3>
            <div class="input-group mb-4"><label>Table Number</label><input type="number" id="table-number" min="1" max="50" value="1"></div>
            <div id="cart-items" style="max-height: 300px; overflow-y: auto;">
              ${this.cart.length === 0 ? Components.emptyState("Cart is empty", "Add items from the menu") : this.cart.map((item, idx) => `
                <div class="cart-item">
                  <div class="cart-item-info"><div class="cart-item-name">${item.name}</div><div class="cart-item-price">$${item.price.toFixed(2)}</div></div>
                  <div class="cart-qty">
                    <button onclick="Pages.CreateOrderPage.updateQty(${idx}, -1)">-</button>
                    <span>${item.quantity}</span>
                    <button onclick="Pages.CreateOrderPage.updateQty(${idx}, 1)">+</button>
                  </div>
                  <span style="min-width: 60px; text-align: right; font-weight: 500;">$${(item.price * item.quantity).toFixed(2)}</span>
                </div>`).join("")}
            </div>
            <div style="border-top: 1px solid var(--border); padding-top: 16px; margin-top: 16px;">
              <div class="flex justify-between mb-4"><strong>Total</strong><strong>$${cartTotal.toFixed(2)}</strong></div>
              <button class="btn btn-primary w-full" onclick="Pages.CreateOrderPage.submitOrder()" ${this.cart.length === 0 ? "disabled" : ""}>Place Order</button>
            </div>
          </div>
        </div>`;
    },

    renderMenuRows(items) {
      return items.map(i => `
        <tr>
          <td><strong>${i.name}</strong></td>
          <td>${i.category}</td>
          <td>$${i.price.toFixed(2)}</td>
          <td><button class="btn btn-primary btn-sm" onclick="Pages.CreateOrderPage.addToCart(${i.id})">Add</button></td>
        </tr>`).join("");
    },

    init() {
      this.cart = [];
      document.querySelectorAll(".menu-filter").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".menu-filter").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const cat = btn.dataset.category;
          const filtered = cat === "all" ? mockMenuItems.filter(i => i.available) : mockMenuItems.filter(i => i.available && i.category === cat);
          document.getElementById("order-menu-tbody").innerHTML = this.renderMenuRows(filtered);
        });
      });
    },

    addToCart(menuItemId) {
      const item = mockMenuItems.find(i => i.id === menuItemId);
      const existing = this.cart.find(c => c.menuItemId === menuItemId);
      if (existing) { existing.quantity++; } else { this.cart.push({ menuItemId, name: item.name, price: item.price, quantity: 1 }); }
      Router.render();
    },

    updateQty(idx, delta) {
      this.cart[idx].quantity += delta;
      if (this.cart[idx].quantity <= 0) this.cart.splice(idx, 1);
      Router.render();
    },

    submitOrder() {
      const tableNumber = parseInt(document.getElementById("table-number").value);
      if (!tableNumber || tableNumber < 1) { Components.toast("Enter a valid table number", "error"); return; }
      const total = this.cart.reduce((sum, i) => sum + i.price * i.quantity, 0);
      const newOrder = {
        id: 1000 + mockOrders.length + 1,
        tableNumber,
        status: "pending",
        items: this.cart.map(c => ({ menuItemId: c.menuItemId, quantity: c.quantity })),
        total,
        createdAt: new Date().toISOString()
      };
      mockOrders.push(newOrder);
      this.cart = [];
      Components.toast("Order placed successfully!");
      Router.navigate("orders");
    }
  },

  OrdersPage: {
    render() {
      return `
        <div class="flex justify-between items-center mb-6">
          <div class="flex gap-2">
            <button class="btn btn-outline btn-sm order-filter active" data-status="all">All</button>
            <button class="btn btn-outline btn-sm order-filter" data-status="pending">Pending</button>
            <button class="btn btn-outline btn-sm order-filter" data-status="preparing">Preparing</button>
            <button class="btn btn-outline btn-sm order-filter" data-status="served">Served</button>
            <button class="btn btn-outline btn-sm order-filter" data-status="paid">Paid</button>
          </div>
        </div>
        <div class="card">
          <div class="table-container">
            <table>
              <thead><tr><th>Order ID</th><th>Table</th><th>Items</th><th>Total</th><th>Status</th><th>Actions</th></tr></thead>
              <tbody id="orders-tbody">${this.renderRows(mockOrders)}</tbody>
            </table>
          </div>
        </div>`;
    },

    renderRows(orders) {
      if (orders.length === 0) return `<tr><td colspan="6">${Components.emptyState("No orders", "No orders found.")}</td></tr>`;
      return orders.map(o => {
        const itemCount = o.items.reduce((sum, i) => sum + i.quantity, 0);
        const actions = Auth.hasRole("Admin", "Waiter") ? this.getStatusActions(o) : "";
        return `
          <tr>
            <td><strong>#${o.id}</strong></td>
            <td>Table ${o.tableNumber}</td>
            <td>${itemCount} item(s)</td>
            <td>$${o.total.toFixed(2)}</td>
            <td>${Components.statusBadge(o.status)}</td>
            <td>${actions}</td>
          </tr>`;
      }).join("");
    },

    getStatusActions(order) {
      if (order.status === "pending") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${order.id}, 'preparing')">Start Preparing</button>`;
      if (order.status === "preparing") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${order.id}, 'served')">Mark Served</button>`;
      return "";
    },

    init() {
      document.querySelectorAll(".order-filter").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".order-filter").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const status = btn.dataset.status;
          const filtered = status === "all" ? mockOrders : mockOrders.filter(o => o.status === status);
          document.getElementById("orders-tbody").innerHTML = this.renderRows(filtered);
        });
      });
    },

    updateStatus(orderId, status) {
      const order = mockOrders.find(o => o.id === orderId);
      if (order) { order.status = status; Components.toast(`Order #${orderId} updated to ${status}`); Router.render(); }
    }
  },

  KitchenPage: {
    render() {
      const kitchenOrders = mockOrders.filter(o => ["pending", "preparing"].includes(o.status));
      if (kitchenOrders.length === 0) {
        return Components.emptyState("No active orders", "All orders are completed or none placed yet.");
      }

      return `
        <div class="stats-grid mb-6">
          <div class="card stat-card">
            <div class="stat-icon amber"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/></svg></div>
            <div><div class="stat-value">${mockOrders.filter(o => o.status === "pending").length}</div><div class="stat-label">Pending</div></div>
          </div>
          <div class="card stat-card">
            <div class="stat-icon blue"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 6V4m-2 2h4"/></svg></div>
            <div><div class="stat-value">${mockOrders.filter(o => o.status === "preparing").length}</div><div class="stat-label">Preparing</div></div>
          </div>
        </div>
        <div style="display: grid; grid-template-columns: repeat(auto-fill, minmax(320px, 1fr)); gap: 20px;">
          ${kitchenOrders.map(o => this.renderKitchenCard(o)).join("")}
        </div>`;
    },

    renderKitchenCard(order) {
      const items = getOrderItems(order);
      const isPending = order.status === "pending";
      return `
        <div class="card kitchen-order ${order.status}">
          <div class="flex justify-between items-center mb-4">
            <h3>Order #${order.id}</h3>
            ${Components.statusBadge(order.status)}
          </div>
          <p style="color: var(--text-secondary); margin-bottom: 12px;">Table ${order.tableNumber}</p>
          <div style="margin-bottom: 16px;">
            ${items.map(i => `<div class="flex justify-between" style="padding: 4px 0;"><span>${i.quantity}x ${i.name}</span></div>`).join("")}
          </div>
          <button class="btn ${isPending ? 'btn-primary' : 'btn-secondary'} w-full" onclick="Pages.KitchenPage.updateStatus(${order.id})">
            ${isPending ? "Start Preparing" : "Mark Served"}
          </button>
        </div>`;
    },

    init() {
      this.interval = setInterval(() => Router.render(), 30000);
    },

    updateStatus(orderId) {
      const order = mockOrders.find(o => o.id === orderId);
      if (!order) return;
      order.status = order.status === "pending" ? "preparing" : "served";
      Components.toast(`Order #${orderId} -> ${order.status}`);
      Router.render();
    }
  },

  PaymentPage: {
    render() {
      const payableOrders = mockOrders.filter(o => o.status === "served");
      return `
        <div class="flex justify-between items-center mb-6">
          <h3>Orders Ready for Payment</h3>
        </div>
        ${payableOrders.length === 0 ? Components.emptyState("No payments pending", "No orders are ready for payment.") : `
        <div class="card">
          <div class="table-container">
            <table>
              <thead><tr><th>Order ID</th><th>Table</th><th>Items</th><th>Total</th><th>Action</th></tr></thead>
              <tbody>
                ${payableOrders.map(o => {
                  const itemCount = o.items.reduce((sum, i) => sum + i.quantity, 0);
                  return `
                    <tr>
                      <td><strong>#${o.id}</strong></td>
                      <td>Table ${o.tableNumber}</td>
                      <td>${itemCount} item(s)</td>
                      <td>$${o.total.toFixed(2)}</td>
                      <td><button class="btn btn-primary btn-sm" onclick="Pages.PaymentPage.openPaymentModal(${o.id})">Process Payment</button></td>
                    </tr>`;
                }).join("")}
              </tbody>
            </table>
          </div>
        </div>
        <h3 class="mb-4 mt-4">Recent Payments</h3>
        <div class="card">
          <div class="table-container">
            <table>
              <thead><tr><th>Payment ID</th><th>Order</th><th>Amount</th><th>Method</th></tr></thead>
              <tbody>
                ${mockPayments.map(p => `
                  <tr>
                    <td>#${p.id}</td>
                    <td>#${p.orderId}</td>
                    <td>$${p.amount.toFixed(2)}</td>
                    <td><span class="badge badge-paid">${p.method.charAt(0).toUpperCase() + p.method.slice(1)}</span></td>
                  </tr>`).join("")}
              </tbody>
            </table>
          </div>
        </div>`}
        ${this.getPaymentModal()}`;
    },

    getPaymentModal() {
      return Components.modal("payment-modal", "Process Payment", `
        <div id="payment-bill"></div>
        <div class="input-group mt-4"><label>Payment Method</label>
          <select id="payment-method"><option value="cash">Cash</option><option value="card">Card</option><option value="mobile">Mobile</option></select>
        </div>`,
        `<button class="btn btn-outline" onclick="Components.closeModal('payment-modal')">Cancel</button>
         <button class="btn btn-primary" id="payment-confirm">Confirm Payment</button>`);
    },

    init() {
      document.getElementById("payment-confirm")?.addEventListener("click", () => {
        const orderId = parseInt(document.getElementById("payment-confirm").dataset.orderId);
        const method = document.getElementById("payment-method").value;
        this.completePayment(orderId, method);
      });
    },

    openPaymentModal(orderId) {
      const order = mockOrders.find(o => o.id === orderId);
      if (!order) return;
      const items = getOrderItems(order);
      document.getElementById("payment-bill").innerHTML = `
        <div style="background: var(--bg); padding: 16px; border-radius: var(--radius);">
          <h4 style="margin-bottom: 12px;">Order #${order.id} - Table ${order.tableNumber}</h4>
          ${items.map(i => `<div class="flex justify-between" style="padding: 4px 0;"><span>${i.quantity}x ${i.name}</span><span>$${i.subtotal.toFixed(2)}</span></div>`).join("")}
          <div class="flex justify-between" style="border-top: 1px solid var(--border); padding-top: 8px; margin-top: 8px; font-weight: 700;"><span>Total</span><span>$${order.total.toFixed(2)}</span></div>
        </div>`;
      document.getElementById("payment-confirm").dataset.orderId = orderId;
      Components.openModal("payment-modal");
    },

    completePayment(orderId, method) {
      const order = mockOrders.find(o => o.id === orderId);
      if (!order) return;
      order.status = "paid";
      mockPayments.push({ id: mockPayments.length + 1, orderId, amount: order.total, method });
      Components.closeModal("payment-modal");
      Components.toast("Payment processed successfully!");
      Router.render();
    }
  },

  UserManagementPage: {
    render() {
      return `
        <div class="flex justify-between items-center mb-6">
          <h3>All Users</h3>
          <button class="btn btn-primary" onclick="Pages.UserManagementPage.openAddModal()">Add User</button>
        </div>
        <div class="card">
          <div class="table-container">
            <table>
              <thead><tr><th>ID</th><th>Name</th><th>Email</th><th>Role</th><th>Actions</th></tr></thead>
              <tbody>
                ${mockUsers.map(u => `
                  <tr>
                    <td>${u.id}</td>
                    <td><strong>${u.name}</strong></td>
                    <td>${u.email}</td>
                    <td>${Components.roleBadge(u.role)}</td>
                    <td>
                      <button class="btn btn-outline btn-sm" onclick="Pages.UserManagementPage.openEditModal(${u.id})">Edit</button>
                      ${u.id !== 1 ? `<button class="btn btn-danger btn-sm" onclick="Pages.UserManagementPage.deleteUser(${u.id})">Delete</button>` : ""}
                    </td>
                  </tr>`).join("")}
              </tbody>
            </table>
          </div>
        </div>
        ${this.getModalHtml()}`;
    },

    getModalHtml() {
      const formFields = (user = {}) => `
        <div class="input-group mb-4"><label>Name</label><input id="user-name" value="${user.name || ""}" required></div>
        <div class="input-group mb-4"><label>Email</label><input type="email" id="user-email" value="${user.email || ""}" required></div>
        <div class="input-group mb-4"><label>Password</label><input type="password" id="user-password" placeholder="${user.id ? 'Leave blank to keep current' : 'Required'}"></div>
        <div class="input-group mb-4"><label>Role</label>
          <select id="user-role"><option ${user.role === "Admin" ? "selected" : ""}>Admin</option><option ${user.role === "Waiter" ? "selected" : ""}>Waiter</option><option ${user.role === "Chef" ? "selected" : ""}>Chef</option><option ${user.role === "Cashier" ? "selected" : ""}>Cashier</option></select>
        </div>`;

      return Components.modal("user-modal", "Add User", formFields(),
        `<button class="btn btn-outline" onclick="Components.closeModal('user-modal')">Cancel</button>
         <button class="btn btn-primary" id="user-modal-save">Save</button>`);
    },

    init() {
      document.getElementById("user-modal-save").addEventListener("click", () => {
        const name = document.getElementById("user-name").value;
        const email = document.getElementById("user-email").value;
        const password = document.getElementById("user-password").value;
        const role = document.getElementById("user-role").value;
        if (!name || !email) { Components.toast("Please fill all fields", "error"); return; }

        const editId = document.getElementById("user-modal-save").dataset.editId;
        if (editId) {
          const user = mockUsers.find(u => u.id === parseInt(editId));
          if (user) {
            user.name = name; user.email = email; user.role = role;
            if (password) user.password = password;
            Components.toast("User updated");
          }
        } else {
          if (!password) { Components.toast("Password required for new user", "error"); return; }
          const newId = Math.max(...mockUsers.map(u => u.id)) + 1;
          mockUsers.push({ id: newId, name, email, password, role });
          Components.toast("User added");
        }
        Components.closeModal("user-modal");
        Router.render();
      });
    },

    openAddModal() {
      document.getElementById("user-modal").querySelector("h3").textContent = "Add User";
      document.getElementById("modal-name") && (document.getElementById("user-name").value = "");
      document.getElementById("user-email").value = "";
      document.getElementById("user-password").value = "";
      delete document.getElementById("user-modal-save").dataset.editId;
      Components.openModal("user-modal");
    },

    openEditModal(id) {
      const user = mockUsers.find(u => u.id === id);
      if (!user) return;
      document.getElementById("user-modal").querySelector("h3").textContent = "Edit User";
      document.getElementById("user-name").value = user.name;
      document.getElementById("user-email").value = user.email;
      document.getElementById("user-password").value = "";
      document.getElementById("user-role").value = user.role;
      document.getElementById("user-modal-save").dataset.editId = id;
      Components.openModal("user-modal");
    },

    deleteUser(id) {
      Components.confirmDialog("Are you sure you want to delete this user?", () => {
        const idx = mockUsers.findIndex(u => u.id === id);
        if (idx > -1) { mockUsers.splice(idx, 1); Components.toast("User deleted"); Router.render(); }
      });
    }
  },

  CustomerMenuPage: {
    cart: [],

    render() {
      const categories = [...new Set(mockMenuItems.filter(i => i.available).map(i => i.category))];
      const cartTotal = this.cart.reduce((sum, item) => sum + item.price * item.quantity, 0);

      return `
        <div style="display: grid; grid-template-columns: 1fr 380px; gap: 24px;">
          <div class="card">
            <h3 class="mb-4">Menu</h3>
            <div class="flex gap-2 mb-4 flex-wrap">
              <button class="btn btn-outline btn-sm menu-filter active" data-category="all">All</button>
              ${categories.map(c => `<button class="btn btn-outline btn-sm menu-filter" data-category="${c}">${c}</button>`).join("")}
            </div>
            <div class="table-container">
              <table>
                <thead><tr><th>Name</th><th>Category</th><th>Price</th><th></th></tr></thead>
                <tbody id="customer-menu-tbody">${this.renderMenuRows(mockMenuItems.filter(i => i.available))}</tbody>
              </table>
            </div>
          </div>
          <div class="card" style="position: sticky; top: 96px; height: fit-content;">
            <h3 class="mb-4">Your Cart</h3>
            <div id="customer-cart-items" style="max-height: 300px; overflow-y: auto;">
              ${this.cart.length === 0 ? Components.emptyState("Cart is empty", "Add items from the menu") : this.cart.map((item, idx) => `
                <div class="cart-item">
                  <div class="cart-item-info"><div class="cart-item-name">${item.name}</div><div class="cart-item-price">$${item.price.toFixed(2)}</div></div>
                  <div class="cart-qty">
                    <button onclick="Pages.CustomerMenuPage.updateQty(${idx}, -1)">-</button>
                    <span>${item.quantity}</span>
                    <button onclick="Pages.CustomerMenuPage.updateQty(${idx}, 1)">+</button>
                  </div>
                  <span style="min-width: 60px; text-align: right; font-weight: 500;">$${(item.price * item.quantity).toFixed(2)}</span>
                </div>`).join("")}
            </div>
            <div style="border-top: 1px solid var(--border); padding-top: 16px; margin-top: 16px;">
              <div class="flex justify-between mb-4"><strong>Total</strong><strong>$${cartTotal.toFixed(2)}</strong></div>
              <button class="btn btn-primary w-full" onclick="Pages.CustomerMenuPage.submitOrder()" ${this.cart.length === 0 ? "disabled" : ""}>Place Order</button>
            </div>
          </div>
        </div>`;
    },

    renderMenuRows(items) {
      return items.map(i => `
        <tr>
          <td><strong>${i.name}</strong></td>
          <td>${i.category}</td>
          <td>$${i.price.toFixed(2)}</td>
          <td><button class="btn btn-primary btn-sm" onclick="Pages.CustomerMenuPage.addToCart(${i.id})">Add</button></td>
        </tr>`).join("");
    },

    init() {
      this.cart = [];
      document.querySelectorAll(".menu-filter").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".menu-filter").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const cat = btn.dataset.category;
          const filtered = cat === "all" ? mockMenuItems.filter(i => i.available) : mockMenuItems.filter(i => i.available && i.category === cat);
          document.getElementById("customer-menu-tbody").innerHTML = this.renderMenuRows(filtered);
        });
      });
    },

    addToCart(menuItemId) {
      const item = mockMenuItems.find(i => i.id === menuItemId);
      const existing = this.cart.find(c => c.menuItemId === menuItemId);
      if (existing) { existing.quantity++; } else { this.cart.push({ menuItemId, name: item.name, price: item.price, quantity: 1 }); }
      Router.render();
    },

    updateQty(idx, delta) {
      this.cart[idx].quantity += delta;
      if (this.cart[idx].quantity <= 0) this.cart.splice(idx, 1);
      Router.render();
    },

    submitOrder() {
      if (this.cart.length === 0) { Components.toast("Cart is empty", "error"); return; }
      const total = this.cart.reduce((sum, i) => sum + i.price * i.quantity, 0);
      const newOrder = {
        id: 1000 + mockOrders.length + 1,
        customerEmail: Auth.currentUser.email,
        customerName: Auth.currentUser.name,
        tableNumber: 0,
        status: "pending",
        items: this.cart.map(c => ({ menuItemId: c.menuItemId, quantity: c.quantity })),
        total,
        createdAt: new Date().toISOString()
      };
      mockOrders.push(newOrder);
      this.cart = [];
      Components.toast("Order placed successfully!");
      Router.navigate("customerOrders");
    }
  },

  CustomerOrdersPage: {
    render() {
      const myOrders = mockOrders.filter(o => o.customerEmail === Auth.currentUser.email);
      return `
        <div class="card">
          <h3 class="mb-4">My Orders</h3>
          <div class="table-container">
            <table>
              <thead><tr><th>Order ID</th><th>Date</th><th>Items</th><th>Total</th><th>Status</th></tr></thead>
              <tbody>
                ${myOrders.length === 0 ? `<tr><td colspan="5">${Components.emptyState("No orders", "You haven't placed any orders yet.")}</td></tr>`
                  : myOrders.map(o => {
                    const itemCount = o.items.reduce((sum, i) => sum + i.quantity, 0);
                    return `
                      <tr>
                        <td><strong>#${o.id}</strong></td>
                        <td>${new Date(o.createdAt).toLocaleDateString()}</td>
                        <td>${itemCount} item(s)</td>
                        <td>$${o.total.toFixed(2)}</td>
                        <td>${Components.statusBadge(o.status)}</td>
                      </tr>`;
                  }).join("")}
              </tbody>
            </table>
          </div>
        </div>`;
    },
    init() {}
  },

  CustomerReservationsPage: {
    editingId: null,

    render() {
      const user = Auth.currentUser;
      const myReservations = mockReservations.filter(r => r.customerId === user.id);
      const isEditing = this.editingId !== null;
      const editData = isEditing ? mockReservations.find(r => r.id === this.editingId) : {};

      return `
        <div class="card mb-6">
          <h3 class="mb-4">${isEditing ? "Edit Reservation" : "Make a Reservation"}</h3>
          <form id="reservation-form" style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 16px; align-items: end;">
            <div class="input-group">
              <label>Date</label>
              <input type="date" id="res-date" value="${editData.date || ""}" required>
            </div>
            <div class="input-group">
              <label>Time</label>
              <input type="time" id="res-time" value="${editData.time || ""}" required>
            </div>
            <div class="input-group">
              <label>Number of Guests</label>
              <input type="number" id="res-guests" min="1" max="20" value="${editData.guests || 2}" required>
            </div>
            <div style="grid-column: span 3;">
              <button type="submit" class="btn btn-primary">${isEditing ? "Update Reservation" : "Reserve a Table"}</button>
              ${isEditing ? `<button type="button" class="btn btn-outline" onclick="Pages.CustomerReservationsPage.cancelEdit()">Cancel</button>` : ""}
            </div>
          </form>
        </div>
        <div class="card">
          <h3 class="mb-4">My Reservations</h3>
          <div class="table-container">
            <table>
              <thead><tr><th>Date</th><th>Time</th><th>Guests</th><th>Status</th><th>Actions</th></tr></thead>
              <tbody>
                ${myReservations.length === 0 ? `<tr><td colspan="5">${Components.emptyState("No reservations", "You haven't made any reservations yet.")}</td></tr>`
                  : myReservations.map(r => `
                    <tr>
                      <td>${r.date}</td>
                      <td>${r.time}</td>
                      <td>${r.guests}</td>
                      <td>${Components.statusBadge(r.status)}</td>
                      <td>
                        ${r.status !== "cancelled" ? `
                          <button class="btn btn-outline btn-sm" onclick="Pages.CustomerReservationsPage.editReservation(${r.id})">Edit</button>
                          <button class="btn btn-danger btn-sm" onclick="Pages.CustomerReservationsPage.cancelReservation(${r.id})">Cancel</button>
                        ` : ""}
                      </td>
                    </tr>`).join("")}
              </tbody>
            </table>
          </div>
        </div>`;
    },

    init() {
      this.editingId = null;
      const form = document.getElementById("reservation-form");
      if (form) {
        form.addEventListener("submit", (e) => {
          e.preventDefault();
          const date = document.getElementById("res-date").value;
          const time = document.getElementById("res-time").value;
          const guests = parseInt(document.getElementById("res-guests").value);
          if (!date || !time || !guests) { Components.toast("Please fill all fields", "error"); return; }

          if (this.editingId) {
            const res = mockReservations.find(r => r.id === this.editingId);
            if (res) { res.date = date; res.time = time; res.guests = guests; }
            this.editingId = null;
            Components.toast("Reservation updated!");
          } else {
            const newId = Math.max(0, ...mockReservations.map(r => r.id)) + 1;
            mockReservations.push({ id: newId, customerId: Auth.currentUser.id, date, time, guests, status: "pending", createdAt: new Date().toISOString() });
            Components.toast("Reservation made! We'll confirm shortly.");
          }
          Router.render();
        });
      }
    },

    editReservation(id) {
      this.editingId = id;
      Router.render();
    },

    cancelEdit() {
      this.editingId = null;
      Router.render();
    },

    cancelReservation(id) {
      Components.confirmDialog("Cancel this reservation?", () => {
        const res = mockReservations.find(r => r.id === id);
        if (res) { res.status = "cancelled"; Components.toast("Reservation cancelled"); Router.render(); }
      });
    }
  }
};
