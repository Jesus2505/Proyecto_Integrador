package com.acueductos.dao;

import com.acueductos.model.Eficiencia;
import com.acueductos.model.Estado;
import com.acueductos.model.Turbina;
import com.acueductos.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TurbinaDaoImpl implements TurbinaDao {

    @Override
    public void create(Turbina turbina) {
        String sql = "INSERT INTO turbinas (codigo_serie, estado, eficiencia) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, turbina.getCodigoSerie());
            stmt.setString(2, turbina.getEstado().name());
            stmt.setString(3, turbina.getEficiencia().name());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                turbina.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Turbina read(int id) {
        String sql = "SELECT * FROM turbinas WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToTurbina(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void update(Turbina turbina) {
        String sql = "UPDATE turbinas SET codigo_serie = ?, estado = ?, eficiencia = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, turbina.getCodigoSerie());
            stmt.setString(2, turbina.getEstado().name());
            stmt.setString(3, turbina.getEficiencia().name());
            stmt.setInt(4, turbina.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM turbinas WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Turbina> findAll() {
        List<Turbina> turbinas = new ArrayList<>();
        String sql = "SELECT * FROM turbinas";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                turbinas.add(mapToTurbina(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return turbinas;
    }

    private Turbina mapToTurbina(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String codigoSerie = rs.getString("codigo_serie");
        Estado estado = Estado.fromString(rs.getString("estado"));
        Eficiencia eficiencia = Eficiencia.fromString(rs.getString("eficiencia"));
        Turbina turbina = new Turbina(codigoSerie, estado, eficiencia);
        turbina.setId(id);
        return turbina;
    }
}
