package com.training.database.pluggable;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;
import java.util.List;

public class PluggableJdbcDemo {

    public static void main(String[] args) {
        List<SqlDbConfig> configs = List.of(
                SqlDbConfig.mysql(),
                SqlDbConfig.postgresql()
        );

        for (SqlDbConfig config : configs) {
            testConnection(config);
            System.out.println();
        }
    }

    private static void testConnection(SqlDbConfig config) {
        System.out.println("=== " + config.label() + " Pluggable JDBC Demo ===");
        System.out.println("URL: " + config.url());

        try (Connection connection = ConnectionManager.openConnection(config)) {
            DatabaseMetaData metaData = connection.getMetaData();
            System.out.println("Connection status: SUCCESS");
            System.out.println("Driver: " + metaData.getDriverName());
            System.out.println("Database: " + metaData.getDatabaseProductName());
            System.out.println("Auto-commit: " + connection.getAutoCommit());
        } catch (SQLException e) {
            System.err.println("Connection status: FAILED");
            System.err.println("Reason: " + e.getMessage());
        }
    }
}
