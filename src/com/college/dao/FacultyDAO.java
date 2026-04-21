package com.college.dao;

import com.college.db.DBConnection;
import java.sql.*;

public class FacultyDAO {
    public static boolean registerFaculty(String name, String email, String dept, String password) {
        try (Connection conn = DBConnection.getConnection()) {
            conn.setAutoCommit(false);
            String uQ = "INSERT INTO users (username, password, role, email) VALUES (?, ?, 'Faculty', ?)";
            PreparedStatement uPs = conn.prepareStatement(uQ, Statement.RETURN_GENERATED_KEYS);
            uPs.setString(1, email); uPs.setString(2, password); uPs.setString(3, email);
            uPs.executeUpdate();

            ResultSet rs = uPs.getGeneratedKeys();
            if (rs.next()) {
                int uId = rs.getInt(1);
                String fQ = "INSERT INTO Faculty (user_id, full_name, designation) VALUES (?, ?, ?)";
                PreparedStatement fPs = conn.prepareStatement(fQ);
                fPs.setInt(1, uId); fPs.setString(2, name); fPs.setString(3, dept);
                fPs.executeUpdate();
                conn.commit();
                return true;
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return false;
    }
}
