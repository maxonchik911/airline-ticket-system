package com.maxim.ui;

import com.maxim.model.Airport;
import com.maxim.service.AirportService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AirportFrame extends JFrame {

    private final AirportService airportService = new AirportService();

    private JTextField nameField, cityField, countryField, codeField;
    private JTable table;

    public AirportFrame() {
        setTitle("Аэропорты");
        setSize(750, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel form = new JPanel(new GridLayout(4, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Новый аэропорт"));
        nameField = new JTextField();
        cityField = new JTextField();
        countryField = new JTextField();
        codeField = new JTextField();
        form.add(new JLabel("Название:"));
        form.add(nameField);

        form.add(new JLabel("Город:"));
        form.add(cityField);

        form.add(new JLabel("Страна:"));
        form.add(countryField);

        form.add(new JLabel("Код (IATA):"));
        form.add(codeField);

        JButton addBtn = new JButton("Добавить");
        JButton deleteBtn = new JButton("Удалить");
        addBtn.addActionListener(e  -> addAirport());
        deleteBtn.addActionListener(e -> deleteAirport());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(addBtn); buttons.add(deleteBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        table = new JTable();
        add(top, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        loadAirports();
        setVisible(true);
    }

    private void loadAirports() {
        List<Airport> airports = airportService.getAllAirports();
        String[] cols = {"ID", "Название", "Город", "Страна", "Код"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Airport a : airports)
            model.addRow(new Object[]{a.getId(), a.getName(), a.getCity(), a.getCountry(), a.getAirportCode()});
        table.setModel(model);
    }

    private void addAirport() {
        String name = nameField.getText().trim(), city = cityField.getText().trim(),
                country = countryField.getText().trim(), code = codeField.getText().trim().toUpperCase();
        if (name.isEmpty() || city.isEmpty() || country.isEmpty() || code.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Заполните все поля", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }
        try {
            airportService.addAirport(new Airport(0, name, city, country, code));
            nameField.setText(""); cityField.setText(""); countryField.setText(""); codeField.setText("");
            loadAirports();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteAirport() {
        int row = table.getSelectedRow();
        if (row == -1) { JOptionPane.showMessageDialog(this, "Выберите строку"); return; }
        int confirm = JOptionPane.showConfirmDialog(this, "Удалить аэропорт?", "Подтверждение", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            airportService.deleteAirport((int) table.getValueAt(row, 0));
            loadAirports();
        }
    }
}