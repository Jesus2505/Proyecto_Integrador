package com.acueductos;

import com.acueductos.util.DatabaseConfig;
import java.sql.*;

public class CheckIds {
    public static void main(String[] args) {
        System.out.println("Checking actual IDs in the database...");
        
        try (Connection conn = DatabaseConfig.getConnection()) {
            // Check depositos
            System.out.println("\n=== depositos ===");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, codigo_serie FROM depositos ORDER BY id")) {
                while (rs.next()) {
                    System.out.println("id=" + rs.getInt("id") + ", codigo_serie=" + rs.getString("codigo_serie"));
                }
            }
            
            // Check bombas
            System.out.println("\n=== bombas ===");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, codigo_serie FROM bombas ORDER BY id")) {
                while (rs.next()) {
                    System.out.println("id=" + rs.getInt("id") + ", codigo_serie=" + rs.getString("codigo_serie"));
                }
            }
            
            // Check turbinas
            System.out.println("\n=== turbinas ===");
            try (Statement stmt = conn.createStatement();
                 ResultSet rs = stmt.executeQuery("SELECT id, codigo_serie FROM turbinas ORDER BY id")) {
                while (rs.next()) {
                    System.out.println("id=" + rs.getInt("id") + ", codigo_serie=" + rs.getString("codigo_serie"));
                }
            }
            
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
