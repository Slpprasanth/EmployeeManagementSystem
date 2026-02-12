package com.example.ems.model;

public abstract class Employee {

    private int employeeId;
    private String employeeName;
    private String employeeDepartment;
    private double employeeSalary;
    private String employeeType;
    
    public Employee() {}

    public Employee(String employeeName, String employeeDepartment, double employeeSalary, String employeeType) {
        this.employeeName = employeeName;
        this.employeeDepartment = employeeDepartment;
        this.employeeSalary = employeeSalary;
        this.employeeType=employeeType;
    }
    public Employee(int employeeId, String employeeName, String employeeDepartment, double employeeSalary, String employeeType) {
    	this.employeeId=employeeId;
    	this.employeeName = employeeName;
        this.employeeDepartment = employeeDepartment;
        this.employeeSalary = employeeSalary;
        this.employeeType=employeeType;
    }
    
    public void setEmployeeId(int employeeId) {
    	this.employeeId=employeeId;
    }
    public void setEmployeeName(String employeeName) {
    	this.employeeName=employeeName;
    }
    public void setEmployeeDepartment(String employeeDepartment) {
    	this.employeeDepartment=employeeDepartment;
    }
    public void setEmployeeSalary(double employeeSalary) {
    	this.employeeSalary=employeeSalary;
    }
    public void setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
    }

    
    public int getEmployeeId(){ return employeeId;}
	public String getEmployeeName() { return employeeName;}
    public String getEmployeeDepartment() { return employeeDepartment;}
    public double getEmployeeSalary() { return employeeSalary;}
    public String getEmployeeType() {return employeeType;}
    
    public abstract double calculateSalary(int daysPresent);

    @Override
	public String toString() {
		return "Employee [EmployeeId=" + employeeId + ", EmployeeName=" + employeeName + ", EmployeeDepartment="
				+ employeeDepartment + ", EmployeeSalary=" + employeeSalary + ", EmployeeType=" + employeeType + "]";
	}
    
    
    
}
