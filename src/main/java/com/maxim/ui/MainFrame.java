//package com.maxim.ui;
//
//import javax.swing.*;
//import java.awt.*;
//
//public class MainFrame extends JFrame {
//
//    public MainFrame() {
//
//        setTitle("Airline Ticket System");
//
//        setSize(500, 400);
//
//        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//
//        setLocationRelativeTo(null);
//
//        setLayout(new GridLayout(5, 1, 10, 10));
//
//        JButton passengersButton = new JButton("Passengers");
//        JButton flightsButton = new JButton("Flights");
//        JButton sellTicketButton = new JButton("Sell Ticket");
//        JButton ticketsButton = new JButton("Tickets");
//        JButton reportsButton = new JButton("Reports");
//
//        passengersButton.addActionListener(e ->
//                new PassengerFrame()
//        );
//
//        flightsButton.addActionListener(e ->
//                new FlightFrame()
//        );
//
//        sellTicketButton.addActionListener(e ->
//                new SellTicketFrame()
//        );
//
//        ticketsButton.addActionListener(e ->
//                new TicketFrame()
//        );
//
//        reportsButton.addActionListener(e ->
//                new ReportFrame()
//        );
//
//        add(passengersButton);
//        add(flightsButton);
//        add(sellTicketButton);
//        add(ticketsButton);
//        add(reportsButton);
//
//        setVisible(true);
//    }
//}

package com.maxim.ui;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    public MainFrame() {
        setTitle("Система учёта авиабилетов");
        setSize(420, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel("Авиакомпания", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        JPanel panel = new JPanel(new GridLayout(9, 1, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));

        JButton flightsBtn = new JButton(" Рейсы");
        JButton passengersBtn = new JButton(" Пассажиры");
        JButton ticketsBtn = new JButton(" Билеты");
        JButton sellBtn = new JButton(" Продажа билетов");
        JButton bookingsBtn = new JButton(" Бронирования");
        JButton paymentsBtn = new JButton(" Платежи");
        JButton airlinesBtn = new JButton(" Авиакомпании");
        JButton airportsBtn = new JButton(" Аэропорты");
        JButton employeesBtn= new JButton(" Сотрудники");


        flightsBtn.addActionListener(e -> new FlightFrame());
        passengersBtn.addActionListener(e -> new PassengerFrame());
        ticketsBtn.addActionListener(e -> new TicketFrame());
        sellBtn.addActionListener(e -> new SellTicketFrame());
        bookingsBtn.addActionListener(e -> new BookingFrame());
        paymentsBtn.addActionListener(e -> new PaymentFrame());
        airlinesBtn.addActionListener(e -> new AirlineFrame());
        airportsBtn.addActionListener(e -> new AirportFrame());
        employeesBtn.addActionListener(e -> new EmployeeFrame());


        panel.add(flightsBtn);
        panel.add(passengersBtn);
        panel.add(ticketsBtn);
        panel.add(sellBtn);
        panel.add(bookingsBtn);
        panel.add(paymentsBtn);
        panel.add(airlinesBtn);
        panel.add(airportsBtn);
        panel.add(employeesBtn);


        add(panel, BorderLayout.CENTER);
        setVisible(true);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(MainFrame::new);
    }
}
