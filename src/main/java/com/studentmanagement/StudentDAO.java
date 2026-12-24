package com.studentmanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    public void addStudent(Student student)
            throws SQLException, ClassNotFoundException {

        String query = "INSERT INTO students (name, email, branch, age) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getBranch());
            ps.setInt(4, student.getAge());

            ps.executeUpdate();

            System.out.println("Student added successfully!");
        }
    }
    public List<Student> getAllStudents()
            throws SQLException, ClassNotFoundException {

        List<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Student student = new Student(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("branch"),
                        rs.getInt("age")
                );

                students.add(student);
            }
        }

        return students;
    }
    public Student getStudentById(int id)
            throws SQLException, ClassNotFoundException {

        String query = "SELECT * FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    return new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("branch"),
                            rs.getInt("age")
                    );
                }
            }
        }

        return null;
    }
    public void updateStudent(Student student)
            throws SQLException, ClassNotFoundException {

        String query = "UPDATE students SET name = ?, email = ?, branch = ?, age = ? WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getBranch());
            ps.setInt(4, student.getAge());
            ps.setInt(5, student.getId());

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student updated successfully!");
            } else {
                System.out.println("Student not found!");
            }
        }
    }
    public void deleteStudent(int id)
            throws SQLException, ClassNotFoundException {

        String query = "DELETE FROM students WHERE id = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setInt(1, id);

            int rowsAffected = ps.executeUpdate();

            if (rowsAffected > 0) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Student not found!");
            }
        }
    }
    public List<Student> getStudentsByBranch(String branch)
            throws SQLException, ClassNotFoundException {

        List<Student> students = new ArrayList<>();

        String query = "SELECT * FROM students WHERE branch = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, branch);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Student student = new Student(
                            rs.getInt("id"),
                            rs.getString("name"),
                            rs.getString("email"),
                            rs.getString("branch"),
                            rs.getInt("age")
                    );

                    students.add(student);
                }
            }
        }

        return students;
    }
}