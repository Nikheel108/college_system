package com.college.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
import java.sql.SQLException;
import java.io.File;
import java.util.Scanner;

/**
 * SQLite Connection class for College Management System.
 * This is a "serverless" setup using a local file-based database.
 */
public class DBConnection {
    private static final String URL = "jdbc:sqlite:college_db.db";
    private static Connection connection = null;

    public static Connection getConnection() throws SQLException {
        if (connection == null || connection.isClosed()) {
            try {
                Class.forName("org.sqlite.JDBC");
                connection = DriverManager.getConnection(URL);
                // System.out.println("Success: Connected to SQLite database!");
            } catch (ClassNotFoundException e) {
                throw new SQLException("SQLite JDBC Driver not found.");
            }
        }
        return connection;
    }

    /**
     * Initializes the database by creating tables if they don't exist.
     * @param schemaFilePath Path to the schema.sql file
     */
    public static void initializeDatabase(String schemaFilePath) {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {
            
            File schemaFile = new File(schemaFilePath);
            if (!schemaFile.exists()) {
                System.err.println("Schema file not found at: " + schemaFilePath);
                return;
            }

            Scanner scanner = new Scanner(schemaFile);
            scanner.useDelimiter(";");
            while (scanner.hasNext()) {
                String sql = scanner.next().trim();
                if (!sql.isEmpty()) {
                    stmt.execute(sql);
                }
            }
            scanner.close();
            System.out.println("Database tables initialized successfully!");
            
        } catch (Exception e) {
            System.err.println("Database Initialization Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
