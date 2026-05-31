package com.maxim.ui;

import com.maxim.model.Admin;
import com.maxim.model.Employee;
import com.maxim.service.EmployeeService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeFrame extends JFrame {

    private final EmployeeService employeeService = new EmployeeService();

    private JTextField firstNameField, lastNameField, positionField, salaryField, accessLevelField;
    private JCheckBox isAdminCheck;
    private JTable table;

    public EmployeeFrame() {
        setTitle("Сотрудники");
        setSize(850, 530);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(6, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Новый сотрудник"));
        firstNameField = new JTextField();
        lastNameField = new JTextField();
        positionField = new JTextField();
        salaryField  = new JTextField();
        accessLevelField = new JTextField();
        isAdminCheck = new JCheckBox("Администратор");

        form.add(new JLabel("Имя:"));
        form.add(firstNameField);

        form.add(new JLabel("Фамилия:"));
        form.add(lastNameField);

        form.add(new JLabel("Должность:"));
        form.add(positionField);

        form.add(new JLabel("Зарплата:"));
        form.add(salaryField);
        form.add(isAdminCheck);
        form.add(accessLevelField);
        // accessLevelField подписываем через JLabel рядом с чекбоксом
        accessLevelField.setToolTipText("Уровень доступа (только для администратора)");

        isAdminCheck.addActionListener(e -> accessLevelField.setEnabled(isAdminCheck.isSelected()));
        accessLevelField.setEnabled(false);

        JButton addBtn = new JButton("Добавить");
        JButton deleteBtn = new JButton("Удалить");
        addBtn.addActionListener(e -> addEmployee());
        deleteBtn.addActionListener(e -> deleteEmployee());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addBtn); buttons.add(deleteBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        table = new JTable();
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadEmployees();
        setVisible(true);
    }

    private void loadEmployees() {
        List<Employee> employees = employeeService.getAllEmployees();
        String[] cols = {"ID", "Имя", "Фамилия", "Должность", "Зарплата", "Тип", "Уровень доступа"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Employee e : employees) {
            boolean isAdmin   = e instanceof Admin;
            String  accessLvl = isAdmin ? ((Admin) e).getAccessLevel() : "—";
            model.addRow(new Object[]{
                    e.getId(), e.getFirstName(), e.getLastName(),
                    e.getPosition(), e.getSalary(),
                    isAdmin ? "Администратор" : "Сотрудник",
                    accessLvl
            });
        }
        table.setModel(model);
    }

    private void addEmployee() {
        String firstName = firstNameField.getText().trim();
        String lastName = lastNameField.getText().trim();
        String position = positionField.getText().trim();
        String salaryStr = salaryField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || position.isEmpty() || salaryStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Заполните обязательные поля", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            double salary = Double.parseDouble(salaryStr);
            Employee emp;
            if (isAdminCheck.isSelected()) {
                String accessLevel = accessLevelField.getText().trim();
                if (accessLevel.isEmpty()) accessLevel = "USER";
                emp = new Admin(0, firstName, lastName, position, salary, accessLevel);
            } else {
                emp = new Employee(0, firstName, lastName, position, salary);
            }
            employeeService.addEmployee(emp);
            clearFields();
            loadEmployees();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Зарплата должна быть числом", "Ошибка", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteEmployee() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Выберите сотрудника"); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Удалить сотрудника?", "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            employeeService.deleteEmployee((int) table.getValueAt(row, 0));
            loadEmployees();
        }
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        positionField.setText("");
        salaryField.setText("");
        accessLevelField.setText("");
        isAdminCheck.setSelected(false);
        accessLevelField.setEnabled(false);
    }
}