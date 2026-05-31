package com.maxim.dao;

import com.maxim.model.Passenger;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PassengerDAO {

    // CREATE
    public void addPassenger(Passenger passenger) {
        String sql = """
                INSERT INTO passengers
                (first_name, last_name, passport_number, phone, email)
                VALUES (?, ?, ?, ?, ?)
                """;

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, passenger.getFirstName());
            stmt.setString(2, passenger.getLastName());
            stmt.setString(3, passenger.getPassportNumber());
            stmt.setString(4, passenger.getPhone());
            stmt.setString(5, passenger.getEmail());

            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // READ ALL
    public List<Passenger> getAllPassengers() {
        List<Passenger> passengers = new ArrayList<>();

        String sql = "SELECT * FROM passengers";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Passenger passenger = new Passenger(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("passport_number"),
                        rs.getString("phone"),
                        rs.getString("email")
                );

                passengers.add(passenger);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return passengers;
    }

    // READ BY ID
    public Passenger getById(int id) {
        String sql = "SELECT * FROM passengers WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return new Passenger(
                        rs.getInt("id"),
                        rs.getString("first_name"),
                        rs.getString("last_name"),
                        rs.getString("passport_number"),
                        rs.getString("phone"),
                        rs.getString("email")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // DELETE
    public void deletePassenger(int id) {
        String sql = "DELETE FROM passengers WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
