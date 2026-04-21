package com.college.dao;

import com.college.db.DBConnection;
import java.sql.*;

public class StudentDAO {
    public static boolean updateProfile(int studentId, String email, String phone, String photoPath) {
        String q1 = "UPDATE Student SET contact_no = ?, photo = ? WHERE student_id = ?";
        String q2 = "UPDATE users SET email = ? WHERE user_id = (SELECT user_id FROM Student WHERE student_id = ?)";
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement ps1 = conn.prepareStatement(q1);
                 PreparedStatement ps2 = conn.prepareStatement(q2)) {
                ps1.setString(1, phone);
                ps1.setString(2, photoPath);
                ps1.setInt(3, studentId);
                ps1.executeUpdate();

                ps2.setString(1, email);
                ps2.setInt(2, studentId);
                ps2.executeUpdate();

                conn.commit();
                return true;
            } catch (SQLException e) {
                conn.rollback();
                e.printStackTrace();
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public static ResultSet getStudentStats(int studentId) throws SQLException {
        // This is a simplified fetch; usually would be separate methods
        String q = "SELECT (SELECT AVG(marks_obtained/total_marks*10) FROM Marks WHERE student_id = ?) as cgpa, " +
                   "(SELECT (SUM(CASE WHEN status='Present' THEN 1 ELSE 0 END)/COUNT(*))*100 FROM Attendance WHERE student_id = ?) as attendance, " +
                   "(SELECT COUNT(*) FROM Enrollment WHERE student_id = ?) as courses";
        Connection conn = DBConnection.getConnection();
        PreparedStatement ps = conn.prepareStatement(q);
        ps.setInt(1, studentId);
        ps.setInt(2, studentId);
        ps.setInt(3, studentId);
        return ps.executeQuery();
    }
}
