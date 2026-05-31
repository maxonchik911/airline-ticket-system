package com.maxim.model;

public class Airline {

    private int id;
    private String name;
    private String country;
    private String airlineCode;

    public Airline(int id, String name, String country, String airlineCode) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.airlineCode = airlineCode;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public String getCountry() {
        return country;
    }
    public String getAirlineCode() {
        return airlineCode;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name + " (" + airlineCode + ")";
    }
}