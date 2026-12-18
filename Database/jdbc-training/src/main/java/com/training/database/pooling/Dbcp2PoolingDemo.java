package com.training.database.pooling;

import org.apache.commons.dbcp2.BasicDataSource;

import java.sql.Connection;
import java.sql.SQLException;

public class Dbcp2PoolingDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== Apache DBCP2 Pooling Demo ===");

        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName(DRIVER);
        dataSource.setUrl(URL);
        dataSource.setUsername(USERNAME);
        dataSource.setPassword(PASSWORD);
        dataSource.setMinIdle(1);
        dataSource.setMaxIdle(3);
        dataSource.setMaxTotal(5);

        try {
            try (Connection connection1 = dataSource.getConnection();
                 Connection connection2 = dataSource.getConnection()) {
                System.out.println("Borrowed connection 1: " + (connection1 != null));
                System.out.println("Borrowed connection 2: " + (connection2 != null));
                System.out.println("Active connections: " + dataSource.getNumActive());
                System.out.println("Idle connections: " + dataSource.getNumIdle());
            }
        } catch (SQLException e) {
            System.err.println("DBCP2 demo failed: " + e.getMessage());
        } finally {
            try {
                dataSource.close();
            } catch (SQLException e) {
                System.err.println("DBCP2 pool close failed: " + e.getMessage());
            }
        }
    }
}
