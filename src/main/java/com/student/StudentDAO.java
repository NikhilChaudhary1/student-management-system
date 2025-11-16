package com.student;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

// This class handles all the database operations.
// DAO stands for "Data Access Object".
public class StudentDAO {

    // --- !! MOST IMPORTANT STEP !! ---
    // Update this with the password you just created!
    private String jdbcURL = "jdbc:mysql://localhost:3306/student_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "password"; // <--- CHANGE THIS

    public StudentDAO() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        }
    }

    protected Connection getConnection() throws SQLException {
        // This will connect to your 'student_db' as the 'root' user
        return DriverManager.getConnection(jdbcURL, jdbcUsername, jdbcPassword);
    }

    // --- C: Create ---
    public void addStudent(Student student) {
        String sql = "INSERT INTO students (name, major, gpa) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, student.getName());
            pstmt.setString(2, student.getMajor());
            pstmt.setDouble(3, student.getGpa());

            pstmt.executeUpdate();
            System.out.println("SUCCESS: Added student " + student.getName());
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- R: Read (Get All) ---
    public List<Student> getAllStudents() {
        List<Student> students = new ArrayList<>();
        String sql = "SELECT * FROM students";
        try (Connection conn = getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                students.add(new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("major"),
                        rs.getDouble("gpa")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return students;
    }

    // --- U: Update ---
    public void updateStudentGpa(int studentId, double newGpa) {
        String sql = "UPDATE students SET gpa = ? WHERE id = ?";
        try (Connection conn = getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setDouble(1, newGpa);
            pstmt.setInt(2, studentId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("SUCCESS: Student ID " + studentId + " updated.");
            } else {
                System.out.println("NOTE: Student ID " + studentId + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // --- D: Delete ---
    public void deleteStudent(int studentId) {
        String sql = "DELETE FROM students WHERE id = ?";
        try (Connection conn = getConnection();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, studentId);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("SUCCESS: Student ID " + studentId + " deleted.");
            } else {
                System.out.println("NOTE: Student ID " + studentId + " not found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}