package com.acueductos.dao;

import com.acueductos.model.Bomba;
import com.acueductos.model.Estado;
import com.acueductos.model.TipoFuncionamiento;
import com.acueductos.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BombaDaoImpl implements BombaDao {

    @Override
    public void create(Bomba bomba) {
        String sql = "INSERT INTO bombas (codigo_serie, estado, tipo_funcionamiento, potencia_hp) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, bomba.getCodigoSerie());
            stmt.setString(2, bomba.getEstado().name());
            stmt.setString(3, bomba.getTipoFuncionamiento().name());
            stmt.setDouble(4, bomba.getPotenciaHP());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                bomba.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Bomba read(int id) {
        String sql = "SELECT * FROM bombas WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToBomba(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void update(Bomba bomba) {
        String sql = "UPDATE bombas SET codigo_serie = ?, estado = ?, tipo_funcionamiento = ?, potencia_hp = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, bomba.getCodigoSerie());
            stmt.setString(2, bomba.getEstado().name());
            stmt.setString(3, bomba.getTipoFuncionamiento().name());
            stmt.setDouble(4, bomba.getPotenciaHP());
            stmt.setInt(5, bomba.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM bombas WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Bomba> findAll() {
        List<Bomba> bombas = new ArrayList<>();
        String sql = "SELECT * FROM bombas";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                bombas.add(mapToBomba(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return bombas;
    }

    private Bomba mapToBomba(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        String codigoSerie = rs.getString("codigo_serie");
        Estado estado = Estado.fromString(rs.getString("estado"));
        TipoFuncionamiento tipoFuncionamiento = TipoFuncionamiento.fromString(rs.getString("tipo_funcionamiento"));
        double potenciaHP = rs.getDouble("potencia_hp");
        Bomba bomba = new Bomba(codigoSerie, estado, tipoFuncionamiento, potenciaHP);
        bomba.setId(id);
        return bomba;
    }
}
