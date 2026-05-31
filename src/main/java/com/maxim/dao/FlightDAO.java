package com.maxim.dao;

import com.maxim.model.Airline;
import com.maxim.model.Airport;
import com.maxim.model.Flight;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FlightDAO {

    // CREATE
    public void add(Flight flight) {
        String sql = """
                INSERT INTO flights
                (flight_number, airline_id, departure_airport_id, arrival_airport_id,
                 departure_time, arrival_time, price, available_seats)
                VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, flight.getFlightNumber());
            stmt.setInt(2, flight.getAirline().getId());
            stmt.setInt(3, flight.getDepartureAirport().getId());
            stmt.setInt(4, flight.getArrivalAirport().getId());
            stmt.setTimestamp(5, Timestamp.valueOf(flight.getDepartureTime()));
            stmt.setTimestamp(6, Timestamp.valueOf(flight.getArrivalTime()));
            stmt.setDouble(7, flight.getPrice());
            stmt.setInt(8, flight.getAvailableSeats());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Flight> getAll() {
        List<Flight> list = new ArrayList<>();

        String sql = """
                SELECT f.id, f.flight_number, f.departure_time, f.arrival_time,
                       f.price, f.available_seats,
                       al.id AS al_id, al.name AS al_name, al.country AS al_country,
                       al.airline_code,
                       dep.id AS dep_id, dep.name AS dep_name, dep.city AS dep_city,
                       dep.country AS dep_country, dep.airport_code AS dep_code,
                       arr.id AS arr_id, arr.name AS arr_name, arr.city AS arr_city,
                       arr.country AS arr_country, arr.airport_code AS arr_code
                FROM flights f
                JOIN airlines al  ON f.airline_id           = al.id
                JOIN airports dep ON f.departure_airport_id = dep.id
                JOIN airports arr ON f.arrival_airport_id   = arr.id
                ORDER BY f.departure_time
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // READ BY ID
    public Flight getById(int id) {
        String sql = """
                SELECT f.id, f.flight_number, f.departure_time, f.arrival_time,
                       f.price, f.available_seats,
                       al.id AS al_id, al.name AS al_name, al.country AS al_country,
                       al.airline_code,
                       dep.id AS dep_id, dep.name AS dep_name, dep.city AS dep_city,
                       dep.country AS dep_country, dep.airport_code AS dep_code,
                       arr.id AS arr_id, arr.name AS arr_name, arr.city AS arr_city,
                       arr.country AS arr_country, arr.airport_code AS arr_code
                FROM flights f
                JOIN airlines al  ON f.airline_id           = al.id
                JOIN airports dep ON f.departure_airport_id = dep.id
                JOIN airports arr ON f.arrival_airport_id   = arr.id
                WHERE f.id = ?
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) return mapRow(rs);

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // UPDATE (количество мест после продажи билета)
    public void update(Flight flight) {
        String sql = "UPDATE flights SET available_seats = ? WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, flight.getAvailableSeats());
            stmt.setInt(2, flight.getId());
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE
    public void delete(int id) {
        String sql = "DELETE FROM flights WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // MAPPER
    private Flight mapRow(ResultSet rs) throws SQLException {
        Airline airline = new Airline(
                rs.getInt("al_id"),
                rs.getString("al_name"),
                rs.getString("al_country"),
                rs.getString("airline_code")
        );

        Airport departure = new Airport(
                rs.getInt("dep_id"),
                rs.getString("dep_name"),
                rs.getString("dep_city"),
                rs.getString("dep_country"),
                rs.getString("dep_code")
        );

        Airport arrival = new Airport(
                rs.getInt("arr_id"),
                rs.getString("arr_name"),
                rs.getString("arr_city"),
                rs.getString("arr_country"),
                rs.getString("arr_code")
        );

        return new Flight(
                rs.getInt("id"),
                rs.getString("flight_number"),
                airline,
                departure,
                arrival,
                rs.getTimestamp("departure_time").toLocalDateTime(),
                rs.getTimestamp("arrival_time").toLocalDateTime(),
                rs.getDouble("price"),
                rs.getInt("available_seats")
        );
    }
}