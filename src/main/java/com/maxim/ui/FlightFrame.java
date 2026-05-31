package com.maxim.ui;

import com.maxim.model.Airline;
import com.maxim.model.Airport;
import com.maxim.model.Flight;
import com.maxim.service.AirlineService;
import com.maxim.service.AirportService;
import com.maxim.service.FlightService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;

public class FlightFrame extends JFrame {

    private static final DateTimeFormatter FMT =
            DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final FlightService flightService = new FlightService();
    private final AirlineService airlineService = new AirlineService();
    private final AirportService airportService = new AirportService();

    private JTextField flightNumberField;
    private JTextField departureDateField;
    private JTextField arrivalDateField;
    private JTextField priceField;
    private JTextField seatsField;
    private JComboBox<Airline> airlineCombo;
    private JComboBox<Airport> departureCombo;
    private JComboBox<Airport> arrivalCombo;
    private JTable table;

    public FlightFrame() {
        setTitle("Рейсы");
        setSize(1100, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(buildForm(), BorderLayout.SOUTH);
        add(new JScrollPane(buildTable()), BorderLayout.CENTER);

        loadFlights();
        setVisible(true);
    }

    private JTable buildTable() {
        table = new JTable();
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return table;
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridLayout(5, 4, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Новый рейс"));

        flightNumberField  = new JTextField();
        departureDateField = new JTextField("дд.мм.гггг чч:мм");
        arrivalDateField = new JTextField("дд.мм.гггг чч:мм");
        priceField  = new JTextField();
        seatsField = new JTextField();

        airlineCombo = new JComboBox<>();
        departureCombo = new JComboBox<>();
        arrivalCombo = new JComboBox<>();

        airlineService.getAllAirlines().forEach(airlineCombo::addItem);
        airportService.getAllAirports().forEach(departureCombo::addItem);
        airportService.getAllAirports().forEach(arrivalCombo::addItem);

        form.add(new JLabel("Номер рейса:"));
        form.add(flightNumberField);

        form.add(new JLabel("Авиакомпания:"));
        form.add(airlineCombo);

        form.add(new JLabel("Аэропорт вылета:"));
        form.add(departureCombo);

        form.add(new JLabel("Аэропорт прилёта:"));
        form.add(arrivalCombo);

        form.add(new JLabel("Время вылета:"));
        form.add(departureDateField);

        form.add(new JLabel("Время прилёта:"));
        form.add(arrivalDateField);

        form.add(new JLabel("Цена (₽):"));
        form.add(priceField);

        form.add(new JLabel("Мест:"));
        form.add(seatsField);

        JButton addBtn = new JButton("Добавить");
        JButton deleteBtn = new JButton("Удалить");
        addBtn.addActionListener(e -> addFlight());
        deleteBtn.addActionListener(e -> deleteFlight());

        form.add(addBtn);
        form.add(deleteBtn);

        return form;
    }

    private void loadFlights() {
        String[] columns = {
                "ID", "Номер", "Авиакомпания",
                "Откуда", "Куда",
                "Вылет", "Прилёт",
                "Цена", "Мест"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };

        for (Flight f : flightService.getAllFlights()) {
            model.addRow(new Object[]{
                    f.getId(),
                    f.getFlightNumber(),
                    f.getAirline().getName(),
                    f.getDepartureAirport().getCity() + " (" + f.getDepartureAirport().getAirportCode() + ")",
                    f.getArrivalAirport().getCity()   + " (" + f.getArrivalAirport().getAirportCode()   + ")",
                    f.getDepartureTime().format(FMT),
                    f.getArrivalTime().format(FMT),
                    f.getPrice(),
                    f.getAvailableSeats()
            });
        }

        table.setModel(model);
    }

    private void addFlight() {
        Airline airline = (Airline) airlineCombo.getSelectedItem();
        Airport departure = (Airport) departureCombo.getSelectedItem();
        Airport arrival = (Airport) arrivalCombo.getSelectedItem();

        if (airline == null || departure == null || arrival == null) {
            showError("Сначала добавьте авиакомпании и аэропорты");
            return;
        }
        if (departure.getId() == arrival.getId()) {
            showError("Аэропорт вылета и прилёта не могут совпадать");
            return;
        }

        String number = flightNumberField.getText().trim();
        String price = priceField.getText().trim();
        String seats = seatsField.getText().trim();

        if (number.isEmpty() || price.isEmpty() || seats.isEmpty()) {
            showError("Заполните все поля");
            return;
        }

        try {
            LocalDateTime depTime = LocalDateTime.parse(departureDateField.getText().trim(), FMT);
            LocalDateTime arrTime = LocalDateTime.parse(arrivalDateField.getText().trim(), FMT);

            if (!arrTime.isAfter(depTime)) {
                showError("Время прилёта должно быть позже времени вылета");
                return;
            }

            flightService.addFlight(new Flight(
                    0, number, airline, departure, arrival,
                    depTime, arrTime,
                    Double.parseDouble(price),
                    Integer.parseInt(seats)
            ));

            clearFields();
            loadFlights();

        } catch (DateTimeParseException e) {
            showError("Формат даты: дд.мм.гггг чч:мм\nНапример: 25.05.2026 14:30");
        } catch (NumberFormatException e) {
            showError("Цена и количество мест должны быть числами");
        }
    }

    private void deleteFlight() {
        int row = table.getSelectedRow();
        if (row == -1) {
            showError("Выберите рейс");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(
                this, "Удалить рейс? Все билеты на него тоже удалятся.",
                "Подтверждение", JOptionPane.YES_NO_OPTION);

        if (confirm == JOptionPane.YES_OPTION) {
            flightService.deleteFlight((int) table.getValueAt(row, 0));
            loadFlights();
        }
    }

    private void clearFields() {
        flightNumberField.setText("");
        departureDateField.setText("дд.мм.гггг чч:мм");
        arrivalDateField.setText("дд.мм.гггг чч:мм");
        priceField.setText("");
        seatsField.setText("");
    }

    private void showError(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Ошибка", JOptionPane.ERROR_MESSAGE);
    }
}