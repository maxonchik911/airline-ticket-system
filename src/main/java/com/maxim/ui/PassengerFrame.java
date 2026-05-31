package com.maxim.ui;

import com.maxim.model.Passenger;
import com.maxim.service.PassengerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PassengerFrame extends JFrame {

    private JTable table;

    private final PassengerService passengerService;

    private JTextField firstNameField;
    private JTextField lastNameField;
    private JTextField passportField;
    private JTextField phoneField;
    private JTextField emailField;

    public PassengerFrame() {

        passengerService = new PassengerService();

        setTitle("Пассажиры");

        setSize(900, 500);

        setLocationRelativeTo(null);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        setLayout(new BorderLayout());

        table = new JTable();

        JScrollPane scrollPane = new JScrollPane(table);

        add(scrollPane, BorderLayout.CENTER);

        JPanel formPanel = new JPanel(new GridLayout(6, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Новый пассажир"));

        firstNameField = new JTextField();
        lastNameField  = new JTextField();
        passportField  = new JTextField();
        phoneField     = new JTextField();
        emailField     = new JTextField();

        formPanel.add(new JLabel("Имя:"));           formPanel.add(firstNameField);
        formPanel.add(new JLabel("Фамилия:"));        formPanel.add(lastNameField);
        formPanel.add(new JLabel("Паспорт:"));        formPanel.add(passportField);
        formPanel.add(new JLabel("Телефон:"));        formPanel.add(phoneField);
        formPanel.add(new JLabel("Email:"));          formPanel.add(emailField);

        JButton addButton = new JButton("Добавить пассажира");
        addButton.addActionListener(e -> addPassenger());
        formPanel.add(addButton);

        JButton deleteButton = new JButton("Удалить пассажира");
        deleteButton.addActionListener(e -> deletePassenger());
        formPanel.add(deleteButton);

        add(formPanel, BorderLayout.SOUTH);

        loadPassengers();

        setVisible(true);
    }

    private void deletePassenger() {

        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Выберите пассажира!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, "Удалить пассажира?", "Подтверждение", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            int passengerId = (int) table.getValueAt(selectedRow, 0);
            passengerService.deletePassenger(passengerId);
            loadPassengers();
        }
    }

    private void addPassenger() {

        String firstName = firstNameField.getText().trim();
        String lastName  = lastNameField.getText().trim();
        String passport  = passportField.getText().trim();
        String phone     = phoneField.getText().trim();
        String email     = emailField.getText().trim();

        if (firstName.isEmpty() || lastName.isEmpty() || passport.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Заполните обязательные поля: Имя, Фамилия, Паспорт",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Passenger passenger = new Passenger(0, firstName, lastName, passport, phone, email);
        passengerService.addPassenger(passenger);
        loadPassengers();
        clearFields();
    }

    private void clearFields() {
        firstNameField.setText("");
        lastNameField.setText("");
        passportField.setText("");
        phoneField.setText("");
        emailField.setText("");
    }

    private void loadPassengers() {

        List<Passenger> passengers = passengerService.getAllPassengers();

        String[] columns = {"ID", "Имя", "Фамилия", "Паспорт", "Телефон", "Email"};

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        for (Passenger p : passengers) {
            model.addRow(new Object[]{
                    p.getId(),
                    p.getFirstName(),
                    p.getLastName(),
                    p.getPassportNumber(),
                    p.getPhone(),
                    p.getEmail()
            });
        }

        table.setModel(model);
    }
}