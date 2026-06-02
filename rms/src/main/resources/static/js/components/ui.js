const Components = {
  statusBadge(status) {
    return `<span class="badge badge-${status}">${status.charAt(0).toUpperCase() + status.slice(1)}</span>`;
  },

  roleBadge(role) {
    return `<span class="badge badge-${role.toLowerCase()}">${role}</span>`;
  },

  skeletonCard(count = 3) {
    let html = "";
    for (let i = 0; i < count; i++) {
      html += `<div class="card"><div class="skeleton skeleton-title"></div><div class="skeleton skeleton-text"></div><div class="skeleton skeleton-text" style="width:80%"></div></div>`;
    }
    return html;
  },

  emptyState(title, message) {
    return `<div class="empty-state"><h3>${title}</h3><p>${message}</p></div>`;
  },

  modal(id, title, content, footer = "") {
    return `
      <div class="modal-overlay" id="${id}">
        <div class="modal">
          <div class="modal-header"><h3>${title}</h3><button class="modal-close" onclick="Components.closeModal('${id}')">&times;</button></div>
          <div class="modal-body">${content}</div>
          ${footer ? `<div class="modal-footer">${footer}</div>` : ""}
        </div>
      </div>`;
  },

  openModal(id) {
    document.getElementById(id)?.classList.add("active");
  },

  closeModal(id) {
    document.getElementById(id)?.classList.remove("active");
  },

  toast(message, type = "success") {
    const container = document.querySelector(".toast-container") || this.createToastContainer();
    const toast = document.createElement("div");
    toast.className = `toast toast-${type}`;
    toast.textContent = message;
    container.appendChild(toast);
    setTimeout(() => toast.remove(), 3000);
  },

  createToastContainer() {
    const container = document.createElement("div");
    container.className = "toast-container";
    document.body.appendChild(container);
    return container;
  },

  confirmDialog(message, onConfirm) {
    const id = "confirm-modal";
    const html = this.modal(id, "Confirm", `<p>${message}</p>`,
      `<button class="btn btn-outline" onclick="Components.closeModal('${id}')">Cancel</button>
       <button class="btn btn-danger" id="confirm-btn">Confirm</button>`);
    document.body.insertAdjacentHTML("beforeend", html);
    this.openModal(id);
    document.getElementById("confirm-btn").onclick = () => {
      this.closeModal(id);
      onConfirm();
    };
  },

  showItemDetail(item, options = {}) {
    const id = "item-detail-modal";
    const isAuth = options.authenticated;
    const onAdd = options.onAddToCart;

    const existing = document.getElementById(id);
    if (existing) existing.remove();

    const content = `
      <div class="item-detail">
        ${item.imageUrl ? `<img class="item-detail-img" src="${item.imageUrl}" alt="${item.name}">` : '<div class="item-detail-img-placeholder"><svg width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="#ccc" stroke-width="2"><path d="M3 3h18v18H3zM12 8v8m-4-4h8"/></svg></div>'}
        <div class="item-detail-body">
          <div class="item-detail-header">
            <h2>${item.name}</h2>
            <span class="menu-card-price">${Currency.format(item.price)}</span>
          </div>
          <div class="flex gap-2 mb-4 flex-wrap">
            ${item.cuisine ? `<span class="badge badge-${item.cuisine.toLowerCase()}">${item.cuisine}</span>` : ''}
            ${item.category ? `<span class="badge badge-${item.category.toLowerCase()}">${item.category}</span>` : ''}
            ${item.prePrepared ? '<span class="badge badge-paid">Pre-prepared</span>' : ''}
            ${item.available ? '<span class="badge badge-available">Available</span>' : '<span class="badge badge-unavailable">Unavailable</span>'}
          </div>
          <p class="item-detail-desc">${item.description || 'No description available.'}</p>
          ${item.prePrepared ? '<p style="font-size:13px;color:var(--text-secondary);margin-bottom:16px;">This item is pre-prepared and ready to serve immediately.</p>' : ''}
          ${isAuth ? `<button class="btn btn-primary w-full" onclick="Components.closeModal('${id}'); (${onAdd})()">Add to Cart</button>` : `<a class="btn btn-primary w-full" style="display:block;text-align:center;" href="#" onclick="event.preventDefault(); Components.closeModal('${id}'); Router.navigate('login')">Login to Order</a>`}
        </div>
      </div>`;

    const html = this.modal(id, "", content);
    document.body.insertAdjacentHTML("beforeend", html);
    this.openModal(id);
  }
};
