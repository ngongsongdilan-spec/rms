package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("OFFLINE")
public class OfflineReservation extends Reservation {

    private String customerName;
    private String phone;
    private int tableNumber;

    public OfflineReservation() { super(); }

    public OfflineReservation(String date, String time, int guestCount, String customerName, String phone) {
        super(date, time, guestCount);
        this.customerName = customerName;
        this.phone = phone;
    }

    public String getCustomerName() { return customerName; }
    public String getPhone() { return phone; }
    public int getTableNumber() { return tableNumber; }
    public void setTableNumber(int tableNumber) { this.tableNumber = tableNumber; }

    @Override
    public void confirmReservation() {
        try {
            if (customerName == null || customerName.isEmpty()) throw new IllegalArgumentException("Customer name required");
            if (date == null || time == null) throw new IllegalArgumentException("Date and time required");
            this.status = "CONFIRMED";
            System.out.println("[OfflineReservation] Confirmed for " + customerName);
        } catch (Exception e) {
            System.out.println("[OfflineReservation] Failed: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    public void create() {
        try { System.out.println("[OfflineReservation] Creating for " + customerName); confirmReservation(); }
        catch (Exception e) { System.out.println("[OfflineReservation] Error: " + e.getMessage()); }
    }
}
