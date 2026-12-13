package com.college.dao;

import com.college.model.Student;
import com.college.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** DAO = Data Access Object. All SQL queries live here (CRUD operations). */
public class StudentDAO {

    // CREATE
    public void addStudent(Student s) throws SQLException {
        String sql = "INSERT INTO students (student_id, name, usn, email, branch, semester) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, s.getStudentId());
            ps.setString(2, s.getName());
            ps.setString(3, s.getUsn());
            ps.setString(4, s.getEmail());
            ps.setString(5, s.getBranch());
            ps.setInt(6, s.getSemester());
            ps.executeUpdate();
        }
    }

    // READ (all)
    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM students ORDER BY student_id";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }

    // READ (one) - used to fill the edit form
    public Student getStudentById(int id) throws SQLException {
        String sql = "SELECT * FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapRow(rs);
                }
            }
        }
        return null;
    }

    // UPDATE (student_id cannot be changed, it is the primary key)
    public void updateStudent(Student s) throws SQLException {
        String sql = "UPDATE students SET name = ?, usn = ?, email = ?, branch = ?, semester = ? WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, s.getName());
            ps.setString(2, s.getUsn());
            ps.setString(3, s.getEmail());
            ps.setString(4, s.getBranch());
            ps.setInt(5, s.getSemester());
            ps.setInt(6, s.getStudentId());
            ps.executeUpdate();
        }
    }

    // DELETE
    public void deleteStudent(int id) throws SQLException {
        String sql = "DELETE FROM students WHERE student_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Converts one database row into a Student object
    private Student mapRow(ResultSet rs) throws SQLException {
        return new Student(
                rs.getInt("student_id"),
                rs.getString("name"),
                rs.getString("usn"),
                rs.getString("email"),
                rs.getString("branch"),
                rs.getInt("semester"));
    }
}
