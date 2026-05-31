package com.maxim.model;

public class Employee extends Person {

    private String position;
    private double salary;

    public Employee(int id,
                    String firstName,
                    String lastName,
                    String position,
                    double salary) {

        super(id, firstName, lastName);

        this.position = position;
        this.salary = salary;
    }

    public String getPosition() {
        return position;
    }

    public double getSalary() {
        return salary;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }
}
