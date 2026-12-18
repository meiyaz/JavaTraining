package com.training.database.pooling;

import com.mchange.v2.c3p0.ComboPooledDataSource;

import java.sql.Connection;

public class C3p0PoolingDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== C3P0 Pooling Demo ===");

        ComboPooledDataSource dataSource = new ComboPooledDataSource();

        try {
            dataSource.setDriverClass(DRIVER);
            dataSource.setJdbcUrl(URL);
            dataSource.setUser(USERNAME);
            dataSource.setPassword(PASSWORD);
            dataSource.setMinPoolSize(1);
            dataSource.setMaxPoolSize(5);
            dataSource.setAcquireIncrement(1);

            try (Connection connection1 = dataSource.getConnection();
                 Connection connection2 = dataSource.getConnection()) {
                System.out.println("Borrowed connection 1: " + (connection1 != null));
                System.out.println("Borrowed connection 2: " + (connection2 != null));
                System.out.println("Busy connections: " + dataSource.getNumBusyConnectionsDefaultUser());
                System.out.println("Idle connections: " + dataSource.getNumIdleConnectionsDefaultUser());
            }
        } catch (Exception e) {
            System.err.println("C3P0 demo failed: " + e.getMessage());
        } finally {
            dataSource.close();
        }
    }
}
