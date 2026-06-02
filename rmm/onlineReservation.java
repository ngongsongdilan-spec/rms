import java.io.*;
import java.util.*;

public class onlineReservation extends Rservation {

    private String email;
    private String bookingReference;
    private boolean depositPaid;

    public onlineReservation() {
        super();
        this.depositPaid = false;
    }

    public onlineReservation(String date, String time, int guestCount, String email) {
        super(date, time, guestCount);
        this.email = email;
        this.bookingReference = "BOOK-" + System.currentTimeMillis();
        this.depositPaid = false;
    }

    public String getEmail() {
        return email;
    }

    public String getBookingReference() {
        return bookingReference;
    }

    public boolean isDepositPaid() {
        return depositPaid;
    }

    public void setDepositPaid(boolean depositPaid) {
        this.depositPaid = depositPaid;
    }

    @Override
    public void confirmReservation() {
        try {
            if (email == null || !email.contains("@")) {
                throw new IllegalArgumentException("Valid email is required");
            }
            if (date == null || time == null) {
                throw new IllegalArgumentException("Date and time are required");
            }
            this.status = "CONFIRMED";
            System.out.println("[OnlineReservation] Reservation #" + reservationId + " confirmed");
            System.out.println("  Reference: " + bookingReference + ", Email: " + email);
        } catch (Exception e) {
            System.out.println("[OnlineReservation] Confirmation failed: " + e.getMessage());
            this.status = "FAILED";
        }
    }

    public void checkAvailability(String requestedDate, String requestedTime) {
        try {
            System.out.println("[OnlineReservation] Checking availability for " + requestedDate + " at " + requestedTime);
            boolean available = true;
            if (available) {
                System.out.println("[OnlineReservation] Slot is available");
            } else {
                System.out.println("[OnlineReservation] Slot is not available");
            }
        } catch (Exception e) {
            System.out.println("[OnlineReservation] Error checking availability: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "OnlineReservation{id=" + reservationId + ", email='" + email + "', ref='" + bookingReference + "'}";
    }
}
