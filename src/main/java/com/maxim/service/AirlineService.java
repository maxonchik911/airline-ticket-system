package com.maxim.service;

import com.maxim.dao.AirlineDAO;
import com.maxim.model.Airline;
import java.util.List;

public class AirlineService {
    private final AirlineDAO airlineDAO = new AirlineDAO();

    public void addAirline(Airline airline)  {
        airlineDAO.add(airline);
    }
    public List<Airline> getAllAirlines()  {
        return airlineDAO.getAll();
    }

    public void deleteAirline(int id)  {
        airlineDAO.delete(id);
    }
}