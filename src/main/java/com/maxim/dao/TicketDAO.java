package com.maxim.dao;

import com.maxim.model.*;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class TicketDAO {

    // SAVE (создать билет)
    public void save(Ticket ticket) {
        String sql = """
                INSERT INTO tickets (ticket_number, passenger_id, flight_id, seat_number, status, purchase_date)
                VALUES (?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ticket.getTicketNumber());
            stmt.setInt(2, ticket.getPassenger().getId());
            stmt.setInt(3, ticket.getFlight().getId());
            stmt.setString(4, ticket.getSeatNumber());
            stmt.setString(5, ticket.getStatus().toString());
            stmt.setTimestamp(6, Timestamp.valueOf(ticket.getPurchaseDate()));

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean isSeatTaken(int flightId,
                               String seatNumber) {

        String sql =
                """
                SELECT COUNT(*)
                FROM tickets
                WHERE flight_id = ?
                AND seat_number = ?
                AND status = 'SOLD'
                """;

        try (Connection conn =
                     DatabaseManager.getConnection();

             PreparedStatement stmt =
                     conn.prepareStatement(sql)) {

            stmt.setInt(1, flightId);
            stmt.setString(2, seatNumber);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return false;
    }

    // GET BY NUMBER
    public Ticket getByNumber(String ticketNumber) {
        String sql = """
                SELECT t.*, p.*, f.*
                FROM tickets t
                JOIN passengers p ON t.passenger_id = p.id
                JOIN flights f ON t.flight_id = f.id
                WHERE t.ticket_number = ?
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ticketNumber);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {

                Passenger passenger = new Passenger(
                        rs.getInt("passenger_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("passport_number"),
                        rs.getString("phone"),
                        rs.getString("email")
                );

                Flight flight = new Flight(
                        rs.getInt("flight_id"),
                        rs.getString("flight_number"),
                        null,  // airline
                        null,  // departureAirport
                        null,  // arrivalAirport
                        rs.getTimestamp("departure_time").toLocalDateTime(),
                        rs.getTimestamp("arrival_time").toLocalDateTime(),
                        rs.getDouble("price"),
                        rs.getInt("available_seats")
                );

                return new Ticket(
                        rs.getInt("id"),
                        rs.getString("ticket_number"),
                        passenger,
                        flight,
                        rs.getString("seat_number"),
                        TicketStatus.valueOf(rs.getString("status")),
                        rs.getTimestamp("purchase_date").toLocalDateTime()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    //GET ALL
    public List<Ticket> getAll() {
        List<Ticket> list = new ArrayList<>();

        String sql = """
                SELECT t.*, p.*, f.*
                FROM tickets t
                JOIN passengers p ON t.passenger_id = p.id
                JOIN flights f ON t.flight_id = f.id
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                Passenger passenger = new Passenger(
                        rs.getInt("passenger_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("passport_number"),
                        rs.getString("phone"),
                        rs.getString("email")
                );

                Flight flight = new Flight(
                        rs.getInt("flight_id"),
                        rs.getString("flight_number"),
                        null,  // airline
                        null,  // departureAirport
                        null,  // arrivalAirport
                        rs.getTimestamp("departure_time").toLocalDateTime(),
                        rs.getTimestamp("arrival_time").toLocalDateTime(),
                        rs.getDouble("price"),
                        rs.getInt("available_seats")
                );

                Ticket ticket = new Ticket(
                        rs.getInt("id"),
                        rs.getString("ticket_number"),
                        passenger,
                        flight,
                        rs.getString("seat_number"),
                        TicketStatus.valueOf(rs.getString("status")),
                        rs.getTimestamp("purchase_date").toLocalDateTime()
                );

                list.add(ticket);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    public Ticket getById(int id) {
        String sql = """
            SELECT t.*, p.*, f.*
            FROM tickets t
            JOIN passengers p ON t.passenger_id = p.id
            JOIN flights f ON t.flight_id = f.id
            WHERE t.id = ?
            """;
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Passenger passenger = new Passenger(
                        rs.getInt("passenger_id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("passport_number"),
                        rs.getString("phone"),
                        rs.getString("email")
                );

                Flight flight = new Flight(
                        rs.getInt("flight_id"),
                        rs.getString("flight_number"),
                        null,  // airline
                        null,  // departureAirport
                        null,  // arrivalAirport
                        rs.getTimestamp("departure_time").toLocalDateTime(),
                        rs.getTimestamp("arrival_time").toLocalDateTime(),
                        rs.getDouble("price"),
                        rs.getInt("available_seats")
                );

                return new Ticket(
                        rs.getInt("id"),
                        rs.getString("ticket_number"),
                        passenger,
                        flight,
                        rs.getString("seat_number"),
                        TicketStatus.valueOf(rs.getString("status")),
                        rs.getTimestamp("purchase_date").toLocalDateTime()
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    //UPDATE (например отмена билета)
    public void update(Ticket ticket) {
        String sql = """
                UPDATE tickets
                SET status = ?
                WHERE ticket_number = ?
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, ticket.getStatus().toString());
            stmt.setString(2, ticket.getTicketNumber());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}