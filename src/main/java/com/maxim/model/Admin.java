package com.maxim.model;

public class Admin extends Employee {

    private String accessLevel;

    public Admin(int id,
                 String firstName,
                 String lastName,
                 String position,
                 double salary,
                 String accessLevel) {

        super(id, firstName, lastName, position, salary);

        this.accessLevel = accessLevel;
    }

    public String getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }
}
