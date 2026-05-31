package com.maxim.service;

import com.maxim.dao.FlightDAO;
import com.maxim.model.Flight;

import java.util.List;

public class FlightService {

    private final FlightDAO flightDAO = new FlightDAO();

    public List<Flight> getAllFlights() {
        return flightDAO.getAll();
    }
    public void addFlight(Flight flight) {
        flightDAO.add(flight);
    }
    public void deleteFlight(int id) {
        flightDAO.delete(id);
    }
    public Flight getById(int id) {
        return flightDAO.getById(id);
    }
}