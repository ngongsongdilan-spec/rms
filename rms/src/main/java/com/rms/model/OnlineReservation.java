package com.rms.model;

import jakarta.persistence.*;

@Entity
@DiscriminatorValue("ONLINE")
public class OnlineReservation extends Reservation {

    private String email;
    private String bookingReference;
    private boolean depositPaid;

    public OnlineReservation() { super(); this.depositPaid = false; }

    public OnlineReservation(String date, String time, int guestCount, String email) {
        super(date, time, guestCount);
        this.email = email;
        this.bookingReference = "BOOK-" + System.currentTimeMillis();
    }

    public String getEmail() { return email; }
    public String getBookingReference() { return bookingReference; }
    public boolean isDepositPaid() { return depositPaid; }
    public void setDepositPaid(boolean depositPaid) { this.depositPaid = depositPaid; }

    @Override
    public void confirmReservation() {
        try {
            if (email == null || !email.contains("@")) throw new IllegalArgumentException("Valid email required");
            if (date == null || time == null) throw new IllegalArgumentException("Date and time required");
            this.status = "CONFIRMED";
            System.out.println("[OnlineReservation] Confirmed. Ref: " + bookingReference);
        } catch (Exception e) {
            System.out.println("[OnlineReservation] Failed: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    public void checkAvailability(String requestedDate, String requestedTime) {
        System.out.println("[OnlineReservation] Checking " + requestedDate + " at " + requestedTime + " -> Available");
    }
}
