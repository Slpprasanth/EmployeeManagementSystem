package com.example.ems.service;

import java.util.Scanner;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.repository.UserRepository;

public class PayrollService implements PayrollOperations {
	
	private final UserRepository attendanceRepo = new UserRepository();

	@Override
    public double calculateEmployeeSalary(Employee emp) {

        int days = attendanceRepo.getAttendance(emp.getEmployeeId());
        if (days == 0) {
            System.out.println("No attendance found for this employee.");
            return 0;
        }
        double salary = emp.calculateSalary(days);
//        double perDaySalary = emp.getEmployeeSalary() / 30;
//        return perDaySalary * days;
        return salary;
    }

	@Override
    public void processPayroll() {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Employee ID: ");
        int id;

        try {
            id = sc.nextInt();
        } catch (Exception e) {
            System.out.println("Please enter valid numeric Employee ID.");
            return;
        }

        EmployeeRepository empRepo = new EmployeeRepository();
        Employee emp = empRepo.findById(id);

        if (emp == null) {
            System.out.println("Employee not found. Please check the ID.");
            return;
        }
        
        int days = attendanceRepo.getAttendance(id);

        if (days == 0) {
            System.out.println("Attendance not marked for this employee.");
            return;
        }

        double salary = calculateEmployeeSalary(emp);

        System.out.println("--------- PAYSLIP ---------");
        System.out.println("	Employee Name: " + emp.getEmployeeName());
        System.out.println("	Employee Type: " + emp.getEmployeeType());
        System.out.println("	Days Present: " + attendanceRepo.getAttendance(id));
        System.out.println("	Final Salary: " + salary);
        System.out.println("---------------------------");
    }

}

