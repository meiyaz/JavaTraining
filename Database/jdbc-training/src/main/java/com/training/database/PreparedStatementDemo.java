package com.training.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PreparedStatementDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC PreparedStatement Demo ===");

        // Use PreparedStatement for parameter binding instead of string-built SQL.
        try (Connection connection = openConnection()) {
            createTable(connection);
            insertStudent(connection, 1, "Alice", "alice@example.com");
            insertStudent(connection, 2, "Bob", "bob@example.com");
            findStudentById(connection, 1);
            listAllStudents(connection);
        } catch (SQLException e) {
            System.err.println("PreparedStatement demo failed: " + e.getMessage());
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
                CREATE TABLE IF NOT EXISTS jdbc_students (
                    id INT PRIMARY KEY,
                    name VARCHAR(50),
                    email VARCHAR(100)
                )
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
            System.out.println("Table ready: jdbc_students");
        }
    }

    private static void insertStudent(Connection connection, int id, String name, String email) throws SQLException {
        String sql = "INSERT INTO jdbc_students (id, name, email) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE name = VALUES(name), email = VALUES(email)";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            // Bind values in order to keep SQL safe and readable.
            statement.setInt(1, id);
            statement.setString(2, name);
            statement.setString(3, email);

            int rowsAffected = statement.executeUpdate();
            System.out.println("Saved student: " + name + " | rows affected: " + rowsAffected);
        }
    }

    private static void findStudentById(Connection connection, int id) throws SQLException {
        String sql = "SELECT id, name, email FROM jdbc_students WHERE id = ?";

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.setInt(1, id);

            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    System.out.println("Find by id:");
                    System.out.println("id=" + resultSet.getInt("id"));
                    System.out.println("name=" + resultSet.getString("name"));
                    System.out.println("email=" + resultSet.getString("email"));
                } else {
                    System.out.println("No student found for id: " + id);
                }
            }
        }
    }

    private static void listAllStudents(Connection connection) throws SQLException {
        String sql = "SELECT id, name, email FROM jdbc_students ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\nAll students:");
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("id") + " | "
                        + resultSet.getString("name") + " | "
                        + resultSet.getString("email"));
            }
        }
    }
}
