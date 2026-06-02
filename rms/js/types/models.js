const Auth = {
  currentUser: null,

  init() {
    const saved = localStorage.getItem("rms_user");
    if (saved) {
      this.currentUser = JSON.parse(saved);
    }
  },

  register(name, email, password) {
    if (mockUsers.find(u => u.email === email)) {
      return { success: false, error: "Email is already registered" };
    }
    const newId = Math.max(...mockUsers.map(u => u.id)) + 1;
    const user = { id: newId, name, email, password, role: "Customer" };
    mockUsers.push(user);
    this.currentUser = user;
    localStorage.setItem("rms_user", JSON.stringify(user));
    return { success: true, user };
  },

  login(email, password) {
    const user = mockUsers.find(u => u.email === email && u.password === password);
    if (user) {
      this.currentUser = user;
      localStorage.setItem("rms_user", JSON.stringify(user));
      return { success: true, user };
    }
    return { success: false, error: "Invalid email or password" };
  },

  logout() {
    this.currentUser = null;
    localStorage.removeItem("rms_user");
    Router.navigate("login");
  },

  isAuthenticated() {
    return this.currentUser !== null;
  },

  hasRole(...roles) {
    return this.currentUser && roles.includes(this.currentUser.role);
  }
};
