package com.acueductos.dao;

import com.acueductos.model.*;
import com.acueductos.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DepositoDaoImpl implements DepositoDao {

    @Override
    public void create(Deposito deposito) {
        String sql = "INSERT INTO depositos (codigo_serie, capacidad, estado, tipo_abasto, tipo_deposito, material, forma, numero_compartimentos) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, deposito.getCodigoSerie());
            stmt.setDouble(2, deposito.getCapacidad());
            stmt.setString(3, deposito.getEstado().name());
            stmt.setString(4, deposito.getTipoAbasto().name());
            if (deposito instanceof Tanque) {
                stmt.setString(5, "TANQUE");
                stmt.setString(6, ((Tanque) deposito).getMaterial());
                stmt.setString(7, null);
                stmt.setInt(8, 0);
            } else if (deposito instanceof CisternasS) {
                stmt.setString(5, "CISTERNAS_S");
                stmt.setString(6, null);
                stmt.setString(7, ((CisternasS) deposito).getForma());
                stmt.setInt(8, 0);
            } else if (deposito instanceof CisternasC) {
                stmt.setString(5, "CISTERNAS_C");
                stmt.setString(6, null);
                stmt.setString(7, null);
                stmt.setInt(8, ((CisternasC) deposito).getNumeroCompartimentos());
            }
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                deposito.setId(rs.getInt(1));
            }
        } catch (Exception e) {
            System.err.println("Database not available, returning empty list for depositos: " + e.getMessage());
            // Return empty list to allow app to run without DB
        }
    }

    @Override
    public Deposito read(int id) {
        String sql = "SELECT * FROM depositos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToDeposito(rs);
            }
        } catch (Exception e) {
            System.err.println("Database not available, returning empty list for depositos: " + e.getMessage());
        }
        return null;
    }

    @Override
    public void update(Deposito deposito) {
        String sql = "UPDATE depositos SET codigo_serie = ?, capacidad = ?, estado = ?, tipo_abasto = ?, material = ?, forma = ?, numero_compartimentos = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, deposito.getCodigoSerie());
            stmt.setDouble(2, deposito.getCapacidad());
            stmt.setString(3, deposito.getEstado().name());
            stmt.setString(4, deposito.getTipoAbasto().name());
            if (deposito instanceof Tanque) {
                stmt.setString(5, ((Tanque) deposito).getMaterial());
                stmt.setString(6, null);
                stmt.setInt(7, 0);
            } else if (deposito instanceof CisternasS) {
                stmt.setString(5, null);
                stmt.setString(6, ((CisternasS) deposito).getForma());
                stmt.setInt(7, 0);
            } else if (deposito instanceof CisternasC) {
                stmt.setString(5, null);
                stmt.setString(6, null);
                stmt.setInt(7, ((CisternasC) deposito).getNumeroCompartimentos());
            }
            stmt.setInt(8, deposito.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM depositos WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Deposito> findAll() {
        List<Deposito> depositos = new ArrayList<>();
        String sql = "SELECT * FROM depositos";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                depositos.add(mapToDeposito(rs));
            }
        } catch (Exception e) {
            System.err.println("Database not available, returning empty list for depositos: " + e.getMessage());
            // Return empty list to allow app to run without DB
        }
        return depositos;
    }

    private Deposito mapToDeposito(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String codigoSerie = rs.getString("codigo_serie");
        double capacidad = rs.getDouble("capacidad");
        Estado estado = Estado.fromString(rs.getString("estado"));
        TipoAbasto tipoAbasto = TipoAbasto.valueOf(rs.getString("tipo_abasto"));
        String tipoDeposito = rs.getString("tipo_deposito");
        if ("TANQUE".equals(tipoDeposito)) {
            String material = rs.getString("material");
            Tanque tanque = new Tanque(codigoSerie, capacidad, estado, tipoAbasto, material);
            tanque.setId(id);
            return tanque;
        } else if ("CISTERNAS_S".equals(tipoDeposito)) {
            String forma = rs.getString("forma");
            CisternasS cisternasS = new CisternasS(codigoSerie, capacidad, estado, tipoAbasto, forma);
            cisternasS.setId(id);
            return cisternasS;
        } else if ("CISTERNAS_C".equals(tipoDeposito)) {
            int numeroCompartimentos = rs.getInt("numero_compartimentos");
            String forma = rs.getString("forma");
            CisternasC cisternasC = new CisternasC(codigoSerie, capacidad, estado, tipoAbasto, forma, numeroCompartimentos);
            cisternasC.setId(id);
            return cisternasC;
        }
        return null;
    }
}
