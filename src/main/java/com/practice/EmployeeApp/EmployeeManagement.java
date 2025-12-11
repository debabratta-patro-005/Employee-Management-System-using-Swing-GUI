package com.practice.EmployeeApp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class EmployeeManagement {

    private Connection conn = null;

    public EmployeeManagement() {
        try {
            conn = Database.getConnection();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Console method kept for compatibility
    public void getEmployeeDetails() {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM employee";
            pstmt = conn.prepareStatement(sql);
            rs = pstmt.executeQuery();
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", email: " + rs.getString("email") + ", phone: " + rs.getString("phone") + ", salary: " + rs.getDouble("salary"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) { e.printStackTrace(); }
        }
    }

    // Console method removed dependency on Scanner
    public Employee getEmployeeByIdConsole(int empId) {
        PreparedStatement pstmt = null;
        ResultSet rs = null;
        try {
            String sql = "SELECT * FROM employee WHERE id = ?";
            pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, empId);
            rs = pstmt.executeQuery();
            if (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") + ", Name: " + rs.getString("name") + ", email: " + rs.getString("email") + ", phone: " + rs.getString("phone") + ", salary: " + rs.getDouble("salary"));
            } else {
                System.out.println("Employee with ID " + empId + " not found.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception e) { e.printStackTrace(); }
            try { if (pstmt != null) pstmt.close(); } catch (Exception e) { e.printStackTrace(); }
        }
        return null; // kept for compatibility; use getEmployeeByIdObject for programmatic access
    }

    // DAO-style methods using Employee POJO
    public List<Employee> getAllEmployees() {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employee";
        try (PreparedStatement pstmt = conn.prepareStatement(sql); ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Employee e = new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("phone"), rs.getDouble("salary"));
                list.add(e);
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return list;
    }

    public Employee getEmployeeByIdObject(int empId) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, empId);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Employee(rs.getInt("id"), rs.getString("name"), rs.getString("email"), rs.getString("phone"), rs.getDouble("salary"));
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean addEmployee(Employee emp) {
        String sql = "INSERT INTO employee (id, name, email, phone, salary) VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, emp.getId());
            pstmt.setString(2, emp.getName());
            pstmt.setString(3, emp.getEmail());
            pstmt.setString(4, emp.getPhone());
            pstmt.setDouble(5, emp.getSalary());
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updateEmployeeField(int id, String field, String newValue) {
        if (field == null) return false;
        field = field.trim().toLowerCase();
        if (!("name".equals(field) || "email".equals(field) || "phone".equals(field))) {
            System.out.println("Invalid field: " + field);
            return false;
        }
        String sql = "UPDATE employee SET " + field + " = ? WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, newValue);
            pstmt.setInt(2, id);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteEmployeeById(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            return pstmt.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    // Backwards-compatibility method used by earlier UI code
    public boolean addEmployeeRecord(int id, String name, String email, String phone, double salary) {
        return addEmployee(new Employee(id, name, email, phone, salary));
    }
}