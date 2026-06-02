package com.rms.dto;

import java.util.List;

public class OrderResponse {
    private Long id;
    private String orderId;
    private Integer tableNumber;
    private String status;
    private Double total;
    private List<OrderItemResponse> items;

    public OrderResponse() {}
    public OrderResponse(Long id, String orderId, Integer tableNumber, String status, Double total, List<OrderItemResponse> items) {
        this.id = id; this.orderId = orderId; this.tableNumber = tableNumber; this.status = status; this.total = total; this.items = items;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getOrderId() { return orderId; } public void setOrderId(String orderId) { this.orderId = orderId; }
    public Integer getTableNumber() { return tableNumber; } public void setTableNumber(Integer tableNumber) { this.tableNumber = tableNumber; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
    public Double getTotal() { return total; } public void setTotal(Double total) { this.total = total; }
    public List<OrderItemResponse> getItems() { return items; } public void setItems(List<OrderItemResponse> items) { this.items = items; }
}
