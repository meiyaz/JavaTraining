package com.training.database;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;

public class CallableStatementDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC CallableStatement Demo ===");

        try (Connection connection = openConnection()) {
            createProcedure(connection);
            callProcedure(connection, 4500);
        } catch (SQLException e) {
            System.err.println("CallableStatement demo failed: " + e.getMessage());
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

    private static void createProcedure(Connection connection) throws SQLException {
        String dropProcedureSql = "DROP PROCEDURE IF EXISTS classify_salary";
        String createProcedureSql = """
                CREATE PROCEDURE classify_salary(IN employee_salary DECIMAL(10,2), OUT salary_band VARCHAR(20))
                BEGIN
                    IF employee_salary >= 5000 THEN
                        SET salary_band = 'HIGH';
                    ELSEIF employee_salary >= 3000 THEN
                        SET salary_band = 'MEDIUM';
                    ELSE
                        SET salary_band = 'LOW';
                    END IF;
                END
                """;

        connection.createStatement().execute(dropProcedureSql);
        connection.createStatement().execute(createProcedureSql);
        System.out.println("Procedure ready: classify_salary");
    }

    private static void callProcedure(Connection connection, double salary) throws SQLException {
        String sql = "{call classify_salary(?, ?)}";

        try (CallableStatement callableStatement = connection.prepareCall(sql)) {
            callableStatement.setDouble(1, salary);
            callableStatement.registerOutParameter(2, Types.VARCHAR);
            callableStatement.execute();

            System.out.println("Salary: " + salary);
            System.out.println("Band: " + callableStatement.getString(2));
        }
    }
}
