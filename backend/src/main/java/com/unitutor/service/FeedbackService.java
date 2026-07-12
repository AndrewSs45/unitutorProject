package com.unitutor.service;

import com.unitutor.model.FeedbackDetail;
import com.unitutor.config.DatabaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class FeedbackService {
    private static final Logger log = LoggerFactory.getLogger(FeedbackService.class);

    public List<FeedbackDetail> findAll() {
        List<FeedbackDetail> feedbacks = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT id, tutoria_id, puntaje, comentario FROM feedback");

            while (rs.next()) {
                FeedbackDetail fb = new FeedbackDetail(
                    rs.getInt("id"),
                    rs.getInt("tutoria_id"),
                    rs.getInt("puntaje"),
                    rs.getString("comentario")
                );
                feedbacks.add(fb);
            }
        } catch (Exception e) {
            log.error("Error fetching feedbacks: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(stmt);
            DatabaseService.closeConnection(conn);
        }

        return feedbacks;
    }

    public FeedbackDetail findById(int id) {
        if (id <= 0) return null;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, tutoria_id, puntaje, comentario FROM feedback WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new FeedbackDetail(
                    rs.getInt("id"),
                    rs.getInt("tutoria_id"),
                    rs.getInt("puntaje"),
                    rs.getString("comentario")
                );
            }
        } catch (Exception e) {
            log.error("Error fetching feedback: {}", e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return null;
    }

    public FeedbackDetail findDetailById(int id) {
        return findById(id);
    }

    public void create(int tutoriaId, int puntaje, String comentario) {
        if (tutoriaId <= 0 || puntaje < 1 || puntaje > 5) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "INSERT INTO feedback (tutoria_id, puntaje, comentario) VALUES (?, ?, ?)";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, tutoriaId);
            pstmt.setInt(2, puntaje);
            pstmt.setString(3, comentario);
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error creating feedback: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void update(FeedbackDetail fb) {
        if (fb == null || fb.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "UPDATE feedback SET puntaje=?, comentario=? WHERE id=?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, fb.getPuntaje());
            pstmt.setString(2, fb.getComentario());
            pstmt.setInt(3, fb.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error updating feedback: {}", e.getMessage());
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
            String query = "DELETE FROM feedback WHERE id = ?";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            log.error("Error deleting feedback: {}", e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public boolean validateTutoriaExists(int tutoriaId) {
        if (tutoriaId <= 0) return false;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id FROM tutorias WHERE id = ?");
            pstmt.setInt(1, tutoriaId);
            rs = pstmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            log.error("Error validating tutoria: {}", e.getMessage());
            return false;
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }
}
