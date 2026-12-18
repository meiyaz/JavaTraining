package com.training.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BatchProcessingDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Batch Processing Demo ===");

        try (Connection connection = openConnection()) {
            createTable(connection);
            insertBatch(connection);
            countRows(connection);
        } catch (SQLException e) {
            System.err.println("Batch processing demo failed: " + e.getMessage());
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

    private static void createTable(Connection connection) throws SQLException {
        String sql = """
                CREATE TABLE IF NOT EXISTS batch_students (
                    id INT PRIMARY KEY,
                    name VARCHAR(50)
                )
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void insertBatch(Connection connection) throws SQLException {
        try (PreparedStatement deleteStatement =
                     connection.prepareStatement("DELETE FROM batch_students");
             PreparedStatement batchStatement =
                     connection.prepareStatement("INSERT INTO batch_students VALUES (?, ?)")) {

            deleteStatement.executeUpdate();

            for (int i = 1; i <= 5; i++) {
                batchStatement.setInt(1, i);
                batchStatement.setString(2, "Student-" + i);
                batchStatement.addBatch();
            }

            int[] results = batchStatement.executeBatch();
            System.out.println("Batch executed: " + results.length + " rows");
        }
    }

    private static void countRows(Connection connection) throws SQLException {
        try (PreparedStatement statement =
                     connection.prepareStatement("SELECT COUNT(*) FROM batch_students");
             ResultSet resultSet = statement.executeQuery()) {

            if (resultSet.next()) {
                System.out.println("Rows in batch_students: " + resultSet.getInt(1));
            }
        }
    }
}
