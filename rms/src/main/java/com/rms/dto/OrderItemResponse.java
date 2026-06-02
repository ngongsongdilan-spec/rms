package com.rms.dto;

public class OrderItemResponse {
    private Long id;
    private String name;
    private Integer quantity;
    private Double price;
    private Double subtotal;

    public OrderItemResponse() {}
    public OrderItemResponse(Long id, String name, Integer quantity, Double price, Double subtotal) {
        this.id = id; this.name = name; this.quantity = quantity; this.price = price; this.subtotal = subtotal;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public Integer getQuantity() { return quantity; } public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public Double getPrice() { return price; } public void setPrice(Double price) { this.price = price; }
    public Double getSubtotal() { return subtotal; } public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }
}
