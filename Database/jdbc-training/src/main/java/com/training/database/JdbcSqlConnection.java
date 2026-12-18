package com.training.database;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcSqlConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC SQL Connection ===");
        System.out.println("URL: " + URL);

        try (Connection connection = openConnection()) {
            printConnectionDetails(connection);
        } catch (SQLException e) {
            System.err.println("Connection status: FAILED");
            System.err.println("Reason: " + e.getMessage());
        }
    }

    private static Connection openConnection() throws SQLException {
        try {
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found: " + DRIVER, e);
        }
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    private static void printConnectionDetails(Connection connection) throws SQLException {
        DatabaseMetaData metaData = connection.getMetaData();

        System.out.println("Connection status: SUCCESS");
        System.out.println("Driver: " + metaData.getDriverName());
        System.out.println("Driver version: " + metaData.getDriverVersion());
        System.out.println("Database: " + metaData.getDatabaseProductName());
        System.out.println("Database version: " + metaData.getDatabaseProductVersion());
        System.out.println("Auto-commit: " + connection.getAutoCommit());
    }
}
