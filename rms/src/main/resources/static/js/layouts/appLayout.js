const Layouts = {
  AppLayout: {
    render(currentPage) {
      const user = Auth.currentUser;
      const initials = user.name.split(" ").map(n => n[0]).join("");
      const navItems = this.getNavItems(currentPage);

      return `
        <div class="app-layout">
          <aside class="sidebar" id="app-sidebar">
            <div class="sidebar-brand">
              <svg width="28" height="28" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M3 3h18v18H3zM12 8v8m-4-4h8"/></svg>
              <h2>RMS</h2>
            </div>
            <nav class="sidebar-nav">${navItems}</nav>
            <div class="sidebar-footer">
              <div class="nav-item" onclick="Currency.toggle(); Router.render();">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 6v12M6 12h12"/></svg>
                ${Currency.symbol()} ${Currency.preference}
              </div>
              <div class="nav-item" onclick="Auth.logout()">
                <svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 21H5a2 2 0 01-2-2V5a2 2 0 012-2h4M16 17l5-5-5-5M21 12H9"/></svg>
                Logout
              </div>
            </div>
          </aside>
          <div class="sidebar-overlay" id="sidebar-overlay" onclick="Layouts.AppLayout.closeSidebar()"></div>
          <main class="main-content">
            <header class="topbar">
              <div class="topbar-left">
                <button class="hamburger-btn" id="hamburger-btn" onclick="Layouts.AppLayout.toggleSidebar()" aria-label="Toggle menu">
                  <svg width="22" height="22" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M3 12h18M3 6h18M3 18h18"/></svg>
                </button>
                <h1 id="page-title">${this.getPageTitle(currentPage)}</h1>
              </div>
              <div class="topbar-right">
                <span class="badge badge-${user.role.toLowerCase()} role-badge-mobile">${user.role}</span>
                <div class="user-info">
                  <div class="user-avatar">${initials}</div>
                  <span class="user-name-label">${user.name}</span>
                </div>
              </div>
            </header>
            <div class="page-content" id="page-content"></div>
          </main>
        </div>`;
    },

    getNavItems(current) {
      const user = Auth.currentUser;

      if (user.role === "Customer") {
        const customerItems = [
          { id: "dashboard", label: "Dashboard", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="3" width="7" height="7"/><rect x="14" y="3" width="7" height="7"/><rect x="3" y="14" width="7" height="7"/><rect x="14" y="14" width="7" height="7"/></svg>' },
          { id: "customerMenu", label: "Place Order", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 8v8m-4-4h8"/></svg>' },
          { id: "customerOrders", label: "My Orders", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/></svg>' },
          { id: "customerReservations", label: "Reservations", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="4" width="18" height="18" rx="2"/><path d="M16 2v4M8 2v4M3 10h18"/></svg>' }
        ];
        let nav = "";
        customerItems.forEach(i => {
          nav += `<div class="nav-item ${current === i.id ? 'active' : ''}" onclick="Router.navigate('${i.id}')">${i.icon}<span>${i.label}</span></div>`;
        });
        return `<div class="nav-section"><div class="nav-section-title">Customer</div>${nav}</div>`;
      }

      const items = [
        { id: "dashboard", label: "Dashboard", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="3" y="3" width="7" height="7"/><rect x="14" y="3" width="7" height="7"/><rect x="3" y="14" width="7" height="7"/><rect x="14" y="14" width="7" height="7"/></svg>', roles: ["Admin", "Waiter", "Chef", "Cashier"] },
        { id: "menu", label: "Menu", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M4 6h16M4 12h16M4 18h16"/></svg>', roles: ["Admin", "Waiter"] },
        { id: "createOrder", label: "New Order", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="10"/><path d="M12 8v8m-4-4h8"/></svg>', roles: ["Waiter", "Admin"] },
        { id: "orders", label: "Orders", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M9 5H7a2 2 0 00-2 2v12a2 2 0 002 2h10a2 2 0 002-2V7a2 2 0 00-2-2h-2M9 5a2 2 0 002 2h2a2 2 0 002-2M9 5a2 2 0 012-2h2a2 2 0 012 2"/></svg>', roles: ["Admin", "Waiter", "Chef", "Cashier"] },
        { id: "kitchen", label: "Kitchen", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M12 6V4m-2 2h4M4 10h16M6 10v10h12V10"/></svg>', roles: ["Chef", "Admin"] },
        { id: "payment", label: "Payments", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><rect x="1" y="4" width="22" height="16" rx="2"/><path d="M1 10h22"/></svg>', roles: ["Cashier", "Admin"] },
        { id: "users", label: "Users", icon: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M17 21v-2a4 4 0 00-4-4H5a4 4 0 00-4 4v2"/><circle cx="9" cy="7" r="4"/><path d="M23 21v-2a4 4 0 00-3-3.87M16 3.13a4 4 0 010 7.75"/></svg>', roles: ["Admin"] }
      ];

      let mainNav = "";
      items.filter(i => i.roles.includes(user.role)).forEach(i => {
        mainNav += `<div class="nav-item ${current === i.id ? 'active' : ''}" onclick="Router.navigate('${i.id}')">${i.icon}<span>${i.label}</span></div>`;
      });

      return `<div class="nav-section"><div class="nav-section-title">Main</div>${mainNav}</div>`;
    },

    getPageTitle(page) {
      const titles = { dashboard: "Dashboard", menu: "Menu Management", createOrder: "Create Order", orders: "Orders", kitchen: "Kitchen Display", payment: "Payments", users: "User Management", customerMenu: "Place Order", customerOrders: "My Orders", customerReservations: "My Reservations" };
      return titles[page] || "Dashboard";
    },

    init(currentPage) {
      document.getElementById("page-title").textContent = this.getPageTitle(currentPage);
    },

    toggleSidebar() {
      const sidebar = document.getElementById("app-sidebar");
      const overlay = document.getElementById("sidebar-overlay");
      if (sidebar) sidebar.classList.toggle("open");
      if (overlay) overlay.classList.toggle("active");
    },

    closeSidebar() {
      const sidebar = document.getElementById("app-sidebar");
      const overlay = document.getElementById("sidebar-overlay");
      if (sidebar) sidebar.classList.remove("open");
      if (overlay) overlay.classList.remove("active");
    }
  }
};
