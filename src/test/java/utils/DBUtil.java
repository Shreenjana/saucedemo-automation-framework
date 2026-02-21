package utils;

import java.sql.*;

public class DBUtil {

    private Connection connection;

    public void connect() {
        try {
            connection = DriverManager.getConnection(
                    ConfigReader.get("db.url"),
                    ConfigReader.get("db.user"),
                    ConfigReader.get("db.password")
            );
        } catch (SQLException e) {
            throw new RuntimeException("DB Connection Failed: " + e.getMessage());
        }
    }

    public ResultSet executeQuery(String query) {
        try {
            Statement stmt = connection.createStatement();
            return stmt.executeQuery(query);
        } catch (SQLException e) {
            throw new RuntimeException("Query execution failed: " + e.getMessage());
        }
    }

    public int executeUpdate(String query) {
        try {
            Statement stmt = connection.createStatement();
            return stmt.executeUpdate(query);
        } catch (SQLException e) {
            throw new RuntimeException("Update execution failed: " + e.getMessage());
        }
    }

    public void close() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to close DB connection");
        }
    }
}