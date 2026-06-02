package com.rms.dto;

import java.util.List;

public class OrderResponse {
    private Long id;
    private String orderId;
    private Integer tableNumber;
    private String status;
    private Double total;
    private List<OrderItemResponse> items;
    private String orderType;
    private String customerEmail;
    private String customerName;
    private String paymentStatus;
    private String createdAt;

    public OrderResponse() {}
    public OrderResponse(Long id, String orderId, Integer tableNumber, String status, Double total,
                         List<OrderItemResponse> items, String orderType, String customerEmail,
                         String customerName, String paymentStatus, String createdAt) {
        this.id = id; this.orderId = orderId; this.tableNumber = tableNumber;
        this.status = status; this.total = total; this.items = items;
        this.orderType = orderType; this.customerEmail = customerEmail;
        this.customerName = customerName; this.paymentStatus = paymentStatus;
        this.createdAt = createdAt;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getOrderId() { return orderId; } public void setOrderId(String orderId) { this.orderId = orderId; }
    public Integer getTableNumber() { return tableNumber; } public void setTableNumber(Integer tableNumber) { this.tableNumber = tableNumber; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
    public Double getTotal() { return total; } public void setTotal(Double total) { this.total = total; }
    public List<OrderItemResponse> getItems() { return items; } public void setItems(List<OrderItemResponse> items) { this.items = items; }
    public String getOrderType() { return orderType; } public void setOrderType(String orderType) { this.orderType = orderType; }
    public String getCustomerEmail() { return customerEmail; } public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getCustomerName() { return customerName; } public void setCustomerName(String customerName) { this.customerName = customerName; }
    public String getPaymentStatus() { return paymentStatus; } public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getCreatedAt() { return createdAt; } public void setCreatedAt(String createdAt) { this.createdAt = createdAt; }
}
