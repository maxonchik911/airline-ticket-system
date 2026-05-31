package com.maxim;

import com.maxim.service.TicketService;

public class TestTicketSale {

    public static void main(String[] args) {

        TicketService ticketService = new TicketService();

        try {

            // passenger_id = 1
            // flight_id = 1

            ticketService.sellTicket(
                    1,
                    1,
                    "A1"
            );

            System.out.println("Ticket sold successfully!");

        } catch (Exception e) {

            System.out.println("Error while selling ticket:");
            e.printStackTrace();
        }
    }
}
