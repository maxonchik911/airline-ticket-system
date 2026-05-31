package com.maxim.dao;

import com.maxim.model.Admin;
import com.maxim.model.Employee;
import com.maxim.util.DatabaseManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeDAO {

    /** Сохраняет и обычного сотрудника, и администратора */
    public void add(Employee employee) {
        String sql = "INSERT INTO employees (first_name, last_name, position, salary, access_level) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, employee.getFirstName());
            ps.setString(2, employee.getLastName());
            ps.setString(3, employee.getPosition());
            ps.setDouble(4, employee.getSalary());
            // если Admin — записываем accessLevel, иначе NULL
            if (employee instanceof Admin) {
                ps.setString(5, ((Admin) employee).getAccessLevel());
            } else {
                ps.setNull(5, Types.VARCHAR);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при добавлении сотрудника", e);
        }
    }

    public List<Employee> getAll() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT id, first_name, last_name, position, salary, access_level FROM employees ORDER BY last_name";
        try (Connection con = DatabaseManager.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при получении сотрудников", e);
        }
        return list;
    }

    public Employee getById(int id) {
        String sql = "SELECT id, first_name, last_name, position, salary, access_level FROM employees WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при поиске сотрудника", e);
        }
        return null;
    }

    public void delete(int id) {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при удалении сотрудника", e);
        }
    }

    public void updateSalary(int id, double salary) {
        String sql = "UPDATE employees SET salary = ? WHERE id = ?";
        try (Connection con = DatabaseManager.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, salary);
            ps.setInt(2, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Ошибка при обновлении зарплаты", e);
        }
    }

    private Employee mapRow(ResultSet rs) throws SQLException {
        int    id          = rs.getInt("id");
        String firstName   = rs.getString("first_name");
        String lastName    = rs.getString("last_name");
        String position    = rs.getString("position");
        double salary      = rs.getDouble("salary");
        String accessLevel = rs.getString("access_level");

        if (accessLevel != null) {
            // строка с access_level → это Admin
            return new Admin(id, firstName, lastName, position, salary, accessLevel);
        } else {
            return new Employee(id, firstName, lastName, position, salary);
        }
    }
}
