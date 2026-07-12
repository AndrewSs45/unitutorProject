package com.unitutor.service;

import com.unitutor.model.Materia;
import com.unitutor.config.DatabaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MateriaService {
    private static final Logger log = LoggerFactory.getLogger(MateriaService.class);

    public List<Materia> findAll() {
        List<Materia> materias = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT id, nombre, descripcion FROM materias");

            while (rs.next()) {
                Materia mat = new Materia(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion")
                );
                materias.add(mat);
            }
        } catch (Exception e) {
            log.error("Error fetching materias: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(stmt);
            DatabaseService.closeConnection(conn);
        }

        return materias;
    }

    public Materia findById(int id) {
        if (id <= 0) return null;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, nombre, descripcion FROM materias WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Materia(
                    rs.getInt("id"),
                    rs.getString("nombre"),
                    rs.getString("descripcion")
                );
            }
        } catch (Exception e) {
            log.error("Error fetching materia: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return null;
    }

    public void save(Materia mat) {
        if (mat == null) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "INSERT INTO materias (nombre, descripcion) VALUES (?, ?)";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, mat.getNombre());
            pstmt.setString(2, mat.getDescripcion());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error saving materia: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void update(Materia mat) {
        if (mat == null || mat.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "UPDATE materias SET nombre=?, descripcion=? WHERE id=?";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, mat.getNombre());
            pstmt.setString(2, mat.getDescripcion());
            pstmt.setInt(3, mat.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error updating materia: {}", e.getMessage());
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
            String query = "DELETE FROM materias WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error deleting materia: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }
}
