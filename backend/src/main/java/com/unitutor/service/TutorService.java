package com.unitutor.service;

import com.unitutor.model.Tutor;
import com.unitutor.config.DatabaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TutorService {
    private static final Logger log = LoggerFactory.getLogger(TutorService.class);

    public List<Tutor> findAll() {
        List<Tutor> tutores = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT id, nombre, email, telefono, materia_id FROM tutores");

            while (rs.next()) {
                Tutor tutor = new Tutor(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email"),
                    rs.getString("telefono"),
                    rs.getInt("materia_id")
                );
                tutores.add(tutor);
            }
        } catch (Exception e) {
            log.error("Error fetching tutores: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(stmt);
            DatabaseService.closeConnection(conn);
        }

        return tutores;
    }

    public Tutor findById(int id) {
        if (id <= 0) return null;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, nombre, email, telefono, materia_id FROM tutores WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Tutor(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email"),
                    rs.getString("telefono"),
                    rs.getInt("materia_id")
                );
            }
        } catch (Exception e) {
            log.error("Error fetching tutor: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return null;
    }

    public List<Tutor> findByMateria(int materiaId) {
        if (materiaId <= 0) return new ArrayList<>();

        List<Tutor> tutores = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, nombre, email, telefono, materia_id FROM tutores WHERE materia_id = ?");
            pstmt.setInt(1, materiaId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Tutor tutor = new Tutor(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("email"),
                    rs.getString("telefono"),
                    rs.getInt("materia_id")
                );
                tutores.add(tutor);
            }
        } catch (Exception e) {
            log.error("Error fetching tutores by materia: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return tutores;
    }

    public void save(Tutor tutor) {
        if (tutor == null) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "INSERT INTO tutores (nombre, email, telefono, materia_id) VALUES (?, ?, ?, ?)";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, tutor.getNombre());
            pstmt.setString(2, tutor.getEmail());
            pstmt.setString(3, tutor.getTelefono());
            pstmt.setInt(4, tutor.getMateria_id());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error saving tutor: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void update(Tutor tutor) {
        if (tutor == null || tutor.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "UPDATE tutores SET nombre=?, email=?, telefono=?, materia_id=? WHERE id=?";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, tutor.getNombre());
            pstmt.setString(2, tutor.getEmail());
            pstmt.setString(3, tutor.getTelefono());
            pstmt.setInt(4, tutor.getMateria_id());
            pstmt.setInt(5, tutor.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error updating tutor: {}", e.getMessage());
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
            String query = "DELETE FROM tutores WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error deleting tutor: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }
}
