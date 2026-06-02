import java.io.*;
import java.util.*;

public class OfflineReservation extends Rservation {

    private String customerName;
    private String phone;
    private int tableNumber;

    public OfflineReservation() {
        super();
    }

    public OfflineReservation(String date, String time, int guestCount, String customerName, String phone) {
        super(date, time, guestCount);
        this.customerName = customerName;
        this.phone = phone;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getPhone() {
        return phone;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public void setTableNumber(int tableNumber) {
        this.tableNumber = tableNumber;
    }

    @Override
    public void confirmReservation() {
        try {
            if (customerName == null || customerName.isEmpty()) {
                throw new IllegalArgumentException("Customer name is required");
            }
            if (date == null || time == null) {
                throw new IllegalArgumentException("Date and time are required");
            }
            this.status = "CONFIRMED";
            System.out.println("[OfflineReservation] Reservation #" + reservationId + " confirmed for " + customerName);
            System.out.println("  Date: " + date + ", Time: " + time + ", Guests: " + guestCount);
        } catch (Exception e) {
            System.out.println("[OfflineReservation] Confirmation failed: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    public void create() {
        try {
            System.out.println("[OfflineReservation] Creating walk-in reservation for " + customerName);
            confirmReservation();
        } catch (Exception e) {
            System.out.println("[OfflineReservation] Error creating reservation: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "OfflineReservation{id=" + reservationId + ", customer='" + customerName + "', phone='" + phone + "'}";
    }
}
