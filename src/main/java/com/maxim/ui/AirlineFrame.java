package com.maxim.ui;

import com.maxim.model.Airline;
import com.maxim.service.AirlineService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AirlineFrame extends JFrame {

    private final AirlineService airlineService = new AirlineService();

    private JTextField nameField;
    private JTextField countryField;
    private JTextField codeField;
    private JTable table;

    public AirlineFrame() {
        setTitle("Авиакомпании");
        setSize(700, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // --- форма ввода ---
        JPanel form = new JPanel(new GridLayout(3, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Новая авиакомпания"));

        nameField = new JTextField();
        countryField = new JTextField();
        codeField = new JTextField();

        form.add(new JLabel("Название:"));
        form.add(nameField);

        form.add(new JLabel("Страна:"));
        form.add(countryField);

        form.add(new JLabel("Код (IATA):"));
        form.add(codeField);

        // --- кнопки ---
        JButton addBtn = new JButton("Добавить");
        JButton deleteBtn = new JButton("Удалить");

        addBtn.addActionListener(e -> addAirline());
        deleteBtn.addActionListener(e -> deleteAirline());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addBtn);
        buttons.add(deleteBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        // --- таблица ---
        table = new JTable();
        JScrollPane scroll = new JScrollPane(table);

        add(top, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        loadAirlines();
        setVisible(true);
    }

    private void loadAirlines() {
        List<Airline> airlines = airlineService.getAllAirlines();
        String[] cols = {"ID", "Название", "Страна", "Код"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Airline a : airlines) {
            model.addRow(new Object[]{a.getId(), a.getName(), a.getCountry(), a.getAirlineCode()});
        }
        table.setModel(model);
    }

    private void addAirline() {
        String name  = nameField.getText().trim();
        String country = countryField.getText().trim();
        String code  = codeField.getText().trim().toUpperCase();

        if (name.isEmpty() || country.isEmpty() || code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Заполните все поля", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            airlineService.addAirline(new Airline(0, name, country, code));
            clearFields();
            loadAirlines();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteAirline() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Выберите строку"); return; }
        int id = (int) table.getValueAt(row, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Удалить авиакомпанию?", "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            airlineService.deleteAirline(id);
            loadAirlines();
        }
    }

    private void clearFields() {
        nameField.setText("");
        countryField.setText("");
        codeField.setText("");
    }
}
