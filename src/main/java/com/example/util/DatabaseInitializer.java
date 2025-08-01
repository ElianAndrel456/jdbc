package com.example.util;

import com.example.config.DatabaseConfig;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseInitializer {
    
    private static final String CREATE_USERS_TABLE = """
        CREATE TABLE IF NOT EXISTS users (
            id BIGINT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(100) NOT NULL,
            email VARCHAR(255) NOT NULL UNIQUE,
            password VARCHAR(255) NOT NULL,
            created_at TIMESTAMP NOT NULL,
            updated_at TIMESTAMP NOT NULL
        )
        """;
    
    private static final String CREATE_PRODUCTS_TABLE = """
        CREATE TABLE IF NOT EXISTS products (
            id BIGINT AUTO_INCREMENT PRIMARY KEY,
            name VARCHAR(255) NOT NULL,
            description TEXT,
            price DECIMAL(10, 2) NOT NULL,
            stock INTEGER NOT NULL DEFAULT 0,
            category VARCHAR(100),
            created_at TIMESTAMP NOT NULL,
            updated_at TIMESTAMP NOT NULL
        )
        """;
    
    public static void initializeDatabase() {
        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement()) {
            
            System.out.println("Initializing database...");
            
            // Create users table
            statement.execute(CREATE_USERS_TABLE);
            System.out.println("Users table created/verified");
            
            // Create products table
            statement.execute(CREATE_PRODUCTS_TABLE);
            System.out.println("Products table created/verified");
            
            System.out.println("Database initialization completed successfully!");
            
        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
            throw new RuntimeException("Failed to initialize database", e);
        }
    }
    
    public static void dropTables() {
        try (Connection connection = DatabaseConfig.getConnection();
             Statement statement = connection.createStatement()) {
            
            System.out.println("Dropping tables...");
            
            statement.execute("DROP TABLE IF EXISTS products");
            statement.execute("DROP TABLE IF EXISTS users");
            
            System.out.println("Tables dropped successfully!");
            
        } catch (SQLException e) {
            System.err.println("Error dropping tables: " + e.getMessage());
            throw new RuntimeException("Failed to drop tables", e);
        }
    }
}
