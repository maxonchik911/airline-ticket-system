package com.maxim.service;

import com.maxim.dao.EmployeeDAO;
import com.maxim.model.Admin;
import com.maxim.model.Employee;

import java.util.List;

public class EmployeeService {
    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    public void addEmployee(Employee employee) {
        employeeDAO.add(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeDAO.getAll();
    }

    public void deleteEmployee(int id) {
        employeeDAO.delete(id);
    }

    public void updateSalary(int id, double s) {
        employeeDAO.updateSalary(id, s);
    }

     //Создать администратора
    public void addAdmin(String firstName, String lastName,
                         String position, double salary, String accessLevel) {
        Admin admin = new Admin(0, firstName, lastName, position, salary, accessLevel);
        employeeDAO.add(admin);
    }
}