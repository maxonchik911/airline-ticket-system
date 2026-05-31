package com.maxim.model;

import java.time.LocalDateTime;

public class Payment {

    private int id;
    private Ticket ticket;
    private double amount;
    private String paymentMethod;
    private LocalDateTime paymentDate;

    public Payment(int id,
                   Ticket ticket,
                   double amount,
                   String paymentMethod,
                   LocalDateTime paymentDate) {

        this.id = id;
        this.ticket = ticket;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
        this.paymentDate = paymentDate;
    }

    public int getId() {
        return id;
    }

    public Ticket getTicket() {
        return ticket;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public LocalDateTime getPaymentDate() {
        return paymentDate;
    }
}