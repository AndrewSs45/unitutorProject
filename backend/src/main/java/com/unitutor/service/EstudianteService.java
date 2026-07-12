package com.unitutor.service;

import com.unitutor.model.Estudiante;
import com.unitutor.config.DatabaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class EstudianteService {
    private static final Logger log = LoggerFactory.getLogger(EstudianteService.class);

    public List<Estudiante> findAll() {
        List<Estudiante> estudiantes = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT id, nombre, email, telefono FROM estudiantes");

            while (rs.next()) {
                Estudiante est = new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email"),
                    rs.getString("telefono")
                );
                estudiantes.add(est);
            }
        } catch (Exception e) {
            log.error("Error fetching estudiantes: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(stmt);
            DatabaseService.closeConnection(conn);
        }

        return estudiantes;
    }

    public Estudiante findById(int id) {
        if (id <= 0) return null;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, nombre, email, telefono FROM estudiantes WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Estudiante(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email"),
                    rs.getString("telefono")
                );
            }
        } catch (Exception e) {
            log.error("Error fetching estudiante: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return null;
    }

    public void save(Estudiante est) {
        if (est == null) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "INSERT INTO estudiantes (nombre, email, telefono) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, est.getNombre());
            pstmt.setString(2, est.getEmail());
            pstmt.setString(3, est.getTelefono());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error saving estudiante: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void update(Estudiante est) {
        if (est == null || est.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "UPDATE estudiantes SET nombre=?, email=?, telefono=? WHERE id=?";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, est.getNombre());
            pstmt.setString(2, est.getEmail());
            pstmt.setString(3, est.getTelefono());
            pstmt.setInt(4, est.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error updating estudiante: {}", e.getMessage());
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
            String query = "DELETE FROM estudiantes WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error deleting estudiante: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }
}
