package com.maxim.dao;

import com.maxim.model.Payment;
import com.maxim.model.Ticket;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {

    private final TicketDAO ticketDAO = new TicketDAO();

    public void save(Payment payment) {
        String sql = "INSERT INTO payments (ticket_id, amount, payment_method, payment_date) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, payment.getTicket().getId());
            ps.setDouble(2, payment.getAmount());
            ps.setString(3, payment.getPaymentMethod());
            ps.setTimestamp(4, Timestamp.valueOf(payment.getPaymentDate()));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при сохранении платежа", e);
        }
    }

    public List<Payment> getAll() {
        List<Payment> list = new ArrayList<>();
        String sql = "SELECT id, ticket_id, amount, payment_method, payment_date FROM payments ORDER BY payment_date DESC";
        try (Connection con = DatabaseManager.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении платежей", e);
        }
        return list;
    }

    public Payment getById(int id) {
        String sql = "SELECT id, ticket_id, amount, payment_method, payment_date FROM payments WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске платежа", e);
        }
        return null;
    }

    public double getTotalRevenue() {
        String sql = "SELECT COALESCE(SUM(amount), 0) FROM payments";
        try (Connection con = DatabaseManager.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при подсчёте выручки", e);
        }
        return 0;
    }

    private Payment mapRow(ResultSet rs) throws SQLException {
        Ticket ticket = ticketDAO.getById(rs.getInt("ticket_id"));
        return new Payment(
                rs.getInt("id"),
                ticket,
                rs.getDouble("amount"),
                rs.getString("payment_method"),
                rs.getTimestamp("payment_date").toLocalDateTime()
        );
    }
}
