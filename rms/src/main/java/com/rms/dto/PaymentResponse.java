package com.rms.dto;

public class PaymentResponse {
    private Long id;
    private String paymentId;
    private Double amount;
    private String method;
    private String status;

    public PaymentResponse() {}
    public PaymentResponse(Long id, String paymentId, Double amount, String method, String status) {
        this.id = id; this.paymentId = paymentId; this.amount = amount; this.method = method; this.status = status;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getPaymentId() { return paymentId; } public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public Double getAmount() { return amount; } public void setAmount(Double amount) { this.amount = amount; }
    public String getMethod() { return method; } public void setMethod(String method) { this.method = method; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
}
