package com.maxim.ui;

import com.maxim.model.Ticket;
import com.maxim.service.TicketService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TicketFrame extends JFrame {

    private JTable table;

    private final TicketService ticketService;

    public TicketFrame() {
        ticketService = new TicketService();
        setTitle("Tickets");
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
        table = new JTable();
        add(new JScrollPane(table), BorderLayout.CENTER);
        loadTickets();
        setVisible(true);
        JButton cancelButton =
                new JButton("Cancel Ticket");

        cancelButton.addActionListener(e ->
                cancelTicket()
        );

        add(cancelButton, BorderLayout.SOUTH);
    }

    private void cancelTicket() {
        int selectedRow = table.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Select a ticket!");
            return;
        }

        String ticketNumber =
                (String) table.getValueAt(selectedRow, 0);
        try {
            ticketService.cancelTicket(ticketNumber);
            JOptionPane.showMessageDialog(this,
                    "Ticket cancelled!");
            loadTickets();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    e.getMessage());
        }
    }

    private void loadTickets() {
        List<Ticket> tickets = ticketService.getAllTickets();
        String[] columns = {
                "Ticket Number",
                "Passenger",
                "Flight",
                "Seat",
                "Status"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0);

        for (Ticket t : tickets) {

            Object[] row = {
                    t.getTicketNumber(),
                    t.getPassenger().getFirstName() + " " +
                            t.getPassenger().getLastName(),
                    t.getFlight().getFlightNumber(),
                    t.getSeatNumber(),
                    t.getStatus()
            };

            model.addRow(row);
        }

        table.setModel(model);
    }
}