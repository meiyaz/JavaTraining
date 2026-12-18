package com.training.database.pluggable;

public record SqlDbConfig(
        String label,
        String driver,
        String url,
        String username,
        String password
) {

    public static SqlDbConfig mysql() {
        return new SqlDbConfig(
                "MySQL",
                "com.mysql.cj.jdbc.Driver",
                "jdbc:mysql://localhost:3306/training_db",
                "root",
                "password"
        );
    }

    public static SqlDbConfig postgresql() {
        return new SqlDbConfig(
                "PostgreSQL",
                "org.postgresql.Driver",
                "jdbc:postgresql://localhost:5432/training_db",
                "postgres",
                "password"
        );
    }
}
