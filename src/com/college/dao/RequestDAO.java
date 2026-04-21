package com.college.dao;

import com.college.db.DBConnection;
import java.sql.*;

public class RequestDAO {
    public static boolean submitRegistration(String name, String email, String phone, String branch, String year, String password) {
        String query = "INSERT INTO Student_Request (name, email, phone, branch, year, password, request_type, status) VALUES (?, ?, ?, ?, ?, ?, 'Registration', 'Pending')";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setString(1, name);
            pstmt.setString(2, email);
            pstmt.setString(3, phone);
            pstmt.setString(4, branch);
            pstmt.setString(5, year);
            pstmt.setString(6, password);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public static ResultSet getPendingRequests() throws SQLException {
        String query = "SELECT request_id as ID, name as Name, email as Email, branch as Branch, year as Year, status as Status FROM Student_Request WHERE status = 'Pending'";
        Connection conn = DBConnection.getConnection();
        return conn.createStatement().executeQuery(query);
    }

    public static boolean approveRequest(int requestId) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            String getQ = "SELECT * FROM Student_Request WHERE request_id = ?";
            PreparedStatement getPs = conn.prepareStatement(getQ);
            getPs.setInt(1, requestId);
            ResultSet rs = getPs.executeQuery();
            if (rs.next()) {
                String name = rs.getString("name");
                String email = rs.getString("email");
                String pass = rs.getString("password");

                String uQ = "INSERT INTO users (username, password, role, email) VALUES (?, ?, 'Student', ?)";
                PreparedStatement uPs = conn.prepareStatement(uQ, Statement.RETURN_GENERATED_KEYS);
                uPs.setString(1, email); uPs.setString(2, pass); uPs.setString(3, email);
                uPs.executeUpdate();

                ResultSet uRs = uPs.getGeneratedKeys();
                if (uRs.next()) {
                    int uId = uRs.getInt(1);
                    String sQ = "INSERT INTO Student (user_id, full_name, roll_no) VALUES (?, ?, ?)";
                    PreparedStatement sPs = conn.prepareStatement(sQ);
                    sPs.setInt(1, uId); sPs.setString(2, name); sPs.setString(3, "STU" + uId);
                    sPs.executeUpdate();

                    String upQ = "UPDATE Student_Request SET status = 'Approved' WHERE request_id = ?";
                    PreparedStatement upPs = conn.prepareStatement(upQ);
                    upPs.setInt(1, requestId);
                    upPs.executeUpdate();
                    conn.commit();
                    return true;
                }
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }

    public static boolean rejectRequest(int requestId) {
        String query = "UPDATE Student_Request SET status = 'Rejected' WHERE request_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, requestId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
