package com.rms.dto;

import jakarta.validation.constraints.NotNull;
import java.util.List;

public class OrderRequest {
    private Integer tableNumber;
    @NotNull(message = "Items required")
    private List<OrderItemRequest> items;
    private String orderType;

    public OrderRequest() {}
    public OrderRequest(Integer tableNumber, List<OrderItemRequest> items) { this.tableNumber = tableNumber; this.items = items; }
    public Integer getTableNumber() { return tableNumber; }
    public void setTableNumber(Integer tableNumber) { this.tableNumber = tableNumber; }
    public List<OrderItemRequest> getItems() { return items; }
    public void setItems(List<OrderItemRequest> items) { this.items = items; }
    public String getOrderType() { return orderType; }
    public void setOrderType(String orderType) { this.orderType = orderType; }
}
