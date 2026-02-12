package com.example.ems.repository;

import com.example.ems.model.ContractEmployee;
import com.example.ems.model.Employee;
import com.example.ems.model.FullTimeEmployee;
import com.example.ems.model.PartTimeEmployee;
import com.example.ems.util.DatabaseConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmployeeRepository {

    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employee(name, department, salary, employee_type) VALUES (?, ?, ?, ?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getEmployeeDepartment());
            ps.setDouble(3, emp.getEmployeeSalary());
            ps.setString(4, emp.getEmployeeType());
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee";

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {            	
                String name = rs.getString("name");
                String dept = rs.getString("department");
                double salary = rs.getDouble("salary");
                String type = rs.getString("employee_type");
                int id = rs.getInt("id");

                Employee emp;

                switch (type) {
                    case "FULL_TIME" -> emp = new FullTimeEmployee(name, dept, salary);
                    case "PART_TIME" -> emp = new PartTimeEmployee(name, dept, salary);
                    case "CONTRACT" -> emp = new ContractEmployee(name, dept, salary);
                    default -> emp = new FullTimeEmployee(name, dept, salary);
                }
                emp.setEmployeeId(id);
                list.add(emp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void updateEmployee(Employee emp,int id) {
        String sql = "UPDATE employee SET name=?, department=?, salary=?, employee_type=? WHERE id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, emp.getEmployeeName());
            ps.setString(2, emp.getEmployeeDepartment());
            ps.setDouble(3, emp.getEmployeeSalary());
            ps.setString(4, emp.getEmployeeType());
            ps.setInt(5, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {
        String sql = "DELETE FROM employee WHERE id=?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public Employee findById(int id) {

        String sql = "SELECT * FROM employee WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String name = rs.getString("name");
                String dept = rs.getString("department");
                double salary = rs.getDouble("salary");
                String type = rs.getString("employee_type");

                Employee emp;

                switch (type) {
                    case "FULL_TIME" -> emp = new FullTimeEmployee(name, dept, salary);
                    case "PART_TIME" -> emp = new PartTimeEmployee(name, dept, salary);
                    case "CONTRACT" -> emp = new ContractEmployee(name, dept, salary);
                    default -> emp = new FullTimeEmployee(name, dept, salary);
                }

                emp.setEmployeeId(id);
                return emp;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }
    public boolean existsById(int id) {

        String sql = "SELECT id FROM employee WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            return rs.next(); // true if found

        } catch (SQLException e) {
            throw new RuntimeException("Unable to verify employee.");
        }
    }



}
