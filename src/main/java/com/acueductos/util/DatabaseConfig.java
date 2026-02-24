package com.acueductos.util;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class DatabaseConfig {
    private static String URL;
    private static String USER;
    private static String PASSWORD;

    static {
        Properties props = new Properties();
        try (FileInputStream fis = new FileInputStream(".env")) {
            props.load(fis);
            URL = props.getProperty("DB_URL");
            USER = props.getProperty("DB_USER");
            PASSWORD = props.getProperty("DB_PASSWORD");
        } catch (IOException e) {
            throw new RuntimeException("Failed to load .env file", e);
        }

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("PostgreSQL driver not found", e);
        }

        // Create database if it doesn't exist, then initialize schema
        createDatabaseIfNotExists();
        initializeDatabase();
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    private static void createDatabaseIfNotExists() {
        try {
            // Connect to postgres database to create the target database
            String postgresUrl = URL.replace("/hidraulica_db", "/postgres");
            try (Connection conn = DriverManager.getConnection(postgresUrl, USER, PASSWORD);
                 Statement stmt = conn.createStatement()) {

                // Check if database exists
                ResultSet rs = stmt.executeQuery("SELECT 1 FROM pg_database WHERE datname = 'hidraulica_db'");
                if (!rs.next()) {
                    System.out.println("Database 'hidraulica_db' does not exist. Creating it...");
                    stmt.executeUpdate("CREATE DATABASE hidraulica_db");
                    System.out.println("Database 'hidraulica_db' created successfully.");
                } else {
                    System.out.println("Database 'hidraulica_db' already exists.");
                }
            }
        } catch (SQLException e) {
            System.err.println("Error creating database: " + e.getMessage());
            // If we can't create the database, continue anyway - it might already exist or user doesn't have permissions
        }
    }

    private static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            // Check if tables exist
            ResultSet rs = stmt.executeQuery("SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'");
            boolean tablesExist = false;
            while (rs.next()) {
                String tableName = rs.getString("table_name");
                if ("depositos".equals(tableName) || "bombas".equals(tableName) || "turbinas".equals(tableName) || "solicitudes_mantenimiento".equals(tableName)) {
                    tablesExist = true;
                    break;
                }
            }

            if (!tablesExist) {
                System.out.println("Tables do not exist. Creating database schema...");
                executeSchemaScript(conn);
                System.out.println("Database schema created successfully.");
            } else {
                System.out.println("Database tables already exist.");
            }

        } catch (SQLException e) {
            System.err.println("Error initializing database: " + e.getMessage());
        }
    }

    private static void executeSchemaScript(Connection conn) throws SQLException {
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(DatabaseConfig.class.getClassLoader().getResourceAsStream("schema.sql")));
             Statement stmt = conn.createStatement()) {

            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                sql.append(line).append("\n");
            }

            // Split by semicolon and execute each statement
            String[] statements = sql.toString().split(";");
            for (String statement : statements) {
                if (!statement.trim().isEmpty()) {
                    stmt.execute(statement.trim());
                }
            }

        } catch (IOException e) {
            throw new SQLException("Failed to read schema.sql", e);
        }
    }
}
