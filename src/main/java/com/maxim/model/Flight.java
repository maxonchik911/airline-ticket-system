package com.maxim.model;

import java.time.LocalDateTime;

public class Flight {

    private int  id;
    private String flightNumber;
    private Airline airline;
    private Airport departureAirport;
    private Airport arrivalAirport;
    private LocalDateTime departureTime;
    private LocalDateTime arrivalTime;
    private double price;
    private int availableSeats;

    public Flight(int id, String flightNumber,
                  Airline airline,
                  Airport departureAirport, Airport arrivalAirport,
                  LocalDateTime departureTime, LocalDateTime arrivalTime,
                  double price, int availableSeats) {
        this.id = id;
        this.flightNumber = flightNumber;
        this.airline = airline;
        this.departureAirport = departureAirport;
        this.arrivalAirport = arrivalAirport;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
        this.availableSeats = availableSeats;
    }

    public int getId() {
        return id;
    }
    public String getFlightNumber() {
        return flightNumber;
    }
    public Airline getAirline() {
        return airline;
    }
    public Airport getDepartureAirport() {
        return departureAirport;
    }
    public Airport getArrivalAirport() {
        return arrivalAirport;
    }
    public LocalDateTime getDepartureTime() {
        return departureTime;
    }
    public LocalDateTime getArrivalTime() {
        return arrivalTime;
    }
    public double getPrice() {
        return price;
    }
    public int getAvailableSeats() {
        return availableSeats;
    }

    public String getDepartureCity() {
        return departureAirport != null ? departureAirport.getCity() : "";
    }
    public String getArrivalCity() {
        return arrivalAirport   != null ? arrivalAirport.getCity()   : "";
    }

    public void decreaseAvailableSeats() {
        if (availableSeats > 0) availableSeats--;
    }
    public void increaseAvailableSeats() {
        availableSeats++;
    }

    @Override
    public String toString() {
        return flightNumber + " (" + getDepartureCity() + " → " + getArrivalCity() + ")";
    }
}