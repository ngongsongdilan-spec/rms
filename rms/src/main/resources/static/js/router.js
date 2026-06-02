const Router = {
  currentPage: "login",

  routes: {
    home: { page: "HomePage", auth: false },
    login: { page: "LoginPage", auth: false },
    register: { page: "RegisterPage", auth: false },
    dashboard: { page: "DashboardPage", auth: true },
    menu: { page: "MenuPage", auth: true, roles: ["Admin", "Waiter"] },
    createOrder: { page: "CreateOrderPage", auth: true, roles: ["Waiter", "Admin"] },
    orders: { page: "OrdersPage", auth: true },
    kitchen: { page: "KitchenPage", auth: true, roles: ["Chef", "Admin"] },
    payment: { page: "PaymentPage", auth: true, roles: ["Cashier", "Admin"] },
    users: { page: "UserManagementPage", auth: true, roles: ["Admin"] },
    customerMenu: { page: "CustomerMenuPage", auth: true, roles: ["Customer"] },
    customerOrders: { page: "CustomerOrdersPage", auth: true, roles: ["Customer"] },
    customerReservations: { page: "CustomerReservationsPage", auth: true, roles: ["Customer"] }
  },

  navigate(page) {
    const route = this.routes[page];
    if (!route) return;

    if (route.auth && !Auth.isAuthenticated()) {
      page = "login";
    } else if (route.roles && !Auth.hasRole(...route.roles)) {
      page = "dashboard";
    }

    this.currentPage = page;
    this.render();
  },

  async render() {
    const route = this.routes[this.currentPage];
    if (!route) return;

    if (!route.auth) {
      document.getElementById("app").innerHTML = await Pages[route.page].render();
      Pages[route.page].init();
    } else {
      document.getElementById("app").innerHTML = await Layouts.AppLayout.render(this.currentPage);
      Layouts.AppLayout.init(this.currentPage);

      const pageContent = document.getElementById("page-content");
      const pageRenderer = Pages[route.page];
      if (pageRenderer) {
        pageContent.innerHTML = await pageRenderer.render();
        pageRenderer.init();
      }
    }
  }
};
