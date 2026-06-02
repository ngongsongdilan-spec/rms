package com.rms.model;

import jakarta.persistence.*;

@Entity
@Table(name = "reservations")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "res_type")
public abstract class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String reservationIdStr = "RES-" + System.nanoTime();

    protected String date;
    protected String time;
    protected int guestCount;
    protected String status = "PENDING";


    public Reservation() {}

    public Reservation(String date, String time, int guestCount) {
        if (guestCount <= 0) throw new IllegalArgumentException("Guest count must be positive");
        this.date = date;
        this.time = time;
        this.guestCount = guestCount;
    }

    public Long getId() { return id; }
    public String getReservationId() { return reservationIdStr; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public String getTime() { return time; }
    public void setTime(String time) { this.time = time; }
    public int getGuestCount() { return guestCount; }
    public void setGuestCount(int guestCount) { if (guestCount <= 0) throw new IllegalArgumentException("Guest count must be positive"); this.guestCount = guestCount; }
    public String getStatus() { return status; }

    public abstract void confirmReservation();

    public void cancelReservation() {
        try {
            if (!status.equals("CANCELLED")) { this.status = "CANCELLED"; System.out.println("[Reservation] #" + reservationIdStr + " cancelled"); }
        } catch (Exception e) { System.out.println("[Reservation] Error: " + e.getMessage()); }
    }
}
