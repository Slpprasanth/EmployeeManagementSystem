package com.example.ems.service;

import java.sql.SQLException;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.example.ems.model.ContractEmployee;
import com.example.ems.model.Employee;
import com.example.ems.model.FullTimeEmployee;
import com.example.ems.model.PartTimeEmployee;
import com.example.ems.repository.EmployeeRepository;

public class EmployeeService {

    private final EmployeeRepository repo = new EmployeeRepository();
    private final Scanner sc = new Scanner(System.in);
    
  //---------------------------------CREATE----------------------------------
    public void addEmployee() {

        String name;
        while (true) {
            System.out.print("Employee_Name: ");
            name = sc.nextLine().trim();
            
         // valid name
            if (name.isBlank()) {
                System.out.println("Name cannot be empty.");
            } else if (!name.matches("[A-Za-z ]+")) {
                System.out.println("Name should contain only letters.");
            } else {
                break; 
            }
        }

        String dept;
        while (true) {
            System.out.print("Employee_Department: ");
            dept = sc.nextLine().trim();
            
         // valid department
            if (dept.isBlank()) {
                System.out.println("Department cannot be empty.");
            } else if (!dept.matches("[A-Za-z ]+")) {
                System.out.println("Department should contain only letters.");
            } else if (dept.length() < 2) {
                System.out.println("Department name is too short.");
            } else {
                break; 
            }
        }

        double salary;
        while (true) {
            System.out.print("Employee_Salary: ");
            try {
                salary = sc.nextDouble();
                sc.nextLine();
                
             // valid salary
                if (salary <= 5000) {
                    System.out.println("Salary must be greater than zero.");
                } else {
                    break; 
                }
            } catch (InputMismatchException e) {
                System.out.println("Salary must be a number.");
                sc.nextLine(); 
            }
        }
        String type;
        while (true) {
            System.out.println("Select Employee Type:");
            System.out.println("	1. Full Time");
            System.out.println("	2. Part Time");
            System.out.println("	3. Contract");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    type = "FULL_TIME";
                    break;
                }
                case "2" -> {
                    type = "PART_TIME";
                    break;
                }
                case "3" -> {
                    type = "CONTRACT";
                    break;
                }
                default -> {
                    System.out.println("Invalid option. Please select 1, 2 or 3.");
                    continue;
                }
            }
            break;
        }

        try {
//            Employee emp = new Employee(name, dept, salary, type );
        	Employee emp;

        	switch (type.toUpperCase()) {
        	    case "FULL_TIME" -> emp = new FullTimeEmployee(name, dept, salary);
        	    case "PART_TIME" -> emp = new PartTimeEmployee(name, dept, salary);
        	    case "CONTRACT" -> emp = new ContractEmployee(name, dept, salary);
        	    default -> {
        	        System.out.println("Invalid employee type.");
        	        return;
        	    }
        	}
            repo.addEmployee(emp);
            System.out.println("Employee added successfully!");
        } catch (Exception e) {
            System.out.println("Unable to add employee. Please try again later.");
        }
    }

  //---------------------------------GET----------------------------------
    public void viewEmployees() {

        List<Employee> employees = repo.getAllEmployees();

        if (employees.isEmpty()) {
            System.out.println("No employees are added yet.");
            return;
        }

        employees.forEach(System.out::println);
    }
    
    //---------------------------------UPDATE----------------------------------
    public void updateEmployeeData() {
        System.out.print("Enter Employee ID to update: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        String name;
        while (true) {
            System.out.print("Employee_Name: ");
            name = sc.nextLine().trim();

            if (name.isBlank()) {
                System.out.println("Name cannot be empty.");
            } else if (!name.matches("[A-Za-z ]+")) {
                System.out.println("Name should contain only letters.");
            } else {
                break; // valid name
            }
        }

        String dept;
        while (true) {
            System.out.print("Employee_Department: ");
            dept = sc.nextLine().trim();

            if (dept.isBlank()) {
                System.out.println("Department cannot be empty.");
            } else if (!dept.matches("[A-Za-z ]+")) {
                System.out.println("Department should contain only letters.");
            } else if (dept.length() < 2) {
                System.out.println("Department name is too short.");
            } else {
                break; // valid department
            }
        }

        double salary;
        while (true) {
            System.out.print("Employee_Salary: ");
            try {
                salary = sc.nextDouble();
                sc.nextLine();

                if (salary <= 0) {
                    System.out.println("Salary must be greater than zero.");
                } else {
                    break; // valid salary
                }
            } catch (InputMismatchException e) {
                System.out.println("Salary must be a number.");
                sc.nextLine();
            }
        }
        
        String type;
        while (true) {
            System.out.println("Select Employee Type:");
            System.out.println("	1. Full Time");
            System.out.println("	2. Part Time");
            System.out.println("	3. Contract");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    type = "FULL_TIME";
                    break;
                }
                case "2" -> {
                    type = "PART_TIME";
                    break;
                }
                case "3" -> {
                    type = "CONTRACT";
                    break;
                }
                default -> {
                    System.out.println("Invalid option. Please select 1, 2 or 3.");
                    continue;
                }
            }
            break;
        }

        try {
//          Employee emp = new Employee(name, dept, salary, type );
      	Employee emp;

      	switch (type.toUpperCase()) {
      	    case "FULL_TIME" -> emp = new FullTimeEmployee(name, dept, salary);
      	    case "PART_TIME" -> emp = new PartTimeEmployee(name, dept, salary);
      	    case "CONTRACT" -> emp = new ContractEmployee(name, dept, salary);
      	    default -> {
      	        System.out.println("Invalid employee type.");
      	        return;
      	    }
      	}
          repo.updateEmployee(emp, id);
          System.out.println("Employee updated successfully");
      } catch (Exception e) {
          System.out.println("Unable to Update employee. Please try again later.");
      }
//        repo.updateEmployee(emp, id);

        
    }
    
  //---------------------------------DELETE----------------------------------
    public void deleteEmployee() {
        System.out.print("Enter Employee ID to delete: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline

        repo.deleteEmployee(id);
        System.out.println("Employee deleted successfully");
    }
    
}
