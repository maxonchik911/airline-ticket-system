package com.maxim.service;

import com.maxim.dao.BookingDAO;
import com.maxim.dao.FlightDAO;
import com.maxim.dao.PassengerDAO;
import com.maxim.model.Booking;
import com.maxim.model.Flight;
import com.maxim.model.Passenger;

import java.time.LocalDateTime;
import java.util.List;

public class BookingService {
    private final BookingDAO bookingDAO = new BookingDAO();
    private final PassengerDAO passengerDAO = new PassengerDAO();
    private final FlightDAO flightDAO  = new FlightDAO();

    public void createBooking(int passengerId, int flightId) {
        Passenger passenger = passengerDAO.getById(passengerId);
        Flight flight = flightDAO.getById(flightId);

        if (passenger == null) throw new RuntimeException("Пассажир не найден: " + passengerId);
        if (flight == null) throw new RuntimeException("Рейс не найден: " + flightId);
        if (flight.getAvailableSeats() <= 0) throw new RuntimeException("Нет свободных мест на рейсе");

        Booking booking = new Booking(0, passenger, flight, LocalDateTime.now(), "CONFIRMED");
        bookingDAO.add(booking);
    }

    public void cancelBooking(int bookingId) {

        bookingDAO.updateStatus(bookingId, "CANCELLED");
    }

    public void confirmBooking(int bookingId) {
        bookingDAO.updateStatus(bookingId, "CONFIRMED");
    }

    public List<Booking> getAllBookings() {
        return bookingDAO.getAll();
    }
}