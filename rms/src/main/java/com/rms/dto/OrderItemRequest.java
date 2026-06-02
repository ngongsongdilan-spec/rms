package com.rms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class OrderItemRequest {
    @NotNull(message = "Menu item ID required")
    private Long menuItemId;
    @NotNull(message = "Quantity required")
    @Positive(message = "Quantity must be positive")
    private Integer quantity;

    public OrderItemRequest() {}
    public OrderItemRequest(Long menuItemId, Integer quantity) { this.menuItemId = menuItemId; this.quantity = quantity; }
    public Long getMenuItemId() { return menuItemId; }
    public void setMenuItemId(Long menuItemId) { this.menuItemId = menuItemId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
}
