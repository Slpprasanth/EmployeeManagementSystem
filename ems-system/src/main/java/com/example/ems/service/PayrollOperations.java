package com.example.ems.service;

import com.example.ems.model.Employee;

public interface PayrollOperations {

    double calculateEmployeeSalary(Employee emp);
    void processPayroll();
}

