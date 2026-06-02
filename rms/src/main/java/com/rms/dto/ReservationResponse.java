package com.rms.dto;

public class ReservationResponse {
    private Long id;
    private String date;
    private String time;
    private int guests;
    private String status;
    private String customerEmail;
    private String customerName;

    public ReservationResponse() {}
    public ReservationResponse(Long id, String date, String time, int guests, String status,
                               String customerEmail, String customerName) {
        this.id = id; this.date = date; this.time = time; this.guests = guests;
        this.status = status; this.customerEmail = customerEmail; this.customerName = customerName;
    }
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getDate() { return date; } public void setDate(String date) { this.date = date; }
    public String getTime() { return time; } public void setTime(String time) { this.time = time; }
    public int getGuests() { return guests; } public void setGuests(int guests) { this.guests = guests; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
    public String getCustomerEmail() { return customerEmail; } public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getCustomerName() { return customerName; } public void setCustomerName(String customerName) { this.customerName = customerName; }
}
