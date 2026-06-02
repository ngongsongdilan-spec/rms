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
  }
};
