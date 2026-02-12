package com.example.ems.model;

public class PartTimeEmployee extends Employee {

    public PartTimeEmployee(String name, String dept, double salary) {
        super(name, dept, salary, "PART_TIME");
    }

    @Override
    public double calculateSalary(int daysPresent) {
        return getEmployeeSalary() * daysPresent;
    }
}


