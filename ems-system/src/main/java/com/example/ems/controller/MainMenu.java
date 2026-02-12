package com.example.ems.controller;

import com.example.ems.repository.UserRepository;
import com.example.ems.service.*;
import com.example.ems.service.PayrollService.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MainMenu {

    private final LoginService loginService = new LoginService();
    private final EmployeeService employeeService = new EmployeeService();
    private final PayrollService payrollService = new PayrollService();
    private final AttendanceService attendanceService = new AttendanceService();
    private final RegisterService registerService = new RegisterService();
    private final UserRepository userRepository = new UserRepository();

    
    public void start() {
    	userRepository.createTableIfNotExists();
        Scanner sc = new Scanner(System.in);
        int opt;

        do {
        	System.out.println("...........WELCOME..........");
            System.out.println("\n1. Login\n2. Register\n3. Exit");
            System.out.println("............................");
            System.out.print("Choose option: ");

            try {
                opt = sc.nextInt();
                sc.nextLine();

                switch (opt) {

                    case 1 -> {
                    	System.out.println("............................");
                        System.out.print("Username: ");
                        String user = sc.nextLine();

                        System.out.print("Password: ");
                        String pass = sc.nextLine(); 
                        	
                        if (loginService.login(user, pass)) {
                            int choice;
                            do {
                            	System.out.println("............................");
                                System.out.println("\n1. Employee Management \n2. Attendence Tracker \n3. Payroll Processing \n0. Log Out");
                                System.out.println("............................");
                                System.out.print("Choose option: ");

                                try {
                                    choice = sc.nextInt();
                                    sc.nextLine();
                                    switch(choice) {
                                    	case 1->{
                                    		int empChoice;
                                    		do {
                                    			System.out.println("............................");
                                    			System.out.println("\n1.Add Employee \n2.View Employees \n3.Update Employee \n4.Delete Employee \n0.Back");
                                    			System.out.println("............................");
                                    			System.out.print("Choose option: ");
                                    		try {
                                    			empChoice = sc.nextInt();
                                    			sc.nextLine();
                                    			switch (empChoice) {
	                                                case 1 -> employeeService.addEmployee();
	                                                case 2 -> employeeService.viewEmployees();
	                                                case 3 -> employeeService.updateEmployeeData();
	                                                case 4 -> employeeService.deleteEmployee();
	                                                case 0 -> {
	                                                	System.out.println("Going Back...");
	                                                	break;			
	                                                }
	                                                default -> System.out.println("Select a valid option!!!!!");
                                    			}
                                    		  }catch(InputMismatchException e) {
                                                  System.out.println("Please enter numbers only.");
                                                  sc.nextLine();
                                                  empChoice = -1;
                                    		 }
                                    		
                                    		}while(empChoice!=0);
                                    	}
                                    	case 2 -> {
                                    		int attChoice;
                                    		do{
                                    			System.out.println("............................");
                                    			System.out.println("\n1.Mark Attendence \n2.Attendence Report \n0.Back");
                                    			System.out.println("............................");
                                    			System.out.print("Choose option: ");
                                    			try {
                                    				attChoice=sc.nextInt();
                                    				sc.nextLine();
                                    				switch(attChoice) {
	                                    				case 1 -> attendanceService.markEmployeeAttendance();
	                                    				case 2 -> attendanceService.generateAttendanceReport();
	                                    				case 0 -> {
	                                    					System.out.println("Going Back...");
	                                    					break;
	                                    				}
                                    				}
                                    			}catch(InputMismatchException e) {
                                    				System.out.println("Please enter numbers only.");
                                    				sc.nextLine();
                                    				attChoice=-1;
                                    			}
                                    			
                                    		}while(attChoice!=0);
                                    	}
                                    	
                                    	case 3 -> payrollService.processPayroll();
                                    	case 0 -> System.out.println("Logging out...");
                                    	default -> System.out.println("Select a valid option!");

                                   }

                                } catch (InputMismatchException e) {
                                    System.out.println("Please enter numbers only.");
                                    sc.nextLine();
                                    choice = -1;
                                }

                            } while (choice != 0);
                        }else {
                            System.out.println("Invalid username or password.");
                            continue;
                        }
                    }

                    case 2 -> {
                    	while(true) {
                    		try {
	                    		System.out.println("............................");
	                            System.out.print("Username: ");
	                            String user = sc.nextLine();
	
	                            System.out.print("Password: ");
	                            String pass = sc.nextLine();
	                            System.out.println("............................");
	
	                            boolean success= registerService.register(user, pass);
	                            
	                            if (success) {
	                                System.out.println("User registered successfully!");
	                                break;  // exit loop after success
	                            }
                    		}catch (IllegalArgumentException e) {
                                // User friendly message
                                System.out.println("Error: " + e.getMessage());
                                System.out.println("Please try again.\n");
                    		}catch (Exception e) {
	                            System.out.println("Something went wrong. Please try later.");
	                            break;
	                        }
                    		
                    	}
                    	
                        
                    }

                    case 3 -> {
                        System.out.println("Exiting application...");
                        break;
                    }

                    default -> System.out.println("Select a valid option!");
                }

            } catch (InputMismatchException e) {
                System.out.println("Please enter a valid numeric option.");
                sc.nextLine();
                opt = -1;
            }

        } while (opt != 3);
    }
}




