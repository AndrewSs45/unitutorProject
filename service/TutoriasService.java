package service;

import model.Tutoring;
import config.DatabaseService;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class TutoriasService {

    public List<Tutoring> findAll() {
        List<Tutoring> tutorias = new ArrayList<>();
        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            stmt = conn.createStatement();
            rs = stmt.executeQuery("SELECT id, estudiante_id, tutor_id, materia_id, estado, fecha, hora FROM tutorias");

            while (rs.next()) {
                Tutoring tutoria = new Tutoring(
                    rs.getInt("id"),
                    rs.getInt("estudiante_id"),
                    rs.getInt("tutor_id"),
                    rs.getInt("materia_id"),
                    rs.getString("estado"),
                    rs.getString("fecha"),
                    rs.getString("hora")
                );
                tutorias.add(tutoria);
            }
        } catch (Exception e) {
            System.err.println("Error fetching tutorias: " + e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(stmt);
            DatabaseService.closeConnection(conn);
        }

        return tutorias;
    }

    public Tutoring findById(int id) {
        if (id <= 0) return null;
        
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, estudiante_id, tutor_id, materia_id, estado, fecha, hora FROM tutorias WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Tutoring(
                    rs.getInt("id"),
                    rs.getInt("estudiante_id"),
                    rs.getInt("tutor_id"),
                    rs.getInt("materia_id"),
                    rs.getString("estado"),
                    rs.getString("fecha"),
                    rs.getString("hora")
                );
            }
        } catch (Exception e) {
            System.err.println("Error fetching tutoria: " + e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return null;
    }

    public List<Tutoring> findByStudentId(int studentId) {
        if (studentId <= 0) return new ArrayList<>();
        
        List<Tutoring> tutorias = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, estudiante_id, tutor_id, materia_id, estado, fecha, hora FROM tutorias WHERE estudiante_id = ?");
            pstmt.setInt(1, studentId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Tutoring tutoria = new Tutoring(
                    rs.getInt("id"),
                    rs.getInt("estudiante_id"),
                    rs.getInt("tutor_id"),
                    rs.getInt("materia_id"),
                    rs.getString("estado"),
                    rs.getString("fecha"),
                    rs.getString("hora")
                );
                tutorias.add(tutoria);
            }
        } catch (Exception e) {
            System.err.println("Error fetching tutorias by student: " + e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return tutorias;
    }

    public List<Tutoring> findByTutorId(int tutorId) {
        if (tutorId <= 0) return new ArrayList<>();
        
        List<Tutoring> tutorias = new ArrayList<>();
        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT id, estudiante_id, tutor_id, materia_id, estado, fecha, hora FROM tutorias WHERE tutor_id = ?");
            pstmt.setInt(1, tutorId);
            rs = pstmt.executeQuery();

            while (rs.next()) {
                Tutoring tutoria = new Tutoring(
                    rs.getInt("id"),
                    rs.getInt("estudiante_id"),
                    rs.getInt("tutor_id"),
                    rs.getInt("materia_id"),
                    rs.getString("estado"),
                    rs.getString("fecha"),
                    rs.getString("hora")
                );
                tutorias.add(tutoria);
            }
        } catch (Exception e) {
            System.err.println("Error fetching tutorias by tutor: " + e.getMessage());
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }

        return tutorias;
    }

    public void createTutoring(Tutoring tutoria) {
        if (tutoria == null) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "INSERT INTO tutorias (estudiante_id, tutor_id, materia_id, estado, fecha, hora) VALUES (?, ?, ?, ?, ?, ?)";
            pstmt = conn.prepareStatement(query);
            pstmt.setInt(1, tutoria.getEstudiante_id());
            pstmt.setInt(2, tutoria.getTutor_id());
            pstmt.setInt(3, tutoria.getMateria_id());
            pstmt.setString(4, tutoria.getStatus());
            pstmt.setString(5, tutoria.getFecha());
            pstmt.setString(6, tutoria.getHora());
            pstmt.executeUpdate();
        } catch (Exception e) {
            System.err.println("Error creating tutoria: " + e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void update(Tutoring tutoria) {
        if (tutoria == null || tutoria.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            String query = "UPDATE tutorias SET estado=?, fecha=?, hora=? WHERE id=?";
            pstmt = conn.prepareStatement(query);
            pstmt.setString(1, tutoria.getStatus());
            pstmt.setString(2, tutoria.getFecha());
            pstmt.setString(3, tutoria.getHora());
            pstmt.setInt(4, tutoria.getId());
            pstmt.executeUpdate();
        } catch (Exception e) {
            System.err.println("Error updating tutoria: " + e.getMessage());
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
            pstmt = conn.prepareStatement("DELETE FROM tutorias WHERE id = ?");
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        } catch (Exception e) {
            System.err.println("Error deleting tutoria: " + e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    /**
     * Check if a tutoring session exists with the given ID
     */
    public boolean tutoringExists(int id) {
        if (id <= 0) return false;

        Connection conn = null;
        PreparedStatement pstmt = null;
        ResultSet rs = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("SELECT 1 FROM tutorias WHERE id = ?");
            pstmt.setInt(1, id);
            rs = pstmt.executeQuery();
            return rs.next();
        } catch (Exception e) {
            System.err.println("[ERROR] Error checking tutoria existence: " + e.getMessage());
            return false;
        } finally {
            DatabaseService.closeResultSet(rs);
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    /**
     * Cancel a tutoring session by updating its estado to 'cancelada'
     * Returns true if successful, false if tutoring not found or error
     */
    public boolean cancelTutoring(int id) {
        if (id <= 0) {
            System.err.println("[DEBUG] Invalid tutoring ID for cancellation: " + id);
            return false;
        }

        // Check if tutoring exists first
        if (!tutoringExists(id)) {
            System.err.println("[ERROR] Tutoring not found for ID: " + id);
            return false;
        }

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("UPDATE tutorias SET estado = 'cancelada' WHERE id = ?");
            pstmt.setInt(1, id);
            int rowsAffected = pstmt.executeUpdate();
            
            if (rowsAffected > 0) {
                System.out.println("[DEBUG] Tutoring cancelled successfully - ID: " + id);
                return true;
            } else {
                System.err.println("[ERROR] Failed to cancel tutoring ID: " + id);
                return false;
            }
        } catch (Exception e) {
            System.err.println("[ERROR] SQL exception while cancelling tutoring ID: " + id + " - " + e.getMessage());
            return false;
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    public void updateTutoring(Tutoring tutoring) {
        if (tutoring == null || tutoring.getId() <= 0) return;

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            StringBuilder query = new StringBuilder("UPDATE tutorias SET ");
            
            List<Object> params = new ArrayList<>();
            
            if (tutoring.getStatus() != null && !tutoring.getStatus().isEmpty()) {
                query.append("estado = ?, ");
                params.add(tutoring.getStatus());
            }
            if (tutoring.getFecha() != null && !tutoring.getFecha().isEmpty()) {
                query.append("fecha = ?, ");
                params.add(tutoring.getFecha());
            }
            if (tutoring.getHora() != null && !tutoring.getHora().isEmpty()) {
                query.append("hora = ?, ");
                params.add(tutoring.getHora());
            }
            
            if (params.isEmpty()) {
                return; // Nothing to update
            }
            
            // Remove trailing comma and space
            query.setLength(query.length() - 2);
            query.append(" WHERE id = ?");
            params.add(tutoring.getId());
            
            pstmt = conn.prepareStatement(query.toString());
            for (int i = 0; i < params.size(); i++) {
                pstmt.setObject(i + 1, params.get(i));
            }
            
            pstmt.executeUpdate();
        } catch (Exception e) {
            System.err.println("Error updating tutoria: " + e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

    /**
     * Delete a tutoring session completely
     */
    public void deleteTutoring(int id) {
        if (id <= 0) {
            return;
        }

        Connection conn = null;
        PreparedStatement pstmt = null;

        try {
            conn = DatabaseService.getConnection();
            pstmt = conn.prepareStatement("DELETE FROM tutorias WHERE id = ?");
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("[DEBUG] Tutoring deleted - ID: " + id);
        } catch (Exception e) {
            System.err.println("Error deleting tutoria: " + e.getMessage());
        } finally {
            DatabaseService.closeStatement(pstmt);
            DatabaseService.closeConnection(conn);
        }
    }

}

