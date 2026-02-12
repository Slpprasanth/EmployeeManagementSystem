package com.example.ems.service;

import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.example.ems.model.Employee;
import com.example.ems.repository.EmployeeRepository;
import com.example.ems.repository.UserRepository;

public class AttendanceService {

	private final EmployeeRepository empRepo = new EmployeeRepository();
    private final UserRepository repo = new UserRepository();
    private final Scanner sc = new Scanner(System.in);

    public void markEmployeeAttendance() {

        int empId;

        while (true) {
            System.out.print("Enter Employee ID: ");
            try {
                empId = sc.nextInt();
                sc.nextLine();

                if (empId <= 0) {
                    System.out.println("Invalid employee ID.");
                } else {
                    break;
                }

            } catch (InputMismatchException e) {
                System.out.println("Employee ID must be a number.");
                sc.nextLine();
            }
        }

        String status;
        while (true) {
        	System.out.println("----------------------------");
            System.out.println("Select Status: ");
            System.out.println("	1.Present");
            System.out.println("	2.Absent");
            System.out.println("-----------------------------");
            System.out.print("Choose option: ");
            
            String choice = sc.nextLine().trim();
            
            switch (choice) {
	            case "1" -> {
	            	status = "Present";
	                break;
	            }
	            case "2" -> {
	            	status = "Absent";
	                break;
	            }
	            default -> {
                    System.out.println("Invalid option. Please select 1 or 2.");
                    continue;
                }
            }
            break;
        }

        try {
//        	EmployeeRepository empRepo = new EmployeeRepository();

        	if (!empRepo.existsById(empId)) {
        	    System.out.println("Employee ID not found. Please check the ID.");
        	    return;
        	}
            repo.markAttendance(empId, LocalDate.now(), status);
        } catch (Exception e) {
            System.out.println("Failed to mark attendance."+e.getMessage());
        }
    }
    public void generateAttendanceReport() {

        System.out.print("Enter Employee ID: ");
        int empId;

        try {
            empId = sc.nextInt();
            sc.nextLine();
        } catch (Exception e) {
            System.out.println("Invalid ID.");
            return;
        }

        Employee emp = empRepo.findById(empId);
        if (emp == null) {
            System.out.println("Employee not found.");
            return;
        }

        List<String> logs = repo.getAttendanceLogs(empId);

        if (logs.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }

        System.out.println("\nAttendance Report for " + emp.getEmployeeName());
        logs.forEach(System.out::println);
    }
}

