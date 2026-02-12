package com.example.ems.repository;

import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.example.ems.model.UserRegister;
import com.example.ems.util.DatabaseConnection;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

	public boolean save(UserRegister user) {
	    String sql = "INSERT INTO users(username, password) VALUES (?, ?)";
	    try (Connection con = DatabaseConnection.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, user.getUsername());
	        ps.setString(2, user.getPassword());
	        int rows = ps.executeUpdate();
	        return rows > 0;  // return true if insert successful

	    } catch (SQLException e) {
	        System.out.println("Unable to save user: " + e.getMessage());
	        return false;
	    }
	}
    public boolean existsByUsername(String username) {

        String sql = "SELECT 1 FROM users WHERE username = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("Database error.");
            return false;
        }
    }

    public boolean existsByUsernameAndPassword(String username, String password) {

        String sql = "SELECT 1 FROM users WHERE username = ? AND password = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            return rs.next();

        } catch (Exception e) {
            System.out.println("Database connection issue. Please try again later.");
            return false;
        }
    }
    
    public void createTableIfNotExists() {

        String sql = """
            CREATE TABLE IF NOT EXISTS users (
                id INT PRIMARY KEY AUTO_INCREMENT,
                username VARCHAR(50) UNIQUE NOT NULL,
                password VARCHAR(100) NOT NULL
            )
            """;
        
        String emp="""
                CREATE TABLE IF NOT EXISTS employee (
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100) NOT NULL,
                department VARCHAR(100) NOT NULL,
                salary DOUBLE NOT NULL,
                employee_type VARCHAR(50),
                days_present INT DEFAULT 0
            )
            """;
        String att = """
                CREATE TABLE IF NOT EXISTS attendance (
                    id INT PRIMARY KEY AUTO_INCREMENT,
                    employee_id INT,
                    date DATE,
                    status VARCHAR(20),
                    FOREIGN KEY (employee_id) REFERENCES employee(id),
                    UNIQUE (employee_id, date)
                )
                """;

        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement()) {

            st.execute(sql);
            st.execute(emp);
            st.execute(att);

        } catch (Exception e) {
            System.out.println("Unable to initialize user table.");
        }
    }
    public void markAttendance(int empId, LocalDate date, String status) {

        if (isAttendanceMarked(empId, date)) {
            System.out.println("Attendance already marked for today!");
            return;
        }

        String sql = "INSERT INTO attendance(employee_id, date, status) VALUES (?, ?, ?)";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setDate(2, Date.valueOf(date));
            ps.setString(3, status);

            ps.executeUpdate();

            int totalDays = countPresentDays(empId);
            updatePresentDays(empId, totalDays);

            System.out.println("Attendance marked successfully!");

        } catch (SQLException e) {
            throw new RuntimeException("Unable to mark attendance. " + e.getMessage());
        }
    }

    
    public int getAttendance(int employeeId) {

        String sql = "SELECT days_present FROM employee WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt("days_present");
            } else {
                System.out.println("Attendance not marked for this employee.");
            }

        } catch (Exception e) {
//            System.out.println("Unable to fetch attendance.");
        	e.printStackTrace();
        }

        return 0;
    }
    
    public int countPresentDays(int employeeId) {

        String sql = "SELECT COUNT(*) FROM attendance WHERE employee_id = ? AND status = 'PRESENT'";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, employeeId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to count attendance.");
        }

        return 0;
    }
    public void updatePresentDays(int employeeId, int days) {

        String sql = "UPDATE employee SET days_present = ? WHERE id = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, days);
            ps.setInt(2, employeeId);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Unable to update present days.");
        }
    }
    public List<String> getAttendanceLogs(int empId) {

        List<String> logs = new ArrayList<>();

        String sql = "SELECT date, status FROM attendance WHERE employee_id = ? ORDER BY date DESC";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                logs.add(
                    rs.getDate("date") + " - " + rs.getString("status")
                );
            }

        } catch (Exception e) {
            throw new RuntimeException("Unable to fetch attendance logs.");
        }

        return logs;
    }
    
    public boolean isAttendanceMarked(int empId, LocalDate date) {

        String sql = "SELECT COUNT(*) FROM attendance WHERE employee_id = ? AND date = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, empId);
            ps.setDate(2, Date.valueOf(date));

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Unable to check attendance.");
        }

        return false;
    }


}

