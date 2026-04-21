package com.college.dao;

import com.college.db.DBConnection;
import java.sql.*;

public class CourseDAO {
    public static ResultSet getAllCourses() throws SQLException {
        String q = "SELECT course_id as ID, course_name as Name, course_code as Code FROM Courses";
        return DBConnection.getConnection().createStatement().executeQuery(q);
    }

    public static boolean enrollStudent(int studentId, int courseId) {
        String check = "SELECT * FROM Enrollment WHERE student_id = ? AND course_id = ?";
        String insert = "INSERT INTO Enrollment (student_id, course_id) VALUES (?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement cp = conn.prepareStatement(check);
             PreparedStatement ip = conn.prepareStatement(insert)) {
            cp.setInt(1, studentId); cp.setInt(2, courseId);
            if (cp.executeQuery().next()) return false;
            ip.setInt(1, studentId); ip.setInt(2, courseId);
            return ip.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public static boolean addCourse(String name, String code, int facultyId) {
        String q = "INSERT INTO Courses (course_name, course_code, faculty_id) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(q)) {
            ps.setString(1, name); ps.setString(2, code); ps.setInt(3, facultyId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
