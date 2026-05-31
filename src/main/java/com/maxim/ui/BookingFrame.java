package com.maxim.ui;

import com.maxim.model.Booking;
import com.maxim.model.Flight;
import com.maxim.model.Passenger;
import com.maxim.service.BookingService;
import com.maxim.service.FlightService;
import com.maxim.service.PassengerService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class BookingFrame extends JFrame {

    private final BookingService bookingService = new BookingService();
    private final PassengerService passengerService = new PassengerService();
    private final FlightService flightService = new FlightService();

    private JComboBox<Passenger> passengerCombo;
    private JComboBox<Flight> flightCombo;
    private JTable table;

    public BookingFrame() {
        setTitle("Бронирования");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(buildForm(), BorderLayout.NORTH);
        add(new JScrollPane(buildTable()), BorderLayout.CENTER);

        loadBookings();
        setVisible(true);
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridLayout(2, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Новое бронирование"));

        passengerCombo = new JComboBox<>();
        flightCombo = new JComboBox<>();

        passengerService.getAllPassengers().forEach(passengerCombo::addItem);
        flightService.getAllFlights().forEach(flightCombo::addItem);

        form.add(new JLabel("Пассажир:"));
        form.add(passengerCombo);
        form.add(new JLabel("Рейс:"));
        form.add(flightCombo);

        JButton bookBtn = new JButton("Забронировать");
        JButton cancelBtn = new JButton("Отменить");
        JButton confirmBtn = new JButton("Подтвердить");

        bookBtn.addActionListener(e -> createBooking());
        cancelBtn.addActionListener(e -> changeStatus("ОТМЕНЕНО"));
        confirmBtn.addActionListener(e -> changeStatus("ПОДТВЕРЖДЕНО"));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(bookBtn);
        buttons.add(cancelBtn);
        buttons.add(confirmBtn);

        JPanel top = new JPanel(new BorderLayout());
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        return top;
    }

    private JTable buildTable() {
        table = new JTable();
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        return table;
    }

    private void loadBookings() {
        List<Booking> bookings = bookingService.getAllBookings();
        String[] cols = {"ID", "Пассажир", "Рейс", "Дата бронирования", "Статус"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Booking b : bookings) {
            String passenger = b.getPassenger() != null
                    ? b.getPassenger().getLastName() + " " + b.getPassenger().getFirstName() : "—";
            String flight = b.getFlight() != null
                    ? b.getFlight().getFlightNumber() + " (" + b.getFlight().getDepartureCity() + " → " + b.getFlight().getArrivalCity() + ")" : "—";
            model.addRow(new Object[]{b.getId(), passenger, flight, b.getBookingDate(), b.getStatus()});
        }
        table.setModel(model);
    }

    private void createBooking() {
        Passenger passenger = (Passenger) passengerCombo.getSelectedItem();
        Flight flight = (Flight) flightCombo.getSelectedItem();

        if (passenger == null || flight == null) {
            JOptionPane.showMessageDialog(this,
                    "Сначала добавьте пассажиров и рейсы",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            bookingService.createBooking(passenger.getId(), flight.getId());
            loadBookings();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void changeStatus(String status) {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Выберите бронирование из таблицы");
            return;
        }
        int id = (int) table.getValueAt(row, 0);
        if (status.equals("ОТМЕНЕНО")) bookingService.cancelBooking(id);
        else bookingService.confirmBooking(id);
        loadBookings();
    }
}