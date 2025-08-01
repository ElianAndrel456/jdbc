package com.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConfig {
    // Database configuration constants
    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "3306";
    private static final String DB_PASSWORD = "password";
    private static final String DB_USERNAME = "sa";
    private static final String DB_URL = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE";
    private static final String DB_DRIVER = "org.h2.Driver";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName(DB_DRIVER);
            return DriverManager.getConnection(DB_URL, DB_USERNAME, DB_PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new SQLException("Database driver not found", e);
        }
    }

    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing database connection: " + e.getMessage());
            }
        }
    }

    public static String getProperty(String key) {
        // Since we're not using properties file anymore, return null
        return null;
    }

    // Getter methods for specific properties
    public static String getHost() {
        return DB_HOST;
    }

    public static String getPassword() {
        return DB_PASSWORD;
    }

    public static String getPort() {
        return DB_PORT;
    }

    public static String getUsername() {
        return DB_USERNAME;
    }

    public static String getUrl() {
        return DB_URL;
    }

    public static String getDriver() {
        return DB_DRIVER;
    }

}
