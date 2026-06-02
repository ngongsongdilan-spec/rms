package com.rms.dto;

import jakarta.validation.constraints.NotNull;

public class OrderStatusRequest {
    @NotNull(message = "Status required")
    private String status;
    public OrderStatusRequest() {}
    public OrderStatusRequest(String status) { this.status = status; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
