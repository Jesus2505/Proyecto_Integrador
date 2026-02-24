package com.acueductos;

import com.acueductos.util.DatabaseConfig;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class DatabaseTest {
    public static void main(String[] args) {
        System.out.println("Testing database connection...");

        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement()) {

            System.out.println("✓ Database connection successful!");

            // Test if tables exist
            ResultSet rs = stmt.executeQuery("SELECT table_name FROM information_schema.tables WHERE table_schema = 'public'");
            System.out.println("Existing tables:");
            boolean hasTables = false;
            while (rs.next()) {
                String tableName = rs.getString("table_name");
                System.out.println("  - " + tableName);
                hasTables = true;
            }

            if (!hasTables) {
                System.out.println("  No tables found.");
            }

            // Test a simple query
            rs = stmt.executeQuery("SELECT version()");
            if (rs.next()) {
                System.out.println("✓ PostgreSQL version: " + rs.getString(1));
            }

        } catch (Exception e) {
            System.err.println("✗ Database connection failed: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
