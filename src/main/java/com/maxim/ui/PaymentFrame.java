package com.maxim.ui;

import com.maxim.model.Payment;
import com.maxim.model.Ticket;
import com.maxim.service.PaymentService;
import com.maxim.service.TicketService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PaymentFrame extends JFrame {

    private final PaymentService paymentService = new PaymentService();
    private final TicketService ticketService = new TicketService();

    private JComboBox<Ticket> ticketCombo;
    private JComboBox<String> methodCombo;
    private JTable table;
    private JLabel totalLabel;

    public PaymentFrame() {
        setTitle("Платежи");
        setSize(900, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        add(buildForm(), BorderLayout.NORTH);
        add(new JScrollPane(buildTable()), BorderLayout.CENTER);

        loadPayments();
        setVisible(true);
    }

    private JPanel buildForm() {
        JPanel form = new JPanel(new GridLayout(2, 2, 6, 6));
        form.setBorder(BorderFactory.createTitledBorder("Новый платёж"));

        ticketCombo = new JComboBox<>();
        methodCombo = new JComboBox<>(new String[]{"CARD", "CASH", "ONLINE"});

        ticketService.getAllTickets().forEach(ticketCombo::addItem);

        form.add(new JLabel("Билет:"));
        form.add(ticketCombo);

        form.add(new JLabel("Способ оплаты:"));
        form.add(methodCombo);

        JButton payBtn = new JButton("Оплатить");
        totalLabel = new JLabel("Общая выручка: —");

        payBtn.addActionListener(e -> pay());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttons.add(payBtn);
        buttons.add(totalLabel);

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

    private void loadPayments() {
        List<Payment> payments = paymentService.getAllPayments();
        String[] cols = {"ID", "Пассажир", "Рейс", "Сумма", "Способ оплаты", "Дата"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        for (Payment p : payments) {
            String passenger = "—", flight = "—";
            if (p.getTicket() != null) {
                Ticket t = p.getTicket();
                if (t.getPassenger() != null)
                    passenger = t.getPassenger().getLastName() + " " + t.getPassenger().getFirstName();
                if (t.getFlight() != null)
                    flight = t.getFlight().getFlightNumber();
            }
            model.addRow(new Object[]{
                    p.getId(), passenger, flight,
                    String.format("%.2f ₽", p.getAmount()),
                    p.getPaymentMethod(),
                    p.getPaymentDate()
            });
        }
        table.setModel(model);

        double total = paymentService.getTotalRevenue();
        totalLabel.setText(String.format("Общая выручка: %.2f ₽", total));
    }

    private void pay() {
        Ticket ticket = (Ticket) ticketCombo.getSelectedItem();
        String method = (String) methodCombo.getSelectedItem();

        if (ticket == null) {
            JOptionPane.showMessageDialog(this,
                    "Сначала продайте билет", "Ошибка", JOptionPane.ERROR_MESSAGE);
            return;
        }

        try {
            paymentService.pay(ticket.getTicketNumber(), method);
            loadPayments();
            JOptionPane.showMessageDialog(this,
                    "Оплата прошла успешно!\nСумма: " + ticket.getFlight().getPrice() + " ₽");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE);
        }
    }
}