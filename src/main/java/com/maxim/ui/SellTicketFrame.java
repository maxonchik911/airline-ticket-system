package com.maxim.ui;

import com.maxim.model.Flight;
import com.maxim.model.Passenger;
import com.maxim.service.FlightService;
import com.maxim.service.PassengerService;
import com.maxim.service.TicketService;

import javax.swing.*;
import java.awt.*;

public class SellTicketFrame extends JFrame {

    private final TicketService ticketService = new TicketService();
    private final PassengerService passengerService = new PassengerService();
    private final FlightService flightService = new FlightService();

    private JComboBox<Passenger> passengerCombo;
    private JComboBox<Flight> flightCombo;
    private JTextField seatField;

    public SellTicketFrame() {
        setTitle("Продажа билета");
        setSize(450, 220);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new GridLayout(4, 2, 10, 10));

        passengerCombo = new JComboBox<>();
        flightCombo = new JComboBox<>();
        seatField = new JTextField();

        // загружаем пассажиров и рейсы
        passengerService.getAllPassengers().forEach(passengerCombo::addItem);
        flightService.getAllFlights().forEach(flightCombo::addItem);

        add(new JLabel("Пассажир:"));
        add(passengerCombo);

        add(new JLabel("Рейс:"));
        add(flightCombo);

        add(new JLabel("Место (пр. 12A):"));
        add(seatField);

        JButton sellButton = new JButton("Продать билет");
        sellButton.addActionListener(e -> sellTicket());
        add(new JLabel());
        add(sellButton);

        setVisible(true);
    }

    private void sellTicket() {
        Passenger passenger = (Passenger)
                passengerCombo.getSelectedItem();
        Flight flight = (Flight)
                flightCombo.getSelectedItem();
        String seat = seatField.getText().trim();

        if (passenger == null || flight == null) {
            JOptionPane.showMessageDialog(this,
                    "Сначала добавьте пассажиров и рейсы",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (seat.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Введите номер места",
                    "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            ticketService.sellTicket(passenger.getId(), flight.getId(), seat);
            JOptionPane.showMessageDialog(this,
                    "Билет успешно продан!\n" +
                            "Пассажир: " + passenger.getFirstName() + " " + passenger.getLastName() + "\n" +
                            "Рейс: " + flight.getFlightNumber() + "\n" +
                            "Место: " + seat);
            seatField.setText("");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}