package com.maxim.service;

import com.maxim.dao.AirportDAO;
import com.maxim.model.Airport;
import java.util.List;

public class AirportService {
    private final AirportDAO airportDAO = new AirportDAO();

    public void addAirport(Airport airport)  {
        airportDAO.add(airport);
    }
    public List<Airport> getAllAirports() {
        return airportDAO.getAll();
    }
    public void deleteAirport(int id) {
        airportDAO.delete(id);
    }
}