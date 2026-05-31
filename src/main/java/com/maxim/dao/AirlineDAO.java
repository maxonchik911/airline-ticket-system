package com.maxim.dao;

import com.maxim.model.Airline;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AirlineDAO {

    public void add(Airline airline) {
        String sql = "INSERT INTO airlines (name, country, airline_code) VALUES (?, ?, ?)";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, airline.getName());
            ps.setString(2, airline.getCountry());
            ps.setString(3, airline.getAirlineCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении авиакомпании", e);
        }
    }

    public List<Airline> getAll() {
        List<Airline> list = new ArrayList<>();
        String sql = "SELECT id, name, country, airline_code FROM airlines ORDER BY name";
        try (Connection con = DatabaseManager.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении авиакомпаний", e);
        }
        return list;
    }

    public Airline getById(int id) {
        String sql = "SELECT id, name, country, airline_code FROM airlines WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске авиакомпании", e);
        }
        return null;
    }

    public void delete(int id) {
        String sql = "DELETE FROM airlines WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении авиакомпании", e);
        }
    }

    private Airline mapRow(ResultSet rs) throws SQLException {
        return new Airline(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("country"),
                rs.getString("airline_code")
        );
    }
}
