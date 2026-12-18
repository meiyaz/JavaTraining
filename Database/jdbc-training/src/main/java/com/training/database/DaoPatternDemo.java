package com.training.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DaoPatternDemo {

    private static final String URL = "jdbc:mysql://localhost:3306/training_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "password";
    private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

    public static void main(String[] args) {
        System.out.println("=== JDBC DAO Pattern Demo ===");

        try (Connection connection = openConnection()) {
            StudentDao studentDao = new StudentDao(connection);
            studentDao.createTable();
            studentDao.resetData();
            studentDao.save(new Student(1, "Alice", "alice@example.com"));
            studentDao.save(new Student(2, "Bob", "bob@example.com"));

            Student student = studentDao.findById(1);
            System.out.println("Find by id: " + student);

            List<Student> students = studentDao.findAll();
            System.out.println("All students:");
            for (Student item : students) {
                System.out.println(item);
            }
        } catch (SQLException e) {
            System.err.println("DAO pattern demo failed: " + e.getMessage());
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

    private static final class StudentDao {
        private final Connection connection;

        private StudentDao(Connection connection) {
            this.connection = connection;
        }

        private void createTable() throws SQLException {
            String sql = """
                    CREATE TABLE IF NOT EXISTS dao_students (
                        id INT PRIMARY KEY,
                        name VARCHAR(50),
                        email VARCHAR(100)
                    )
                    """;

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.executeUpdate();
            }
        }

        private void resetData() throws SQLException {
            try (PreparedStatement statement =
                         connection.prepareStatement("DELETE FROM dao_students")) {
                statement.executeUpdate();
            }
        }

        private void save(Student student) throws SQLException {
            String sql = "INSERT INTO dao_students (id, name, email) VALUES (?, ?, ?)";

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, student.id());
                statement.setString(2, student.name());
                statement.setString(3, student.email());
                statement.executeUpdate();
            }
        }

        private Student findById(int id) throws SQLException {
            String sql = "SELECT id, name, email FROM dao_students WHERE id = ?";

            try (PreparedStatement statement = connection.prepareStatement(sql)) {
                statement.setInt(1, id);

                try (ResultSet resultSet = statement.executeQuery()) {
                    if (resultSet.next()) {
                        return mapStudent(resultSet);
                    }
                    return null;
                }
            }
        }

        private List<Student> findAll() throws SQLException {
            String sql = "SELECT id, name, email FROM dao_students ORDER BY id";
            List<Student> students = new ArrayList<>();

            try (PreparedStatement statement = connection.prepareStatement(sql);
                 ResultSet resultSet = statement.executeQuery()) {

                while (resultSet.next()) {
                    students.add(mapStudent(resultSet));
                }
            }
            return students;
        }

        private Student mapStudent(ResultSet resultSet) throws SQLException {
            return new Student(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("email")
            );
        }
    }

    private record Student(int id, String name, String email) {
    }
}
