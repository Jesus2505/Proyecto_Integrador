package com.acueductos.dao;

import com.acueductos.model.SolicitudMantenimiento;
import com.acueductos.model.TipoSolicitud;
import com.acueductos.util.DatabaseConfig;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SolicitudDaoImpl implements SolicitudDao {

    @Override
    public void create(SolicitudMantenimiento solicitud) {
        String sql = "INSERT INTO solicitudes_mantenimiento (tipo, componente, codigo_serie) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, solicitud.getTipo().name());
            stmt.setString(2, solicitud.getComponente());
            stmt.setString(3, solicitud.getCodigoSerie());
            stmt.executeUpdate();
            ResultSet rs = stmt.getGeneratedKeys();
            if (rs.next()) {
                solicitud.setId(rs.getInt(1));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public SolicitudMantenimiento read(int id) {
        String sql = "SELECT * FROM solicitudes_mantenimiento WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return mapToSolicitud(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    @Override
    public void update(SolicitudMantenimiento solicitud) {
        String sql = "UPDATE solicitudes_mantenimiento SET tipo = ?, componente = ?, codigo_serie = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, solicitud.getTipo().name());
            stmt.setString(2, solicitud.getComponente());
            stmt.setString(3, solicitud.getCodigoSerie());
            stmt.setInt(4, solicitud.getId());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM solicitudes_mantenimiento WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<SolicitudMantenimiento> findAll() {
        List<SolicitudMantenimiento> solicitudes = new ArrayList<>();
        String sql = "SELECT * FROM solicitudes_mantenimiento";
        try (Connection conn = DatabaseConfig.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                solicitudes.add(mapToSolicitud(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return solicitudes;
    }

    private SolicitudMantenimiento mapToSolicitud(ResultSet rs) throws SQLException {
        int id = rs.getInt("id");
        TipoSolicitud tipo = TipoSolicitud.valueOf(rs.getString("tipo"));
        String componente = rs.getString("componente");
        String codigoSerie = rs.getString("codigo_serie");
        SolicitudMantenimiento solicitud = new SolicitudMantenimiento(tipo, componente, codigoSerie);
        solicitud.setId(id);
        return solicitud;
    }
}
