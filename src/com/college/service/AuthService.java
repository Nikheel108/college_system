package com.college.service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import com.college.db.DBConnection;

/**
 * Service class for handling Authentication logic.
 */
public class AuthService {

    /**
     * Authenticates a user against the database.
     * 
     * @param username The username entered.
     * @param password The password entered.
     * @return The user's role if authenticated, null otherwise.
     */
    public String authenticate(String username, String password) {
        String query = "SELECT role FROM users WHERE username = ? AND password = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(query)) {
            
            pstmt.setString(1, username);
            pstmt.setString(2, password); // Note: In a real app, use BCrypt hashing
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("role");
                }
            }
        } catch (SQLException e) {
            System.err.println("Authentication Error: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
}
