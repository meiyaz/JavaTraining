package com.training.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Statement Demo ===");

        try (Connection connection = openConnection()) {
            createTable(connection);
            insertData(connection);
            listData(connection);
        } catch (SQLException e) {
            System.err.println("Statement demo failed: " + e.getMessage());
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
                CREATE TABLE IF NOT EXISTS statement_students (
                    id INT PRIMARY KEY,
                    name VARCHAR(50)
                )
                """;

        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate(sql);
            System.out.println("Table ready: statement_students");
        }
    }

    private static void insertData(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement()) {
            statement.executeUpdate("DELETE FROM statement_students");
            statement.executeUpdate("INSERT INTO statement_students VALUES (1, 'Alice')");
            statement.executeUpdate("INSERT INTO statement_students VALUES (2, 'Bob')");
            System.out.println("Inserted 2 rows using Statement");
        }
    }

    private static void listData(Connection connection) throws SQLException {
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(
                     "SELECT id, name FROM statement_students ORDER BY id")) {

            while (resultSet.next()) {
                System.out.println(resultSet.getInt("id") + " | " + resultSet.getString("name"));
            }
        }
    }
}
