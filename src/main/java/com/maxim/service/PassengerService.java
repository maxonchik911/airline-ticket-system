package com.maxim.service;


import com.maxim.dao.PassengerDAO;
import com.maxim.model.Passenger;

import java.util.List;

public class PassengerService {

    private final PassengerDAO passengerDAO;

    public PassengerService() {
        this.passengerDAO = new PassengerDAO();
    }

    // добавить пассажира
    public void addPassenger(Passenger passenger) {
        // здесь в будущем можно добавить проверки
        // например: уникальность паспорта, валидация email и т.д.

        passengerDAO.addPassenger(passenger);
    }

    // получить всех пассажиров
    public List<Passenger> getAllPassengers() {
        return passengerDAO.getAllPassengers();
    }

    // удалить пассажира
    public void deletePassenger(int id) {
        passengerDAO.deletePassenger(id);
    }
}