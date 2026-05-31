package com.maxim.model;

public class Passenger extends Person {
    private String passportNumber;
    private String phone;
    private String email;

    public Passenger(int id, String firstName, String lastName,
                     String passportNumber, String phone, String email) {
        super(id, firstName, lastName);
        this.passportNumber = passportNumber;
        this.phone = phone;
        this.email = email;
    }

    public String getPassportNumber() {
        return passportNumber;
    }
    public String getPhone() {
        return phone;
    }
    public String getEmail() {
        return email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return getLastName() + " " + getFirstName() + " (" + passportNumber + ")";
    }
}