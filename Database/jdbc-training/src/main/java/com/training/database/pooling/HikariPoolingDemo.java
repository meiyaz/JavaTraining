package com.training.database.pooling;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class HikariPoolingDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== HikariCP Pooling Demo ===");

        HikariConfig config = new HikariConfig();
        config.setDriverClassName(DRIVER);
        config.setJdbcUrl(URL);
        config.setUsername(USERNAME);
        config.setPassword(PASSWORD);
        config.setMaximumPoolSize(5);
        config.setMinimumIdle(1);
        config.setConnectionTimeout(30000);
        config.setIdleTimeout(600000);
        config.setMaxLifetime(1800000);

        try (HikariDataSource dataSource = new HikariDataSource(config)) {
            try (Connection connection1 = dataSource.getConnection();
                 Connection connection2 = dataSource.getConnection()) {
                System.out.println("Borrowed connection 1: " + (connection1 != null));
                System.out.println("Borrowed connection 2: " + (connection2 != null));
                System.out.println("Active connections: " + dataSource.getHikariPoolMXBean().getActiveConnections());
                System.out.println("Idle connections: " + dataSource.getHikariPoolMXBean().getIdleConnections());
            }

            System.out.println("Connections returned to HikariCP pool");
            System.out.println("Active connections: " + dataSource.getHikariPoolMXBean().getActiveConnections());
            System.out.println("Idle connections: " + dataSource.getHikariPoolMXBean().getIdleConnections());
        } catch (SQLException e) {
            System.err.println("HikariCP demo failed: " + e.getMessage());
        }
    }
}
