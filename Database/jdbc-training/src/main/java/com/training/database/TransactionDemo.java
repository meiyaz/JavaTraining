package com.training.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class TransactionDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC Transaction Demo ===");

        // One transaction should either complete the full transfer or roll it back.
        try (Connection connection = openConnection()) {
            createTable(connection);
            resetData(connection);
            showBalances(connection, "Before transfer");
            transferAmount(connection, 1, 2, 1000);
            showBalances(connection, "After successful transfer");
            transferAmount(connection, 1, 2, 10000);
            showBalances(connection, "After failed transfer");
        } catch (SQLException e) {
            System.err.println("Transaction demo failed: " + e.getMessage());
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
                CREATE TABLE IF NOT EXISTS accounts (
                    id INT PRIMARY KEY,
                    holder_name VARCHAR(50),
                    balance DECIMAL(10,2)
                )
                """;

        try (PreparedStatement statement = connection.prepareStatement(sql)) {
            statement.executeUpdate();
            System.out.println("Table ready: accounts");
        }
    }

    private static void resetData(Connection connection) throws SQLException {
        try (PreparedStatement deleteStatement = connection.prepareStatement("DELETE FROM accounts");
             PreparedStatement insertStatement = connection.prepareStatement(
                     "INSERT INTO accounts (id, holder_name, balance) VALUES (?, ?, ?)")) {

            deleteStatement.executeUpdate();

            insertStatement.setInt(1, 1);
            insertStatement.setString(2, "Alice");
            insertStatement.setBigDecimal(3, new java.math.BigDecimal("5000.00"));
            insertStatement.executeUpdate();

            insertStatement.setInt(1, 2);
            insertStatement.setString(2, "Bob");
            insertStatement.setBigDecimal(3, new java.math.BigDecimal("3000.00"));
            insertStatement.executeUpdate();
        }
    }

    private static void transferAmount(Connection connection, int fromId, int toId, double amount) throws SQLException {
        String debitSql = "UPDATE accounts SET balance = balance - ? WHERE id = ? AND balance >= ?";
        String creditSql = "UPDATE accounts SET balance = balance + ? WHERE id = ?";

        System.out.println("\nTrying transfer: " + amount + " from " + fromId + " to " + toId);
        connection.setAutoCommit(false);

        try (PreparedStatement debitStatement = connection.prepareStatement(debitSql);
             PreparedStatement creditStatement = connection.prepareStatement(creditSql)) {
            // Debit happens first; if it fails, the credit step must not be committed.
            debitStatement.setDouble(1, amount);
            debitStatement.setInt(2, fromId);
            debitStatement.setDouble(3, amount);

            int debitedRows = debitStatement.executeUpdate();
            if (debitedRows == 0) {
                throw new SQLException("Not enough balance in source account");
            }

            creditStatement.setDouble(1, amount);
            creditStatement.setInt(2, toId);
            creditStatement.executeUpdate();

            connection.commit();
            System.out.println("Transfer committed");
        } catch (SQLException e) {
            connection.rollback();
            System.out.println("Transfer rolled back: " + e.getMessage());
        } finally {
            connection.setAutoCommit(true);
        }
    }

    private static void showBalances(Connection connection, String label) throws SQLException {
        String sql = "SELECT id, holder_name, balance FROM accounts ORDER BY id";

        try (PreparedStatement statement = connection.prepareStatement(sql);
             ResultSet resultSet = statement.executeQuery()) {

            System.out.println("\n" + label + ":");
            while (resultSet.next()) {
                System.out.println(resultSet.getInt("id") + " | "
                        + resultSet.getString("holder_name") + " | "
                        + resultSet.getBigDecimal("balance"));
            }
        }
    }
}
