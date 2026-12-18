package com.training.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcBasics {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Basics ===");

        // This class intentionally shows the raw DriverManager approach first.
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("Driver not found: " + DRIVER);
            return;
        }

        try (Connection connection = DriverManager.getConnection(
                URL,
                USERNAME,
                PASSWORD)) {
            // Once the connection is open, students can inspect simple metadata.
            DatabaseMetaData metaData = connection.getMetaData();
            System.out.println("Connection status: SUCCESS");
            System.out.println("Database: " + metaData.getDatabaseProductName());
            System.out.println("URL: " + URL);
            System.out.println("Auto-commit: " + connection.getAutoCommit());
        } catch (SQLException e) {
            System.err.println("Connection status: FAILED");
            System.err.println("Reason: " + e.getMessage());
        }
    }
}
