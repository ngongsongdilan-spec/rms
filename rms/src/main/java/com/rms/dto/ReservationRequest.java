package com.rms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public class ReservationRequest {
    @NotBlank(message = "Date required")
    private String date;
    @NotBlank(message = "Time required")
    private String time;
    @Positive(message = "Guest count must be positive")
    private int guests;

    public ReservationRequest() {}
    public ReservationRequest(String date, String time, int guests) { this.date = date; this.time = time; this.guests = guests; }
    public String getDate() { return date; } public void setDate(String date) { this.date = date; }
    public String getTime() { return time; } public void setTime(String time) { this.time = time; }
    public int getGuests() { return guests; } public void setGuests(int guests) { this.guests = guests; }
}
