package com.maxim.service;

import com.maxim.dao.FlightDAO;
import com.maxim.dao.PassengerDAO;
import com.maxim.dao.TicketDAO;
import com.maxim.model.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public class TicketService {

    private final TicketDAO ticketDAO;
    private final PassengerDAO passengerDAO;
    private final FlightDAO flightDAO;

    public TicketService() {
        this.ticketDAO = new TicketDAO();
        this.passengerDAO = new PassengerDAO();
        this.flightDAO = new FlightDAO();
    }

    // Продажа билета
    public void sellTicket(int passengerId, int flightId, String seatNumber) {

        Passenger passenger = passengerDAO.getById(passengerId);
        Flight flight = flightDAO.getById(flightId);

        if (passenger == null) {
            throw new RuntimeException("Passenger not found");
        }

        if (flight == null) {
            throw new RuntimeException("Flight not found");
        }

        if (flight.getAvailableSeats() <= 0) {
            throw new RuntimeException("No available seats");
        }

        if (ticketDAO.isSeatTaken(flightId, seatNumber)) {

            throw new RuntimeException(
                    "Seat already taken!"
            );
        }
        // создаём билет
        Ticket ticket = new Ticket(
                0,
                UUID.randomUUID().toString(),
                passenger,
                flight,
                seatNumber,
                TicketStatus.SOLD,
                LocalDateTime.now()
        );

        // сохраняем в БД
        ticketDAO.save(ticket);

        // уменьшаем количество мест
        flight.decreaseAvailableSeats();
        flightDAO.update(flight);
    }

    // отмена билета
    public void cancelTicket(String ticketNumber) {

        Ticket ticket = ticketDAO.getByNumber(ticketNumber);

        if (ticket == null) {
            throw new RuntimeException("Ticket not found");
        }

        if (ticket.getStatus() == TicketStatus.CANCELLED) {
            throw new RuntimeException("Ticket already cancelled");
        }

        ticket.cancelTicket();
        ticketDAO.update(ticket);

        // возвращаем место на рейс
        Flight flight = ticket.getFlight();
        flight.increaseAvailableSeats();
        flightDAO.update(flight);
    }

    //список билетов
    public List<Ticket> getAllTickets() {
        return ticketDAO.getAll();
    }
}