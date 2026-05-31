package com.maxim.dao;

import com.maxim.model.Booking;
import com.maxim.model.Flight;
import com.maxim.model.Passenger;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDAO {

    private final PassengerDAO passengerDAO = new PassengerDAO();
    private final FlightDAO    flightDAO    = new FlightDAO();

    public int add(Booking booking) {
        String sql = "INSERT INTO bookings (passenger_id, flight_id, booking_date, status) " +
                "VALUES (?, ?, ?, ?) RETURNING id";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, booking.getPassenger().getId());
            ps.setInt(2, booking.getFlight().getId());
            ps.setTimestamp(3, Timestamp.valueOf(booking.getBookingDate()));
            ps.setString(4, booking.getStatus());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении бронирования", e);
        }
        return -1;
    }

    public List<Booking> getAll() {
        List<Booking> list = new ArrayList<>();
        String sql = "SELECT id, passenger_id, flight_id, booking_date, status FROM bookings ORDER BY booking_date DESC";
        try (Connection con = DatabaseManager.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении бронирований", e);
        }
        return list;
    }

    public Booking getById(int id) {
        String sql = "SELECT id, passenger_id, flight_id, booking_date, status FROM bookings WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске бронирования", e);
        }
        return null;
    }

    public void updateStatus(int bookingId, String status) {
        String sql = "UPDATE bookings SET status = ? WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, bookingId);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении статуса бронирования", e);
        }
    }

    private Booking mapRow(ResultSet rs) throws SQLException {
        Passenger passenger = passengerDAO.getById(rs.getInt("passenger_id"));
        Flight    flight    = flightDAO.getById(rs.getInt("flight_id"));
        return new Booking(
                rs.getInt("id"),
                passenger,
                flight,
                rs.getTimestamp("booking_date").toLocalDateTime(),
                rs.getString("status")
        );
    }
}
