const Pages = {

  /* ──────────────── HOMEPAGE (public) ──────────────── */
  HomePage: {
    data: [],
    query: "",

    async render() {
      try { this.data = await API.getMenu(true); } catch { this.data = []; }
      const cuisines = [...new Set(this.data.map(i => i.cuisine).filter(Boolean))];
      const categories = [...new Set(this.data.map(i => i.category))];
      const filtered = this.data.filter(i => !this.query || i.name.toLowerCase().includes(this.query.toLowerCase()));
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
                <p>Fresh ingredients from around the world, expertly prepared with care.</p>
              </div>
            </section>
            <section class="menu-section">
              <div class="menu-filters" style="display: flex; justify-content: space-between; align-items: center; gap: 16px; margin-bottom: 32px; flex-wrap: wrap;">
                <input type="text" id="home-search" placeholder="Search menu..." class="search-input" style="max-width: 320px;">
                <div class="flex gap-2" style="flex-wrap: wrap;">
                  <button class="filter-btn active" data-cuisine="all">All</button>
                  ${cuisines.map(c => `<button class="filter-btn" data-cuisine="${c}">${c}</button>`).join("")}
                </div>
              </div>
              <div class="menu-grid" id="menu-grid">${this.renderCards(this.data)}</div>
            </section>
          </main>
          <footer class="public-footer"><p>&copy; 2026 RMS - Restaurant Management System. All rights reserved.</p></footer>
        </div>`;
    },

    renderCards(items) {
      if (!items.length) return '<p class="empty-message">No menu items available.</p>';
      return items.map(i => `
        <div class="menu-card" data-cuisine="${i.cuisine || ''}" onclick="Pages.HomePage.showDetail(${i.id})">
          ${i.imageUrl ? `<img class="menu-card-img" src="${i.imageUrl}" alt="${i.name}" loading="lazy">` : '<div class="menu-card-img-placeholder"><svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="#ccc" stroke-width="2"><path d="M3 3h18v18H3zM12 8v8m-4-4h8"/></svg></div>'}
          <div class="menu-card-body">
            <div class="menu-card-header">
              <h3>${i.name}</h3>
              <span class="menu-card-price">${Currency.format(i.price)}</span>
            </div>
            <span class="menu-card-category">${i.cuisine ? i.cuisine + ' · ' : ''}${i.category}</span>
            ${i.prePrepared ? '<span class="badge badge-paid" style="margin-top:8px;display:inline-block;">Pre-prepared</span>' : ''}
          </div>
        </div>`).join("");
    },

    showDetail(id) {
      const item = this.data.find(i => i.id === id);
      if (item) Components.showItemDetail(item, { authenticated: false });
    },

    init() {
      const searchInput = document.getElementById("home-search");
      if (searchInput) {
        searchInput.addEventListener("input", () => {
          this.filterMenu();
        });
      }
      document.querySelectorAll(".filter-btn").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".filter-btn").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          this.filterMenu();
        });
      });
    },

    filterMenu() {
      const cuisine = document.querySelector(".filter-btn.active")?.dataset.cuisine || "all";
      const query = document.getElementById("home-search")?.value.toLowerCase() || "";
      const filtered = this.data.filter(i => {
        const matchesCuisine = cuisine === "all" || i.cuisine === cuisine;
        const matchesQuery = i.name.toLowerCase().includes(query) || 
                             (i.cuisine && i.cuisine.toLowerCase().includes(query)) ||
                             i.category.toLowerCase().includes(query);
        return matchesCuisine && matchesQuery;
      });
      document.getElementById("menu-grid").innerHTML = this.renderCards(filtered);
    }
  },

  /* ──────────────── LOGIN PAGE ──────────────── */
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
              </div>
              <div class="input-group">
                <label for="password">Password</label>
                <input type="password" id="password" placeholder="Enter your password" required>
              </div>
              <div id="login-error" style="color: var(--error); font-size: 13px; margin-bottom: 12px; display: none;"></div>
              <button type="submit" class="btn btn-primary btn-lg" id="login-btn">Sign In</button>
            </form>
            <div style="margin-top: 20px; text-align: center;">
              <span style="font-size: 13px; color: var(--text-secondary);">Don't have an account?</span>
              <a href="#" onclick="event.preventDefault(); Router.navigate('register')" style="color: var(--primary); font-weight: 500; font-size: 13px; margin-left: 4px;">Register here</a>
            </div>
            <div style="margin-top: 24px; padding-top: 20px; border-top: 1px solid var(--border);">
              <p style="font-size: 12px; color: var(--text-secondary); margin-bottom: 8px; font-weight: 500;">Demo Accounts:</p>
              <div style="display: flex; flex-direction: column; gap: 4px;">
                ${["admin@rms.com / admin123", "waiter@rms.com / waiter123", "chef@rms.com / chef123", "cashier@rms.com / cashier123", "alice@example.com / alice123"].map(a => {
                  const [e, p] = a.split(" / ");
                  return `<a href="#" onclick="event.preventDefault(); document.getElementById('email').value='${e}'; document.getElementById('password').value='${p}'; document.getElementById('login-btn').click()" style="font-size: 12px; color: var(--primary); padding: 4px 8px; border-radius: 4px;" onmouseover="this.style.background='var(--bg)'" onmouseout="this.style.background='transparent'">${a}</a>`;
                }).join("")}
              </div>
            </div>
          </div>
        </div>`;
    },

    init() {
      document.getElementById("login-form").addEventListener("submit", async (e) => {
        e.preventDefault();
        const email = document.getElementById("email").value;
        const password = document.getElementById("password").value;
        const errorEl = document.getElementById("login-error");
        const btn = document.getElementById("login-btn");
        btn.disabled = true; btn.textContent = "Signing in...";
        const result = await Auth.login(email, password);
        if (result.success) {
          Router.navigate("dashboard");
        } else {
          errorEl.textContent = result.error; errorEl.style.display = "block";
          btn.disabled = false; btn.textContent = "Sign In";
        }
      });
    }
  },

  /* ──────────────── REGISTER PAGE ──────────────── */
  RegisterPage: {
    render() {
      return `
        <div class="login-container">
          <div class="card login-card">
            <h1>RMS</h1>
            <p class="subtitle">Create Your Account</p>
            <form id="register-form">
              <div class="input-group"><label>Full Name</label><input type="text" id="reg-name" placeholder="Enter your name" required></div>
              <div class="input-group"><label>Email</label><input type="email" id="reg-email" placeholder="Enter your email" required></div>
              <div class="input-group"><label>Password</label><input type="password" id="reg-password" placeholder="Create a password (min 4 chars)" required></div>
              <div class="input-group"><label>Confirm Password</label><input type="password" id="reg-confirm" placeholder="Confirm your password" required></div>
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
      document.getElementById("register-form").addEventListener("submit", async (e) => {
        e.preventDefault();
        const name = document.getElementById("reg-name").value;
        const email = document.getElementById("reg-email").value;
        const password = document.getElementById("reg-password").value;
        const confirm = document.getElementById("reg-confirm").value;
        const errorEl = document.getElementById("register-error");
        const btn = document.getElementById("register-btn");
        if (password !== confirm) { errorEl.textContent = "Passwords do not match"; errorEl.style.display = "block"; return; }
        if (password.length < 4) { errorEl.textContent = "Password must be at least 4 characters"; errorEl.style.display = "block"; return; }
        btn.disabled = true; btn.textContent = "Creating account...";
        const result = await Auth.register(name, email, password);
        if (result.success) {
          Components.toast("Account created! Welcome " + name);
          Router.navigate("dashboard");
        } else {
          errorEl.textContent = result.error; errorEl.style.display = "block";
          btn.disabled = false; btn.textContent = "Create Account";
        }
      });
    }
  },

  /* ──────────────── DASHBOARD ──────────────── */
  DashboardPage: {
    orders: [], menuItems: [], reservations: [],

    async render() {
      const user = Auth.currentUser;
      try {
        if (user.role === "Customer") {
          this.orders = await API.getMyOrders();
          this.reservations = await API.getMyReservations();
        } else {
          this.orders = await API.getOrders();
          this.menuItems = await API.getMenu();
        }
      } catch { }

      if (user.role === "Customer") {
        return this.renderCustomerDashboard();
      }
      return this.renderStaffDashboard();
    },

    renderCustomerDashboard() {
      const myOrders = this.orders;
      const myReservations = this.reservations;
      return `
        <div class="stats-grid">
          <div class="card stat-card">
            <div class="stat-icon green"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/></svg></div>
            <div><div class="stat-value">${myOrders.length}</div><div class="stat-label">My Orders</div></div>
          </div>
          <div class="card stat-card">
            <div class="stat-icon blue"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2"/><path d="M16 2v4M8 2v4M3 10h18"/></svg></div>
            <div><div class="stat-value">${myReservations.length}</div><div class="stat-label">Reservations</div></div>
          </div>
          <div class="card stat-card">
            <div class="stat-icon amber"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/></svg></div>
            <div><div class="stat-value">${Cart.count}</div><div class="stat-label">Cart Items</div></div>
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
          <div class="table-container"><table><thead><tr><th>Order ID</th><th>Items</th><th>Total</th><th>Type</th><th>Status</th></tr></thead><tbody>
            ${myOrders.length === 0 ? '<tr><td colspan="5" style="text-align:center;color:var(--text-secondary);">No orders yet</td></tr>' :
              myOrders.slice(0, 5).map(o => `<tr><td>#${o.id}</td><td>${o.items.reduce((s, i) => s + i.quantity, 0)} item(s)</td><td>${Currency.format(o.total)}</td><td>${o.orderType || 'DINE_IN'}</td><td>${Components.statusBadge(o.status)}</td></tr>`).join("")}
          </tbody></table></div>
        </div>
        <div class="card mt-4">
          <h3 class="mb-4">Upcoming Reservations</h3>
          <div class="table-container"><table><thead><tr><th>Date</th><th>Time</th><th>Guests</th><th>Status</th></tr></thead><tbody>
            ${myReservations.length === 0 ? '<tr><td colspan="4" style="text-align:center;color:var(--text-secondary);">No reservations yet</td></tr>' :
              myReservations.slice(0, 5).map(r => `<tr><td>${r.date}</td><td>${r.time}</td><td>${r.guests}</td><td>${Components.statusBadge(r.status)}</td></tr>`).join("")}
          </tbody></table></div>
        </div>`;
    },

    renderStaffDashboard() {
      const totalOrders = this.orders.length;
      const pendingOrders = this.orders.filter(o => o.status === "PENDING").length;
      const totalRevenue = this.orders.filter(o => o.status === "PAID").reduce((s, o) => s + o.total, 0);
      return `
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
            <div><div class="stat-value">${Currency.format(totalRevenue)}</div><div class="stat-label">Revenue</div></div>
          </div>
        </div>
        <div class="card">
          <h3 class="mb-4">Quick Actions</h3>
          <div class="flex gap-3 flex-wrap">
            ${Auth.hasRole("Admin", "Waiter") ? '<button class="btn btn-primary" onclick="Router.navigate(\'createOrder\')">New Order</button>' : ''}
            ${Auth.hasRole("Admin") ? '<button class="btn btn-outline" onclick="Router.navigate(\'menu\')">Manage Menu</button><button class="btn btn-outline" onclick="Router.navigate(\'users\')">Manage Users</button>' : ''}
            ${Auth.hasRole("Chef") ? '<button class="btn btn-primary" onclick="Router.navigate(\'kitchen\')">View Kitchen</button>' : ''}
            ${Auth.hasRole("Cashier") ? '<button class="btn btn-primary" onclick="Router.navigate(\'payment\')">Process Payment</button>' : ''}
          </div>
        </div>
        <div class="card mt-4">
          <h3 class="mb-4">Recent Orders</h3>
          <div class="table-container"><table><thead><tr><th>Order</th><th>Table</th><th>Type</th><th>Total</th><th>Status</th></tr></thead><tbody>
            ${this.orders.slice(0, 5).map(o => `<tr><td>#${o.id}</td><td>${o.tableNumber || '-'}</td><td>${o.orderType || 'DINE_IN'}</td><td>${Currency.format(o.total)}</td><td>${Components.statusBadge(o.status)}</td></tr>`).join("")}
          </tbody></table></div>
        </div>`;
    },

    init() {}
  },

  /* ──────────────── MENU MANAGEMENT (Admin/Waiter) ──────────────── */
  MenuPage: {
    data: [],
    editingId: null,

    async render() {
      try { this.data = await API.getMenu(); } catch { this.data = []; }
      const categories = [...new Set(this.data.map(i => i.category))];
      return `
        <div class="flex justify-between items-center mb-6 flex-wrap gap-4">
          <div class="flex gap-2 items-center flex-wrap">
            <input type="text" id="menu-search" placeholder="Search items..." class="search-input" style="max-width: 240px;">
            <button class="btn btn-outline btn-sm filter-btn active" data-category="all">All</button>
            ${categories.map(c => `<button class="btn btn-outline btn-sm filter-btn" data-category="${c}">${c}</button>`).join("")}
          </div>
          <button class="btn btn-primary" onclick="Pages.MenuPage.openAddModal()">Add Item</button>
        </div>
        <div class="card">
          <div class="table-container"><table><thead><tr><th>Name</th><th>Cuisine</th><th>Category</th><th>Price</th><th>Prepared</th><th>Available</th><th>Actions</th></tr></thead>
            <tbody id="menu-tbody">${this.renderRows(this.data)}</tbody>
          </table></div>
        </div>
        ${this.getModalHtml()}`;
    },

    renderRows(items) {
      if (!items.length) return '<tr><td colspan="7">' + Components.emptyState("No items", "No menu items found.") + '</td></tr>';
      return items.map(i => `<tr data-category="${i.category}">
        <td><strong>${i.name}</strong></td>
        <td>${i.cuisine || '-'}</td>
        <td>${i.category}</td>
        <td>${Currency.format(i.price)}</td>
        <td>${i.prePrepared ? '<span class="badge badge-paid">Yes</span>' : '<span style="color:var(--text-secondary)">No</span>'}</td>
        <td>${i.available ? '<span style="color:var(--success)">&#10004;</span>' : '<span style="color:var(--error)">&#10008;</span>'}</td>
        <td>
          <button class="btn btn-outline btn-sm" onclick="Pages.MenuPage.openEditModal(${i.id})">Edit</button>
          <button class="btn btn-danger btn-sm" onclick="Pages.MenuPage.toggleAvailable(${i.id})">${i.available ? "Disable" : "Enable"}</button>
        </td>
      </tr>`).join("");
    },

    getModalHtml() {
      return Components.modal("menu-modal", "Add Menu Item", `
        <div class="input-group mb-4"><label>Name</label><input id="modal-name" required></div>
        <div class="input-group mb-4"><label>Category</label>
          <select id="modal-category"><option>FOOD</option><option>DRINK</option><option>DESSERT</option></select></div>
        <div class="input-group mb-4"><label>Cuisine</label><input id="modal-cuisine" placeholder="e.g. Cameroonian, Italian"></div>
        <div class="input-group mb-4"><label>Price (USD)</label><input type="number" step="0.01" id="modal-price" required></div>
        <div class="input-group mb-4"><label>Image URL</label><input id="modal-image" placeholder="https://..."></div>
        <label style="display:flex;align-items:center;gap:8px;"><input type="checkbox" id="modal-preprepared"> Pre-prepared food</label>`,
        `<button class="btn btn-outline" onclick="Components.closeModal('menu-modal')">Cancel</button>
         <button class="btn btn-primary" id="menu-modal-save">Save</button>`);
    },

    init() {
      const searchInput = document.getElementById("menu-search");
      if (searchInput) {
        searchInput.addEventListener("input", () => {
          this.filterMenu();
        });
      }
      document.querySelectorAll(".filter-btn").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".filter-btn").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          this.filterMenu();
        });
      });
      document.getElementById("menu-modal-save").addEventListener("click", () => this.saveItem());
    },

    async saveItem() {
      const name = document.getElementById("modal-name").value;
      const category = document.getElementById("modal-category").value;
      const cuisine = document.getElementById("modal-cuisine").value;
      const price = parseFloat(document.getElementById("modal-price").value);
      const imageUrl = document.getElementById("modal-image").value;
      const prePrepared = document.getElementById("modal-preprepared").checked;
      if (!name || !price) { Components.toast("Please fill required fields", "error"); return; }
      try {
        if (this.editingId) {
          await API.updateMenuItem(this.editingId, { name, price, category, cuisine, imageUrl, prePrepared, available: true });
          Components.toast("Menu item updated");
        } else {
          await API.createMenuItem({ name, price, category, cuisine, imageUrl, prePrepared, available: true });
          Components.toast("Menu item added");
        }
        this.editingId = null;
        Components.closeModal("menu-modal");
        Router.render();
      } catch (err) { Components.toast(err.message, "error"); }
    },

    openAddModal() {
      this.editingId = null;
      document.getElementById("menu-modal").querySelector("h3").textContent = "Add Menu Item";
      ["modal-name", "modal-cuisine", "modal-image"].forEach(id => document.getElementById(id).value = "");
      document.getElementById("modal-price").value = "";
      document.getElementById("modal-preprepared").checked = false;
      Components.openModal("menu-modal");
    },

    openEditModal(id) {
      const item = this.data.find(i => i.id === id);
      if (!item) return;
      this.editingId = id;
      document.getElementById("menu-modal").querySelector("h3").textContent = "Edit Menu Item";
      document.getElementById("modal-name").value = item.name;
      document.getElementById("modal-category").value = item.category;
      document.getElementById("modal-cuisine").value = item.cuisine || "";
      document.getElementById("modal-price").value = item.price;
      document.getElementById("modal-image").value = item.imageUrl || "";
      document.getElementById("modal-preprepared").checked = item.prePrepared || false;
      Components.openModal("menu-modal");
    },

    async toggleAvailable(id) {
      const item = this.data.find(i => i.id === id);
      if (!item) return;
      try {
        await API.updateMenuItem(id, { name: item.name, price: item.price, category: item.category, cuisine: item.cuisine, imageUrl: item.imageUrl, prePrepared: item.prePrepared, available: !item.available });
        Components.toast(`Item ${!item.available ? "enabled" : "disabled"}`);
        Router.render();
      } catch (err) { Components.toast(err.message, "error"); }
    }
  },

  /* ──────────────── CREATE ORDER (Waiter/Admin) ──────────────── */
  CreateOrderPage: {
    menuData: [],
    query: "",

    async render() {
      try { this.menuData = await API.getMenu(true); } catch { this.menuData = []; }
      const categories = [...new Set(this.menuData.map(i => i.category))];
      const cartItems = Cart.items;
      const cartTotal = Cart.total;
      const cartCount = Cart.count;
      const filtered = this.menuData.filter(i => !this.query || i.name.toLowerCase().includes(this.query.toLowerCase()));
      return `
        <div style="display: grid; grid-template-columns: 1fr 380px; gap: 24px;">
          <div class="card">
            <h3 class="mb-4">Menu Items</h3>
            <div class="flex gap-2 mb-4 flex-wrap">
              <button class="btn btn-outline btn-sm menu-filter active" data-category="all">All</button>
              ${categories.map(c => `<button class="btn btn-outline btn-sm menu-filter" data-category="${c}">${c}</button>`).join("")}
            </div>
            <input type="text" class="search-input mb-4" placeholder="Search menu items..." value="${this.query}" oninput="Pages.CreateOrderPage.query = this.value; document.getElementById('order-menu-tbody').innerHTML = Pages.CreateOrderPage.renderRows(Pages.CreateOrderPage.menuData.filter(i => !Pages.CreateOrderPage.query || i.name.toLowerCase().includes(Pages.CreateOrderPage.query.toLowerCase())))">
            <div class="table-container"><table><thead><tr><th>Name</th><th>Price</th><th></th></tr></thead>
              <tbody id="order-menu-tbody">${this.renderRows(filtered)}</tbody>
            </table></div>
          </div>
            <h2>New Order</h2>
            <p class="order-setup-sub">Select order type and table to get started</p>

            <div class="order-type-grid">
              <button class="order-type-btn active" data-type="DINE_IN" onclick="Pages.CreateOrderPage.selectType('DINE_IN')">
                <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
                  <path d="M3 12h18M3 6h18M3 18h18"/>
                  <rect x="8" y="9" width="8" height="9" rx="1"/>
                </svg>
                <span>Dine In</span>
              </button>
              <button class="order-type-btn" data-type="TAKEAWAY" onclick="Pages.CreateOrderPage.selectType('TAKEAWAY')">
                <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
                  <path d="M6 2L3 6v14a2 2 0 002 2h14a2 2 0 002-2V6l-3-4z"/>
                  <path d="M3 6h18M16 10a4 4 0 01-8 0"/>
                </svg>
                <span>Takeaway</span>
              </button>
              <button class="order-type-btn" data-type="DELIVERY" onclick="Pages.CreateOrderPage.selectType('DELIVERY')">
                <svg width="32" height="32" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5">
                  <rect x="1" y="3" width="15" height="13" rx="1"/>
                  <path d="M16 8h4l3 5v4h-7V8zM5.5 21a2.5 2.5 0 100-5 2.5 2.5 0 000 5zM18.5 21a2.5 2.5 0 100-5 2.5 2.5 0 000 5z"/>
                </svg>
                <span>Delivery</span>
              </button>
            </div>

            <div id="table-input-section" class="order-table-section">
              <label class="order-table-label">Table Number</label>
              <div class="order-table-row">
                <button class="table-adj-btn" onclick="Pages.CreateOrderPage.adjustTable(-1)">−</button>
                <input type="number" id="setup-table-number" class="order-table-input" min="1" max="99" value="1">
                <button class="table-adj-btn" onclick="Pages.CreateOrderPage.adjustTable(1)">+</button>
              </div>
            </div>

            <button class="btn btn-primary btn-lg w-full order-start-btn" onclick="Pages.CreateOrderPage.startOrder()">
              <svg width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2">
                <circle cx="9" cy="21" r="1"/><circle cx="20" cy="21" r="1"/>
                <path d="M1 1h4l2.68 13.39a2 2 0 002 1.61h9.72a2 2 0 001.99-1.77l.67-6.23H6"/>
              </svg>
              Take Order
            </button>
          </div>
        </div>`;
    },

    renderStep2(categories) {
      const cartItems = Cart.items;
      const cartTotal = Cart.total;
      const typeLabel = this.orderType === "DINE_IN" ? `Table ${this.tableNumber}` : this.orderType === "TAKEAWAY" ? "Takeaway" : "Delivery";
      return `
        <div class="tablet-order-layout">
          <!-- MENU PANEL -->
          <div class="tablet-menu-panel">
            <div class="tablet-menu-header">
              <button class="btn btn-outline btn-sm" onclick="Pages.CreateOrderPage.goBack()">
                <svg width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M19 12H5M12 19l-7-7 7-7"/></svg>
                Back
              </button>
              <div class="tablet-order-info">
                <span class="badge badge-preparing">${typeLabel}</span>
                <span style="color:var(--text-secondary);font-size:13px;">Tap items to add to order</span>
              </div>
            </div>
            <div class="tablet-category-bar">
              <button class="tab-cat-btn active" data-category="all" onclick="Pages.CreateOrderPage.filterCat('all', this)">All</button>
              ${categories.map(c => `<button class="tab-cat-btn" data-category="${c}" onclick="Pages.CreateOrderPage.filterCat('${c}', this)">${c}</button>`).join("")}
            </div>
            <div class="tablet-menu-grid" id="tablet-menu-grid">
              ${this.renderMenuCards(this.menuData)}
            </div>
          </div>

          <!-- CART PANEL -->
          <div class="tablet-cart-panel">
            <div class="tablet-cart-header">
              <h3>Order Summary</h3>
              <span class="badge badge-admin">${typeLabel}</span>
            </div>
            <div class="tablet-cart-items" id="tablet-cart-items">
              ${this.renderCartItems(cartItems)}
            </div>
            <div class="tablet-cart-footer">
              <div class="tablet-cart-total">
                <span>Total</span>
                <strong>${Currency.format(cartTotal)}</strong>
              </div>
              <button class="btn btn-primary btn-lg w-full" onclick="Pages.CreateOrderPage.submitOrder()"
                ${!cartItems.length ? "disabled" : ""} id="place-order-btn">
                ${cartItems.length ? `Place Order (${cartItems.reduce((s,i)=>s+i.quantity,0)} items)` : "Add items to order"}
              </button>
              ${cartItems.length ? `<button class="btn btn-outline w-full" style="margin-top:8px;" onclick="Pages.CreateOrderPage.clearCart()">Clear All</button>` : ""}
            </div>
          </div>
        </div>`;
    },

    renderMenuCards(items) {
      if (!items.length) return `<p style="color:var(--text-secondary);grid-column:1/-1;text-align:center;padding:40px;">No items available</p>`;
      return items.map(i => {
        const inCart = Cart.items.find(c => c.menuItemId === i.id);
        return `
          <div class="tablet-menu-card ${inCart ? 'in-cart' : ''}" onclick="Pages.CreateOrderPage.addToCart(${i.id})">
            <div class="tablet-menu-card-emoji">${this.categoryIcon(i.category)}</div>
            <div class="tablet-menu-card-name">${i.name}</div>
            ${i.cuisine ? `<div class="tablet-menu-card-cuisine">${i.cuisine}</div>` : ""}
            <div class="tablet-menu-card-price">${Currency.format(i.price)}</div>
            ${inCart ? `<div class="tablet-menu-card-qty-badge">×${inCart.quantity}</div>` : ""}
            ${i.prePrepared ? `<div class="tablet-menu-card-tag">Quick</div>` : ""}
          </div>`;
      }).join("");
    },

    renderCartItems(cartItems) {
      if (!cartItems.length) return `
        <div class="tablet-cart-empty">
          <svg width="48" height="48" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1.5" style="opacity:0.3">
            <circle cx="9" cy="21" r="1"/><circle cx="20" cy="21" r="1"/>
            <path d="M1 1h4l2.68 13.39a2 2 0 002 1.61h9.72a2 2 0 001.99-1.77l.67-6.23H6"/>
          </svg>
          <p>No items yet</p>
          <span>Tap menu items to add them</span>
        </div>`;
      return cartItems.map((item, idx) => `
        <div class="tablet-cart-item">
          <div class="tablet-cart-item-info">
            <div class="tablet-cart-item-name">${item.name}</div>
            <div class="tablet-cart-item-unit">${Currency.format(item.price)} each</div>
          </div>
          <div class="tablet-cart-item-controls">
            <button class="tablet-qty-btn" onclick="Pages.CreateOrderPage.updateQty(${idx}, -1)">−</button>
            <span class="tablet-qty-num">${item.quantity}</span>
            <button class="tablet-qty-btn" onclick="Pages.CreateOrderPage.updateQty(${idx}, 1)">+</button>
          </div>
          <div class="tablet-cart-item-subtotal">${Currency.format(item.price * item.quantity)}</div>
        </div>`).join("");
    },

    categoryIcon(cat) {
      if (!cat) return "🍽️";
      const c = cat.toUpperCase();
      if (c === "FOOD") return "🍛";
      if (c === "DRINK") return "🥤";
      if (c === "DESSERT") return "🍰";
      return "🍽️";
    },

    selectType(type) {
      this.orderType = type;
      document.querySelectorAll(".order-type-btn").forEach(b => b.classList.remove("active"));
      document.querySelector(`[data-type="${type}"]`).classList.add("active");
      const tableSection = document.getElementById("table-input-section");
      if (tableSection) tableSection.style.display = type === "DINE_IN" ? "block" : "none";
    },

    adjustTable(delta) {
      const input = document.getElementById("setup-table-number");
      if (!input) return;
      const val = Math.max(1, Math.min(99, parseInt(input.value || 1) + delta));
      input.value = val;
    },

    startOrder() {
      const tableInput = document.getElementById("setup-table-number");
      if (this.orderType === "DINE_IN") {
        const t = parseInt(tableInput?.value || 1);
        if (!t || t < 1) { Components.toast("Enter a valid table number", "error"); return; }
        this.tableNumber = t;
      }
      Cart.clear();
      this.step = 2;
      Router.render();
    },

    goBack() {
      this.step = 1;
      Cart.clear();
      Router.render();
    },

    filterCat(cat, btn) {
      document.querySelectorAll(".tab-cat-btn").forEach(b => b.classList.remove("active"));
      btn.classList.add("active");
      const filtered = cat === "all" ? this.menuData : this.menuData.filter(i => i.category === cat);
      document.getElementById("tablet-menu-grid").innerHTML = this.renderMenuCards(filtered);
    },

    addToCart(menuItemId) {
      const item = this.menuData.find(i => i.id === menuItemId);
      if (!item) return;
      Cart.add(item);
      // Partial refresh — only update cart panel and menu badges
      const cartItems = Cart.items;
      const cartTotal = Cart.total;
      const cartPanel = document.getElementById("tablet-cart-items");
      if (cartPanel) cartPanel.innerHTML = this.renderCartItems(cartItems);
      const footerTotal = document.querySelector(".tablet-cart-total strong");
      if (footerTotal) footerTotal.textContent = Currency.format(cartTotal);
      const placeBtn = document.getElementById("place-order-btn");
      if (placeBtn) {
        placeBtn.disabled = !cartItems.length;
        placeBtn.textContent = cartItems.length ? `Place Order (${cartItems.reduce((s,i)=>s+i.quantity,0)} items)` : "Add items to order";
      }
      // Update card badges
      const grid = document.getElementById("tablet-menu-grid");
      if (grid) {
        grid.querySelectorAll(".tablet-menu-card").forEach(card => {
          card.classList.remove("in-cart");
          const existingBadge = card.querySelector(".tablet-menu-card-qty-badge");
          if (existingBadge) existingBadge.remove();
        });
        cartItems.forEach(ci => {
          const onclick = `Pages.CreateOrderPage.addToCart(${ci.menuItemId})`;
          const matching = Array.from(grid.querySelectorAll(".tablet-menu-card"))
            .find(el => el.getAttribute("onclick") === onclick);
          if (matching) {
            matching.classList.add("in-cart");
            const badge = document.createElement("div");
            badge.className = "tablet-menu-card-qty-badge";
            badge.textContent = `×${ci.quantity}`;
            matching.appendChild(badge);
          }
        });
      }
      // refresh clear button
      const footer = document.querySelector(".tablet-cart-footer");
      if (footer) {
        const existing = footer.querySelector(".btn-outline");
        if (cartItems.length && !existing) {
          const clearBtn = document.createElement("button");
          clearBtn.className = "btn btn-outline w-full";
          clearBtn.style.marginTop = "8px";
          clearBtn.onclick = () => Pages.CreateOrderPage.clearCart();
          clearBtn.textContent = "Clear All";
          footer.appendChild(clearBtn);
        } else if (!cartItems.length && existing) {
          existing.remove();
        }
      }
    },

    updateQty(idx, delta) {
      Cart.updateQty(idx, delta);
      const cartItems = Cart.items;
      const cartTotal = Cart.total;
      const cartPanel = document.getElementById("tablet-cart-items");
      if (cartPanel) cartPanel.innerHTML = this.renderCartItems(cartItems);
      const footerTotal = document.querySelector(".tablet-cart-total strong");
      if (footerTotal) footerTotal.textContent = Currency.format(cartTotal);
      const placeBtn = document.getElementById("place-order-btn");
      if (placeBtn) {
        placeBtn.disabled = !cartItems.length;
        placeBtn.textContent = cartItems.length ? `Place Order (${cartItems.reduce((s,i)=>s+i.quantity,0)} items)` : "Add items to order";
      }
      // Refresh menu card badges
      const grid = document.getElementById("tablet-menu-grid");
      if (grid) {
        grid.querySelectorAll(".tablet-menu-card").forEach(card => {
          card.classList.remove("in-cart");
          const b = card.querySelector(".tablet-menu-card-qty-badge");
          if (b) b.remove();
        });
        cartItems.forEach(ci => {
          const onclick = `Pages.CreateOrderPage.addToCart(${ci.menuItemId})`;
          const matching = Array.from(grid.querySelectorAll(".tablet-menu-card"))
            .find(el => el.getAttribute("onclick") === onclick);
          if (matching) {
            matching.classList.add("in-cart");
            const badge = document.createElement("div");
            badge.className = "tablet-menu-card-qty-badge";
            badge.textContent = `×${ci.quantity}`;
            matching.appendChild(badge);
          }
        });
      }
    },

    clearCart() {
      Cart.clear();
      const cartPanel = document.getElementById("tablet-cart-items");
      if (cartPanel) cartPanel.innerHTML = this.renderCartItems([]);
      const footerTotal = document.querySelector(".tablet-cart-total strong");
      if (footerTotal) footerTotal.textContent = Currency.format(0);
      const placeBtn = document.getElementById("place-order-btn");
      if (placeBtn) { placeBtn.disabled = true; placeBtn.textContent = "Add items to order"; }
      const clearBtn = document.querySelector(".tablet-cart-footer .btn-outline");
      if (clearBtn) clearBtn.remove();
      const grid = document.getElementById("tablet-menu-grid");
      if (grid) {
        grid.querySelectorAll(".tablet-menu-card").forEach(card => {
          card.classList.remove("in-cart");
          const b = card.querySelector(".tablet-menu-card-qty-badge");
          if (b) b.remove();
        });
      }
    },

    async submitOrder() {
      const items = Cart.items;
      if (!items.length) { Components.toast("Cart is empty", "error"); return; }
      const tableNumber = this.orderType === "DINE_IN" ? this.tableNumber : 0;
      try {
        await API.createOrder({
          tableNumber,
          orderType: this.orderType,
          items: items.map(i => ({ menuItemId: i.menuItemId, quantity: i.quantity }))
        });
        Cart.clear();
        this.step = 1;
        Components.toast("Order placed successfully! 🎉");
        Router.navigate("orders");
      } catch (err) { Components.toast(err.message || "Failed to place order", "error"); }
    },

    init() {
      // Step 1 init: nothing extra needed; step 2 is all inline handlers
    }
  },

  /* ──────────────── ORDERS (Staff) ──────────────── */
  OrdersPage: {
    data: [],

    async render() {
      try { this.data = await API.getOrders(); } catch { this.data = []; }
      return `
        <div class="flex justify-between items-center mb-6">
          <div class="flex gap-2">
            <button class="btn btn-outline btn-sm order-filter active" data-status="all">All</button>
            ${["PENDING", "PREPARING", "READY", "SERVED", "PAID"].map(s =>
              `<button class="btn btn-outline btn-sm order-filter" data-status="${s}">${s.charAt(0) + s.slice(1).toLowerCase()}</button>`
            ).join("")}
          </div>
        </div>
        <div class="card">
          <div class="table-container"><table><thead><tr><th>Order</th><th>Table</th><th>Type</th><th>Items</th><th>Total</th><th>Status</th><th>Actions</th></tr></thead>
            <tbody id="orders-tbody">${this.renderRows(this.data)}</tbody>
          </table></div>
        </div>`;
    },

    renderRows(orders) {
      if (!orders.length) return '<tr><td colspan="7">' + Components.emptyState("No orders", "No orders found.") + '</td></tr>';
      return orders.map(o => {
        const itemCount = o.items.reduce((s, i) => s + i.quantity, 0);
        return `<tr>
          <td><strong>#${o.id}</strong></td>
          <td>${o.tableNumber || '-'}</td>
          <td>${o.orderType || 'DINE_IN'}</td>
          <td>${itemCount} item(s)</td>
          <td>${Currency.format(o.total)}</td>
          <td>${Components.statusBadge(o.status)}</td>
          <td>${this.getActions(o)}</td>
        </tr>`;
      }).join("");
    },

    getActions(o) {
      const role = Auth.currentUser.role;
      if (role === "Admin") {
        if (o.status === "PENDING") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'PREPARING')">Start</button>`;
        if (o.status === "PREPARING") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'READY')">Mark Ready</button>`;
        if (o.status === "READY") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'SERVED')">Serve</button>`;
      }
      if (role === "Waiter") {
        if (o.status === "READY") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'SERVED')">Serve</button>`;
      }
      if (role === "Chef") {
        if (o.status === "PENDING") return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'PREPARING')">Accept</button>`;
        if (o.status === "PREPARING") {
          if (o.items.some(i => i.prePrepared)) {
            return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'READY')">Mark Ready</button>`;
          }
          return `<button class="btn btn-primary btn-sm" onclick="Pages.OrdersPage.updateStatus(${o.id}, 'READY')">Done</button>`;
        }
      }
      return "";
    },

    init() {
      document.querySelectorAll(".order-filter").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".order-filter").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const status = btn.dataset.status;
          const filtered = status === "all" ? this.data : this.data.filter(o => o.status === status);
          document.getElementById("orders-tbody").innerHTML = this.renderRows(filtered);
        });
      });
    },

    async updateStatus(orderId, status) {
      try {
        await API.updateOrderStatus(orderId, status);
        Components.toast(`Order #${orderId} -> ${status}`);
        Router.render();
      } catch (err) { Components.toast(err.message, "error"); }
    }
  },

  /* ──────────────── KITCHEN ──────────────── */
  KitchenPage: {
    data: [],

    async render() {
      try { this.data = await API.getOrders(); } catch { this.data = []; }
      const kitchenOrders = this.data.filter(o => ["PENDING", "PREPARING"].includes(o.status));
      if (!kitchenOrders.length) return Components.emptyState("No active orders", "All orders are completed.");
      return `
        <div class="stats-grid mb-6">
          <div class="card stat-card"><div class="stat-icon amber"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 6v6l4 2"/></svg></div>
            <div><div class="stat-value">${this.data.filter(o => o.status === "PENDING").length}</div><div class="stat-label">Pending</div></div>
          </div>
          <div class="card stat-card"><div class="stat-icon blue"><svg width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 6V4m-2 2h4"/></svg></div>
            <div><div class="stat-value">${this.data.filter(o => o.status === "PREPARING").length}</div><div class="stat-label">Preparing</div></div>
          </div>
        </div>
        <div style="display: grid; grid-template-columns: repeat(auto-fill, minmax(320px, 1fr)); gap: 20px;">
          ${kitchenOrders.map(o => this.renderCard(o)).join("")}
        </div>`;
    },

    renderCard(order) {
      const isPending = order.status === "PENDING";
      return `
        <div class="card kitchen-order ${order.status.toLowerCase()}">
          <div class="flex justify-between items-center mb-4">
            <h3>Order #${order.id}</h3>
            ${Components.statusBadge(order.status)}
          </div>
          <p style="color: var(--text-secondary); margin-bottom: 12px;">${order.tableNumber ? 'Table ' + order.tableNumber : 'Takeaway'}</p>
          <div style="margin-bottom: 16px;">
            ${order.items.map(i => `<div class="flex justify-between" style="padding: 4px 0;">
              <span>${i.quantity}x ${i.name}${i.prePrepared ? ' <span class="badge badge-paid" style="font-size:10px;">Pre-prepared</span>' : ''}</span>
            </div>`).join("")}
          </div>
          <button class="btn ${isPending ? 'btn-primary' : 'btn-secondary'} w-full" onclick="Pages.KitchenPage.updateStatus(${order.id})">
            ${isPending ? "Start Preparing" : "Mark Ready"}
          </button>
        </div>`;
    },

    init() {
      if (this.interval) clearInterval(this.interval);
      this.interval = setInterval(() => { if (Router.currentPage === "kitchen") Router.render(); }, 30000);
    },

    async updateStatus(orderId) {
      const order = this.data.find(o => o.id === orderId);
      if (!order) return;
      const newStatus = order.status === "PENDING" ? "PREPARING" : "READY";
      try {
        await API.updateOrderStatus(orderId, newStatus);
        Components.toast(`Order #${orderId} -> ${newStatus}`);
        Router.render();
      } catch (err) { Components.toast(err.message, "error"); }
    }
  },

  /* ──────────────── PAYMENT (Cashier/Admin) ──────────────── */
  PaymentPage: {
    orders: [],
    payments: [],

    async render() {
      try { this.orders = await API.getOrders("SERVED"); } catch { this.orders = []; }
      try { this.payments = await API.getPayments(); } catch { this.payments = []; }
      return `
        <div class="flex justify-between items-center mb-6"><h3>Orders Ready for Payment</h3></div>
        ${!this.orders.length ? Components.emptyState("No payments pending", "No orders are ready for payment.") : `
        <div class="card">
          <div class="table-container"><table><thead><tr><th>Order ID</th><th>Table</th><th>Items</th><th>Total</th><th>Action</th></tr></thead><tbody>
            ${this.orders.map(o => `<tr>
              <td><strong>#${o.id}</strong></td>
              <td>${o.tableNumber || '-'}</td>
              <td>${o.items.reduce((s, i) => s + i.quantity, 0)} item(s)</td>
              <td>${Currency.format(o.total)}</td>
              <td><button class="btn btn-primary btn-sm" onclick="Pages.PaymentPage.openPaymentModal(${o.id})">Process Payment</button></td>
            </tr>`).join("")}
          </tbody></table></div>
        </div>`}
        <h3 class="mb-4 mt-4">Recent Payments</h3>
        <div class="card">
          <div class="table-container"><table><thead><tr><th>Payment ID</th><th>Order</th><th>Amount</th><th>Method</th></tr></thead><tbody>
            ${!this.payments.length ? '<tr><td colspan="4" style="text-align:center;color:var(--text-secondary);">No payments recorded</td></tr>' :
              this.payments.map(p => `<tr><td>#${p.id}</td><td>#${p.paymentId}</td><td>${Currency.format(p.amount)}</td><td><span class="badge badge-paid">${p.method}</span></td></tr>`).join("")}
          </tbody></table></div>
        </div>
        ${this.getModalHtml()}`;
    },

    getModalHtml() {
      return Components.modal("payment-modal", "Process Payment", `
        <div id="payment-bill"></div>
        <div class="input-group mt-4"><label>Payment Method</label>
          <select id="payment-method"><option value="CASH">Cash</option><option value="CARD">Card</option><option value="MOBILE">Mobile</option></select>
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
      const order = this.orders.find(o => o.id === orderId);
      if (!order) return;
      document.getElementById("payment-bill").innerHTML = `
        <div style="background: var(--bg); padding: 16px; border-radius: var(--radius);">
          <h4 style="margin-bottom: 12px;">Order #${order.id}${order.tableNumber ? ' - Table ' + order.tableNumber : ''}</h4>
          ${order.items.map(i => `<div class="flex justify-between" style="padding:4px 0;"><span>${i.quantity}x ${i.name}</span><span>${Currency.format(i.subtotal)}</span></div>`).join("")}
          <div class="flex justify-between" style="border-top:1px solid var(--border);padding-top:8px;margin-top:8px;font-weight:700;"><span>Total</span><span>${Currency.format(order.total)}</span></div>
        </div>`;
      document.getElementById("payment-confirm").dataset.orderId = orderId;
      Components.openModal("payment-modal");
    },

    async completePayment(orderId, method) {
      const order = this.orders.find(o => o.id === orderId);
      if (!order) return;
      try {
        await API.processPayment({ orderId, amount: order.total, method });
        Components.closeModal("payment-modal");
        Components.toast("Payment processed!");
        Router.render();
      } catch (err) { Components.toast(err.message, "error"); }
    }
  },

  /* ──────────────── USER MANAGEMENT (Admin) ──────────────── */
  UserManagementPage: {
    data: [],
    editingId: null,

    async render() {
      try {
        const allUsers = await API.getUsers();
        this.data = allUsers.filter(u => u.role && ["Admin", "Waiter", "Chef", "Cashier"].includes(u.role));
      } catch {
        this.data = [];
      }
      return `
        <div class="flex justify-between items-center mb-6">
          <h3>Staff Management</h3>
          <button class="btn btn-primary" onclick="Pages.UserManagementPage.openAddModal()">Add Staff</button>
        </div>
        <div class="card">
          <div class="table-container"><table><thead><tr><th>Name</th><th>Email</th><th>Role</th><th>Actions</th></tr></thead><tbody>
            ${this.data.map(u => `<tr>
              <td><strong>${u.name || u.username}</strong></td>
              <td>${u.email || u.username}</td>
              <td>${Components.roleBadge(u.role)}</td>
              <td>
                <button class="btn btn-outline btn-sm" onclick="Pages.UserManagementPage.openEditModal('${u.userType || 'staff'}', ${u.id})">Edit</button>
                <button class="btn btn-danger btn-sm" onclick="Pages.UserManagementPage.deleteUser('${u.userType || 'staff'}', ${u.id})">Delete</button>
              </td>
            </tr>`).join("")}
          </tbody></table></div>
        </div>
        ${this.getModalHtml()}`;
    },

    getModalHtml() {
      return Components.modal("user-modal", "Add User", `
        <div class="input-group mb-4"><label>Name</label><input id="user-name" required></div>
        <div class="input-group mb-4"><label>Email</label><input type="email" id="user-email" required></div>
        <div class="input-group mb-4"><label>Password</label><input type="password" id="user-password" placeholder="Required for new user"></div>
        <div class="input-group mb-4"><label>Role</label>
          <select id="user-role"><option>Admin</option><option>Waiter</option><option>Chef</option><option>Cashier</option></select>
        </div>`,
        `<button class="btn btn-outline" onclick="Components.closeModal('user-modal')">Cancel</button>
         <button class="btn btn-primary" id="user-modal-save">Save</button>`);
    },

    init() {
      document.getElementById("user-modal-save").addEventListener("click", () => this.saveUser());
    },

    async saveUser() {
      const name = document.getElementById("user-name").value;
      const email = document.getElementById("user-email").value;
      const password = document.getElementById("user-password").value;
      const role = document.getElementById("user-role").value;
      if (!name || !email) { Components.toast("Please fill all fields", "error"); return; }
      try {
        if (this.editingId) {
          await API.updateUser("staff", this.editingId, { name, email, password: password || undefined });
          Components.toast("User updated");
        } else {
          if (!password) { Components.toast("Password required", "error"); return; }
          await API.createStaff({ name, email, password, role, department: role.toLowerCase() });
          Components.toast("User added");
        }
        this.editingId = null;
        Components.closeModal("user-modal");
        Router.render();
      } catch (err) { Components.toast(err.message, "error"); }
    },

    openAddModal() {
      this.editingId = null;
      document.getElementById("user-modal").querySelector("h3").textContent = "Add User";
      document.getElementById("user-name").value = "";
      document.getElementById("user-email").value = "";
      document.getElementById("user-password").value = "";
      Components.openModal("user-modal");
    },

    openEditModal(type, id) {
      this.editingId = id;
      const user = this.data.find(u => u.id === id && (u.userType || 'customer') === type);
      if (!user) return;
      document.getElementById("user-modal").querySelector("h3").textContent = "Edit User";
      document.getElementById("user-name").value = user.name || user.username;
      document.getElementById("user-email").value = user.email || user.username;
      document.getElementById("user-password").value = "";
      document.getElementById("user-role").value = user.role || 'Customer';
      Components.openModal("user-modal");
    },

    async deleteUser(type, id) {
      Components.confirmDialog("Delete this user?", async () => {
        try { await API.deleteUser(type, id); Components.toast("User deleted"); Router.render(); }
        catch (err) { Components.toast(err.message, "error"); }
      });
    }
  },

  /* ──────────────── CUSTOMER MENU (with Cart) ──────────────── */
  CustomerMenuPage: {
    menuData: [],
    query: "",

    async render() {
      try { this.menuData = await API.getMenu(true); } catch { this.menuData = []; }
      const cuisines = [...new Set(this.menuData.map(i => i.cuisine).filter(Boolean))];
      const cartItems = Cart.items;
      const cartTotal = Cart.total;
      const cartCount = Cart.count;
      const filtered = this.menuData.filter(i => !this.query || i.name.toLowerCase().includes(this.query.toLowerCase()));
      return `
        <div style="display: grid; grid-template-columns: 1fr 380px; gap: 24px;">
          <div class="card">
            <h3 class="mb-4">Menu</h3>
            <div class="flex gap-2 mb-4 flex-wrap">
              <button class="btn btn-outline btn-sm menu-filter active" data-cuisine="all">All</button>
              ${cuisines.map(c => `<button class="btn btn-outline btn-sm menu-filter" data-cuisine="${c}">${c}</button>`).join("")}
            </div>
            <input type="text" class="search-input mb-4" placeholder="Search menu items..." value="${this.query}" oninput="Pages.CustomerMenuPage.query = this.value; document.getElementById('customer-menu-grid').innerHTML = Pages.CustomerMenuPage.renderCards(Pages.CustomerMenuPage.menuData.filter(i => !Pages.CustomerMenuPage.query || i.name.toLowerCase().includes(Pages.CustomerMenuPage.query.toLowerCase())))">
            <div id="customer-menu-grid" style="display: grid; grid-template-columns: repeat(auto-fill, minmax(220px, 1fr)); gap: 16px;">
              ${this.renderCards(filtered)}
            </div>
          </div>
          <div class="card" style="position: sticky; top: 96px;">
            <div class="flex justify-between items-center mb-4">
              <h3>Your Cart (${cartCount})</h3>
              <button class="btn btn-outline btn-sm" onclick="Cart.clear(); Router.render()" ${!cartItems.length ? 'disabled' : ''}>Clear</button>
            </div>
            <div id="customer-cart-items" style="max-height: 350px; overflow-y: auto;">
              ${!cartItems.length ? Components.emptyState("Cart is empty", "Browse the menu and add items") :
                cartItems.map((item, idx) => `<div class="cart-item">
                  <div class="cart-item-info"><div class="cart-item-name">${item.name}</div><div class="cart-item-price">${Currency.format(item.price)}</div></div>
                  <div class="cart-qty">
                    <button onclick="Pages.CustomerMenuPage.updateQty(${idx}, -1)">-</button>
                    <span>${item.quantity}</span>
                    <button onclick="Pages.CustomerMenuPage.updateQty(${idx}, 1)">+</button>
                  </div>
                  <span style="min-width: 60px;text-align:right;font-weight:500;">${Currency.format(item.price * item.quantity)}</span>
                </div>`).join("")}
            </div>
            <div style="border-top:1px solid var(--border);padding-top:16px;margin-top:16px;">
              <div class="flex justify-between mb-4"><strong>Total</strong><strong style="font-size:18px;">${Currency.format(cartTotal)}</strong></div>
              <button class="btn btn-primary w-full mb-2" onclick="Pages.CustomerMenuPage.submitOrder()" ${!cartItems.length ? "disabled" : ""}>Place Order</button>
              <p style="font-size:12px;color:var(--text-secondary);text-align:center;">Your order will be prepared for pickup/delivery</p>
            </div>
          </div>
        </div>`;
    },

    renderCards(items) {
      if (!items.length) return '<p class="empty-message">No items available</p>';
      return items.map(i => `
        <div class="menu-card" data-cuisine="${i.cuisine || ''}" onclick="Pages.CustomerMenuPage.showDetail(${i.id})">
          ${i.imageUrl ? `<img class="menu-card-img" src="${i.imageUrl}" alt="${i.name}" loading="lazy">` : '<div class="menu-card-img-placeholder"><svg width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="#ccc" stroke-width="2"><path d="M3 3h18v18H3zM12 8v8m-4-4h8"/></svg></div>'}
          <div class="menu-card-body">
            <div class="menu-card-header">
              <h3>${i.name}</h3>
              <span class="menu-card-price">${Currency.format(i.price)}</span>
            </div>
            <span class="menu-card-category">${i.cuisine || ''}</span>
            ${i.prePrepared ? '<div><span class="badge badge-paid" style="font-size:10px;">Ready to serve</span></div>' : ''}
          </div>
        </div>`).join("");
    },

    showDetail(id) {
      const item = this.menuData.find(i => i.id === id);
      if (item) Components.showItemDetail(item, { authenticated: true, onAddToCart: `Pages.CustomerMenuPage.addToCart(${id})` });
    },

    init() {
      document.querySelectorAll(".menu-filter").forEach(btn => {
        btn.addEventListener("click", () => {
          document.querySelectorAll(".menu-filter").forEach(b => b.classList.remove("active"));
          btn.classList.add("active");
          const cuisine = btn.dataset.cuisine;
          const filtered = cuisine === "all" ? this.menuData : this.menuData.filter(i => i.cuisine === cuisine);
          document.getElementById("customer-menu-grid").innerHTML = this.renderCards(filtered);
        });
      });
    },

    addToCart(menuItemId) {
      const item = this.menuData.find(i => i.id === menuItemId);
      if (!item) return;
      Cart.add(item);
      Router.render();
    },

    updateQty(idx, delta) {
      Cart.updateQty(idx, delta);
      Router.render();
    },

    async submitOrder() {
      const items = Cart.items;
      if (!items.length) { Components.toast("Cart is empty", "error"); return; }
      try {
        await API.createOrder({
          tableNumber: 0,
          orderType: "TAKEAWAY",
          items: items.map(i => ({ menuItemId: i.menuItemId, quantity: i.quantity }))
        });
        Cart.clear();
        Components.toast("Order placed! We'll notify you when ready.");
        Router.navigate("customerOrders");
      } catch (err) { Components.toast(err.message || "Failed to place order", "error"); }
    }
  },

  /* ──────────────── CUSTOMER ORDERS ──────────────── */
  CustomerOrdersPage: {
    data: [],

    async render() {
      try { this.data = await API.getMyOrders(); } catch { this.data = []; }
      return `
        <div class="card">
          <h3 class="mb-4">My Orders</h3>
          <div class="table-container"><table><thead><tr><th>Order</th><th>Date</th><th>Items</th><th>Total</th><th>Type</th><th>Status</th></tr></thead><tbody>
            ${!this.data.length ? '<tr><td colspan="6">' + Components.emptyState("No orders", "You haven't placed any orders yet.") + '</td></tr>' :
              this.data.map(o => `<tr>
                <td><strong>#${o.id}</strong></td>
                <td>${o.createdAt ? new Date(o.createdAt).toLocaleDateString() : '-'}</td>
                <td>${o.items.reduce((s, i) => s + i.quantity, 0)} item(s)</td>
                <td>${Currency.format(o.total)}</td>
                <td>${o.orderType || 'TAKEAWAY'}</td>
                <td>${Components.statusBadge(o.status)}</td>
              </tr>`).join("")}
          </tbody></table></div>
        </div>`;
    },
    init() {}
  },

  /* ──────────────── CUSTOMER RESERVATIONS ──────────────── */
  CustomerReservationsPage: {
    editingId: null,
    data: [],

    async render() {
      try { this.data = await API.getMyReservations(); } catch { this.data = []; }
      const isEditing = this.editingId !== null;
      const editData = isEditing ? this.data.find(r => r.id === this.editingId) || {} : {};
      return `
        <div class="card mb-6">
          <h3 class="mb-4">${isEditing ? "Edit Reservation" : "Make a Reservation"}</h3>
          <form id="reservation-form" style="display: grid; grid-template-columns: 1fr 1fr 1fr; gap: 16px; align-items: end;">
            <div class="input-group"><label>Date</label><input type="date" id="res-date" value="${editData.date || ""}" required></div>
            <div class="input-group"><label>Time</label><input type="time" id="res-time" value="${editData.time || ""}" required></div>
            <div class="input-group"><label>Guests</label><input type="number" id="res-guests" min="1" max="20" value="${editData.guests || 2}" required></div>
            <div style="grid-column: span 3;">
              <button type="submit" class="btn btn-primary">${isEditing ? "Update" : "Reserve a Table"}</button>
              ${isEditing ? `<button type="button" class="btn btn-outline" onclick="Pages.CustomerReservationsPage.cancelEdit()">Cancel</button>` : ""}
            </div>
          </form>
        </div>
        <div class="card">
          <h3 class="mb-4">My Reservations</h3>
          <div class="table-container"><table><thead><tr><th>Date</th><th>Time</th><th>Guests</th><th>Status</th><th>Actions</th></tr></thead><tbody>
            ${!this.data.length ? '<tr><td colspan="5">' + Components.emptyState("No reservations", "You haven't made any yet.") + '</td></tr>' :
              this.data.map(r => `<tr>
                <td>${r.date}</td><td>${r.time}</td><td>${r.guests}</td>
                <td>${Components.statusBadge(r.status)}</td>
                <td>${r.status !== "CANCELLED" ? `
                  <button class="btn btn-outline btn-sm" onclick="Pages.CustomerReservationsPage.editReservation(${r.id})">Edit</button>
                  <button class="btn btn-danger btn-sm" onclick="Pages.CustomerReservationsPage.cancelReservation(${r.id})">Cancel</button>
                ` : ''}</td>
              </tr>`).join("")}
          </tbody></table></div>
        </div>`;
    },

    init() {
      this.editingId = null;
      const form = document.getElementById("reservation-form");
      if (form) {
        form.addEventListener("submit", async (e) => {
          e.preventDefault();
          const date = document.getElementById("res-date").value;
          const time = document.getElementById("res-time").value;
          const guests = parseInt(document.getElementById("res-guests").value);
          if (!date || !time || !guests) { Components.toast("Fill all fields", "error"); return; }
          try {
            if (this.editingId) {
              await API.updateReservation(this.editingId, { date, time, guests });
              this.editingId = null;
              Components.toast("Reservation updated!");
            } else {
              await API.createReservation({ date, time, guests });
              Components.toast("Reservation confirmed!");
            }
            Router.render();
          } catch (err) { Components.toast(err.message, "error"); }
        });
      }
    },

    editReservation(id) { this.editingId = id; Router.render(); },
    cancelEdit() { this.editingId = null; Router.render(); },

    async cancelReservation(id) {
      Components.confirmDialog("Cancel this reservation?", async () => {
        try { await API.cancelReservation(id); Components.toast("Reservation cancelled"); Router.render(); }
        catch (err) { Components.toast(err.message, "error"); }
      });
    }
  }
};
