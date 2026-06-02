package com.rms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import java.util.List;

public class OrderRequest {
    @NotNull(message = "Table number required")
    @Positive(message = "Table number must be positive")
    private Integer tableNumber;
    @NotNull(message = "Items required")
    private List<OrderItemRequest> items;

    public OrderRequest() {}
    public OrderRequest(Integer tableNumber, List<OrderItemRequest> items) { this.tableNumber = tableNumber; this.items = items; }
    public Integer getTableNumber() { return tableNumber; }
    public void setTableNumber(Integer tableNumber) { this.tableNumber = tableNumber; }
    public List<OrderItemRequest> getItems() { return items; }
    public void setItems(List<OrderItemRequest> items) { this.items = items; }
}
