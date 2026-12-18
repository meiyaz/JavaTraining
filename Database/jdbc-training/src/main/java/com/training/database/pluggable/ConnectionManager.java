package com.training.database.pluggable;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class ConnectionManager {

    private ConnectionManager() {
    }

    public static Connection openConnection(SqlDbConfig config) throws SQLException {
        try {
            Class.forName(config.driver());
        } catch (ClassNotFoundException e) {
            throw new SQLException("JDBC driver not found: " + config.driver(), e);
        }

        return DriverManager.getConnection(
                config.url(),
                config.username(),
                config.password()
        );
    }
}
