package com.example.ems.model;

public class ContractEmployee extends Employee {

    public ContractEmployee(String name, String dept, double salary) {
        super(name, dept, salary, "CONTRACT");
    }

    @Override
    public double calculateSalary(int daysPresent) {

        double basic = getEmployeeSalary();
        double perDay = basic / 30;
        double total = perDay * daysPresent;

        double pf = total * 0.12;

        return total - pf;
    }
}




