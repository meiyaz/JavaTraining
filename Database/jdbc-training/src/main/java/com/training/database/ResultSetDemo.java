package com.training.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ResultSetDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC ResultSet Demo ===");

        try (Connection connection = openConnection()) {
            createTable(connection);
            seedData(connection);
            readRows(connection);
        } catch (SQLException e) {
            System.err.println("ResultSet demo failed: " + e.getMessage());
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
                CREATE TABLE IF NOT EXISTS resultset_students (
                    id INT PRIMARY KEY,
                    name VARCHAR(50),
                    email VARCHAR(100)
                )
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
        }
    }

    private static void seedData(Connection connection) throws SQLException {
        try (PreparedStatement deleteStatement =
                     connection.prepareStatement("DELETE FROM resultset_students");
             PreparedStatement insertStatement =
                     connection.prepareStatement("INSERT INTO resultset_students VALUES (?, ?, ?)")) {

            deleteStatement.executeUpdate();

            insertStatement.setInt(1, 1);
            insertStatement.setString(2, "Alice");
            insertStatement.setString(3, "alice@example.com");
            insertStatement.executeUpdate();

            insertStatement.setInt(1, 2);
            insertStatement.setString(2, "Bob");
            insertStatement.setString(3, "bob@example.com");
            insertStatement.executeUpdate();
        }
    }

    private static void readRows(Connection connection) throws SQLException {
        String sql = "SELECT id, name, email FROM resultset_students ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            while (resultSet.next()) {
                int idByIndex = resultSet.getInt(1);
                String nameByLabel = resultSet.getString("name");
                String emailByLabel = resultSet.getString("email");

                System.out.println(idByIndex + " | " + nameByLabel + " | " + emailByLabel);
            }
        }
    }
}
