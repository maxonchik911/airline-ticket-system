package com.maxim.model;

import java.time.LocalDateTime;

public class Booking {

    private int id;
    private Passenger passenger;
    private Flight flight;
    private LocalDateTime bookingDate;
    private String status;

    public Booking(int id,
                   Passenger passenger,
                   Flight flight,
                   LocalDateTime bookingDate,
                   String status) {

        this.id = id;
        this.passenger = passenger;
        this.flight = flight;
        this.bookingDate = bookingDate;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public LocalDateTime getBookingDate() {
        return bookingDate;
    }

    public String getStatus() {
        return status;
    }

    public void confirmBooking() {
        this.status = "CONFIRMED";
    }

    public void cancelBooking() {
        this.status = "CANCELLED";
    }
}