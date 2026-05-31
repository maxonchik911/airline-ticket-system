package com.maxim.model;

import java.time.LocalDateTime;

public class Ticket {
    private int id;
    private String ticketNumber;
    private Passenger passenger;
    private Flight flight;
    private String seatNumber;
    private TicketStatus status;
    private LocalDateTime purchaseDate;

    public Ticket(int id, String ticketNumber, Passenger passenger,
                  Flight flight, String seatNumber,
                  TicketStatus status, LocalDateTime purchaseDate) {
        this.id = id;
        this.ticketNumber = ticketNumber;
        this.passenger = passenger;
        this.flight = flight;
        this.seatNumber = seatNumber;
        this.status = status;
        this.purchaseDate = purchaseDate;
    }

    public int getId() {
        return id;
    }

    public String getTicketNumber() {
        return ticketNumber;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Flight getFlight() {
        return flight;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public LocalDateTime getPurchaseDate() {
        return purchaseDate;
    }

    public void cancelTicket() {
        this.status = TicketStatus.CANCELLED;
    }

    @Override
    public String toString() {
        String passengerName = this.passenger != null
                ? this.passenger.getLastName() + " " + this.passenger.getFirstName() : "—";
        String flightNumber = this.flight != null
                ? this.flight.getFlightNumber() : "—";
        return passengerName + " | " + flightNumber + " | место " + seatNumber;
    }
}
