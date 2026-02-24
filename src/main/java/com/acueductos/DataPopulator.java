package com.acueductos;

import com.acueductos.util.DatabaseConfig;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;

/**
 * DataPopulator class to populate the database with sample data
 */
public class DataPopulator {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Database Data Populator");
        System.out.println("========================================\n");

        try {
            System.out.println("Initializing database connection...");
            Connection conn = DatabaseConfig.getConnection();
            System.out.println("✓ Database connection successful!\n");

            System.out.println("Creating database tables...");
            executeSqlFile(conn, "schema.sql");
            System.out.println("✓ Tables created successfully!\n");

            System.out.println("Populating database with sample data...");
            executeSqlFile(conn, "data.sql");
            System.out.println("✓ Sample data inserted successfully!\n");

            displaySummary(conn);

            conn.close();
            System.out.println("\n========================================");
            System.out.println("Database population completed successfully!");
            System.out.println("========================================");

        } catch (Exception e) {
            System.err.println("\n✗ Error during database population: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private static void executeSqlFile(Connection conn, String filename) throws Exception {
        InputStream is = DataPopulator.class.getClassLoader().getResourceAsStream(filename);
        if (is == null) {
            throw new Exception("File not found in resources: " + filename);
        }

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(is));
             Statement stmt = conn.createStatement()) {

            StringBuilder sql = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("--")) {
                    continue;
                }
                sql.append(line).append(" ");
            }

            String[] statements = sql.toString().split(";");
            for (String statement : statements) {
                String trimmed = statement.trim();
                if (!trimmed.isEmpty()) {
                    try {
                        stmt.execute(trimmed);
                    } catch (Exception e) {
                        if (!e.getMessage().contains("duplicate key")) {
                            if (!trimmed.toUpperCase().startsWith("SELECT")) {
                                System.err.println("Warning executing [" + trimmed + "]: " + e.getMessage());
                            }
                        }
                    }
                }
            }
        }
    }

    private static void displaySummary(Connection conn) throws Exception {
        System.out.println("----------------------------------------");
        System.out.println("Data Summary:");
        System.out.println("----------------------------------------");

        String[] tables = {"depositos", "bombas", "turbinas", "solicitudes_mantenimiento"};

        try (Statement stmt = conn.createStatement()) {
            for (String table : tables) {
                try {
                    String sql = "SELECT COUNT(*) as count FROM " + table;
                    ResultSet rs = stmt.executeQuery(sql);
                    if (rs.next()) {
                        int count = rs.getInt("count");
                        System.out.println("  " + table + ": " + count + " records");
                    }
                } catch (Exception e) {
                    System.out.println("  " + table + ": Could not query");
                }
            }
        }

        System.out.println("\n----------------------------------------");
        System.out.println("Sample Data Preview:");
        System.out.println("----------------------------------------");

        displayTableData(conn, "depositos", "codigo_serie, capacidad, estado, tipo_deposito");
        displayTableData(conn, "bombas", "codigo_serie, estado, tipo_funcionamiento, potencia_hp");
        displayTableData(conn, "turbinas", "codigo_serie, estado, eficiencia");
        displayTableData(conn, "solicitudes_mantenimiento", "tipo, componente, codigo_serie");
    }

    private static void displayTableData(Connection conn, String table, String columns) throws Exception {
        System.out.println("\n" + table + ":");
        String sql = "SELECT " + columns + " FROM " + table + " LIMIT 5";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            int columnCount = rs.getMetaData().getColumnCount();

            StringBuilder header = new StringBuilder("  ");
            for (int i = 1; i <= columnCount; i++) {
                header.append(String.format("%-25s", rs.getMetaData().getColumnName(i)));
            }
            System.out.println(header.toString());

            // REEMPLAZO DE .repeat() para compatibilidad con Java 8
            System.out.println("  " + String.format("%0" + (header.length() - 2) + "d", 0).replace('0', '-'));

            while (rs.next()) {
                StringBuilder row = new StringBuilder("  ");
                for (int i = 1; i <= columnCount; i++) {
                    String val = rs.getString(i);
                    row.append(String.format("%-25s", val != null ? val : "NULL"));
                }
                System.out.println(row.toString());
            }
        } catch (Exception e) {
            System.err.println("  Error displaying data: " + e.getMessage());
        }
    }
}