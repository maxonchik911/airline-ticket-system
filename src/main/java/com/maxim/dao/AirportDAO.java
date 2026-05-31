package com.maxim.dao;

import com.maxim.model.Airport;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AirportDAO {

    public void add(Airport airport) {
        String sql = "INSERT INTO airports (name, city, country, airport_code) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, airport.getName());
            ps.setString(2, airport.getCity());
            ps.setString(3, airport.getCountry());
            ps.setString(4, airport.getAirportCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении аэропорта", e);
        }
    }

    public List<Airport> getAll() {
        List<Airport> list = new ArrayList<>();
        String sql = "SELECT id, name, city, country, airport_code FROM airports ORDER BY city";
        try (Connection con = DatabaseManager.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении аэропортов", e);
        }
        return list;
    }

    public Airport getById(int id) {
        String sql = "SELECT id, name, city, country, airport_code FROM airports WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске аэропорта", e);
        }
        return null;
    }

    public void delete(int id) {
        String sql = "DELETE FROM airports WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении аэропорта", e);
        }
    }

    private Airport mapRow(ResultSet rs) throws SQLException {
        return new Airport(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("city"),
                rs.getString("country"),
                rs.getString("airport_code")
        );
    }
}
