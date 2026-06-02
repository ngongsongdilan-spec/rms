package com.rms.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class PaymentRequest {
    @NotNull(message = "Order ID required") private Long orderId;
    @NotNull(message = "Amount required") @Positive(message = "Amount must be positive") private Double amount;
    @NotNull(message = "Method required") private String method;

    public PaymentRequest() {}
    public PaymentRequest(Long orderId, Double amount, String method) { this.orderId = orderId; this.amount = amount; this.method = method; }
    public Long getOrderId() { return orderId; } public void setOrderId(Long orderId) { this.orderId = orderId; }
    public Double getAmount() { return amount; } public void setAmount(Double amount) { this.amount = amount; }
    public String getMethod() { return method; } public void setMethod(String method) { this.method = method; }
}
