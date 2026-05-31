package com.maxim.service;

import com.maxim.dao.PaymentDAO;
import com.maxim.dao.TicketDAO;
import com.maxim.model.Payment;
import com.maxim.model.Ticket;

import java.time.LocalDateTime;
import java.util.List;

public class PaymentService {
    private final PaymentDAO paymentDAO = new PaymentDAO();
    private final TicketDAO  ticketDAO  = new TicketDAO();


    public void pay(String ticketNumber, String paymentMethod) {
        Ticket ticket = ticketDAO.getByNumber(ticketNumber);
        if (ticket == null) throw new RuntimeException("Билет не найден: " + ticketNumber);

        Payment payment = new Payment(0, ticket, ticket.getFlight().getPrice(),
                paymentMethod, LocalDateTime.now());
        paymentDAO.save(payment);
    }

    public List<Payment> getAllPayments() {
        return paymentDAO.getAll();
    }
    public double getTotalRevenue() {
        return paymentDAO.getTotalRevenue();
    }
}