package com.maxim.model;

public class Airport {

    private int id;
    private String name;
    private String city;
    private String country;
    private String airportCode;

    public Airport(int id, String name, String city, String country, String airportCode) {
        this.id = id;
        this.name = name;
        this.city = city;
        this.country = country;
        this.airportCode = airportCode;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getCity() {
        return city;
    }
    public String getCountry() {
        return country;
    }
    public String getAirportCode() {
        return airportCode;
    }

    @Override
    public String toString() {
        return city + " — " + name + " (" + airportCode + ")";
    }
}