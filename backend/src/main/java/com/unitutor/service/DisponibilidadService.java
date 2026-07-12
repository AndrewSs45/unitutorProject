package com.unitutor.service;

import com.unitutor.model.Disponibilidad;
import com.unitutor.config.DatabaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class DisponibilidadService {
    private static final Logger log = LoggerFactory.getLogger(DisponibilidadService.class);

    public List<Disponibilidad> findAll() {
        List<Disponibilidad> disponibilidades = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT id, tutor_id, dia_semana, hora_inicio, hora_fin FROM disponibilidad");

            while (rs.next()) {
                Disponibilidad disp = new Disponibilidad(
                    rs.getInt("id"),
                    rs.getInt("tutor_id"),
                    rs.getString("dia_semana"),
                    rs.getString("hora_inicio"),
                    rs.getString("hora_fin")
                );
                disponibilidades.add(disp);
            }
        } catch (Exception e) {
            log.error("Error fetching disponibilidades: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(stmt);
            DatabaseService.closeConnection(conn);
        }

        return disponibilidades;
    }

    public Disponibilidad findById(int id) {
        if (id <= 0) return null;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, tutor_id, dia_semana, hora_inicio, hora_fin FROM disponibilidad WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Disponibilidad(
                    rs.getInt("id"),
                    rs.getInt("tutor_id"),
                    rs.getString("dia_semana"),
                    rs.getString("hora_inicio"),
                    rs.getString("hora_fin")
                );
            }
        } catch (Exception e) {
            log.error("Error fetching disponibilidad: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return null;
    }

    public List<Disponibilidad> findByTutorId(int tutorId) {
        if (tutorId <= 0) return new ArrayList<>();

        List<Disponibilidad> disponibilidades = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, tutor_id, dia_semana, hora_inicio, hora_fin FROM disponibilidad WHERE tutor_id = ?");
            pstmt.setInt(1, tutorId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Disponibilidad disp = new Disponibilidad(
                    rs.getInt("id"),
                    rs.getInt("tutor_id"),
                    rs.getString("dia_semana"),
                    rs.getString("hora_inicio"),
                    rs.getString("hora_fin")
                );
                disponibilidades.add(disp);
            }
        } catch (Exception e) {
            log.error("Error fetching disponibilidades by tutor: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return disponibilidades;
    }

    public void save(Disponibilidad disp) {
        if (disp == null) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "INSERT INTO disponibilidad (tutor_id, dia_semana, hora_inicio, hora_fin) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, disp.getTutor_id());
            pstmt.setString(2, disp.getDia_semana());
            pstmt.setString(3, disp.getHora_inicio());
            pstmt.setString(4, disp.getHora_fin());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error saving disponibilidad: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void update(Disponibilidad disp) {
        if (disp == null || disp.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "UPDATE disponibilidad SET dia_semana=?, hora_inicio=?, hora_fin=? WHERE id=?";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, disp.getDia_semana());
            pstmt.setString(2, disp.getHora_inicio());
            pstmt.setString(3, disp.getHora_fin());
            pstmt.setInt(4, disp.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error updating disponibilidad: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void delete(int id) {
        if (id <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "DELETE FROM disponibilidad WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error deleting disponibilidad: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }
}
