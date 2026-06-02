import java.io.*;
import java.util.*;

public abstract class Rservation {

    protected int reservationId;
    protected String date;
    protected String time;
    protected int guestCount;
    protected String status;
    private static int idCounter = 1;

    public Rservation() {
        this.reservationId = idCounter++;
        this.status = "PENDING";
    }

    public Rservation(String date, String time, int guestCount) {
        this();
        if (guestCount <= 0) {
            throw new IllegalArgumentException("Guest count must be positive");
        }
        this.date = date;
        this.time = time;
        this.guestCount = guestCount;
    }

    public int getReservationId() {
        return reservationId;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        if (guestCount <= 0) {
            throw new IllegalArgumentException("Guest count must be positive");
        }
        this.guestCount = guestCount;
    }

    public String getStatus() {
        return status;
    }

    public abstract void confirmReservation();

    public void cancelReservation() {
        try {
            if (status.equals("CANCELLED")) {
                System.out.println("[Reservation] Already cancelled");
                return;
            }
            this.status = "CANCELLED";
            System.out.println("[Reservation] #" + reservationId + " cancelled");
        } catch (Exception e) {
            System.out.println("[Reservation] Error cancelling: " + e.getMessage());
        }
    }

    @Override
    public String toString() {
        return "Reservation{id=" + reservationId + ", date='" + date + "', time='" + time + "', guests=" + guestCount + ", status='" + status + "'}";
    }
}
