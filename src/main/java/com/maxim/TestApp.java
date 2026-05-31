package com.maxim;

import com.maxim.model.Passenger;
import com.maxim.service.PassengerService;

public class TestApp {
    public static void main(String[] args) {

        PassengerService service = new PassengerService();

        Passenger p = new Passenger(
                0,
                "Ivan",
                "Petrov",
                "AB123457",
                "+123456788",
                "ivan@mail.com"
        );

        service.addPassenger(p);

        System.out.println("Passenger added!");

        service.getAllPassengers().forEach(passenger ->
                System.out.println(passenger.getFirstName() + " " + passenger.getLastName())
        );
    }
}
