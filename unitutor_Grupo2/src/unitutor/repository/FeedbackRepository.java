package unitutor.repository;

import unitutor.model.Feedback;
import unitutor.data.impl.ApiClient;
import unitutor.util.JsonParser;
import java.io.IOException;
import java.util.List;


public class FeedbackRepository {

    
    public void saveFeedbackForTutoring(int tutoriaId, int rating, String comment) {
        if (tutoriaId <= 0 || rating < 1 || rating > 5 || comment == null || comment.trim().isEmpty()) {
            System.err.println("Error: Invalid feedback data");
            return;
        }

        try {
            
            String json = "{\"tutoria_id\":" + tutoriaId + ",\"puntaje\":" + rating 
                        + ",\"comentario\":\"" + comment.replace("\\", "\\\\").replace("\"", "\\\"") + "\"}";
            System.out.println("[DEBUG] Sending feedback: " + json);
            String response = ApiClient.post("/api/feedback", json);

            if (response != null && !response.isEmpty()) {
                System.out.println("[DEBUG] Feedback saved: " + response);
            }
        } catch (IOException e) {
            System.err.println("Error guardando feedback: " + e.getMessage());
        }
    }

    
    public void save(Feedback feedback) {
        if (feedback == null || feedback.getEstudiante_id() <= 0 || feedback.getTutor_id() <= 0) {
            System.err.println("Error: Invalid feedback data");
            return;
        }

        if (feedback.getRating() < 1 || feedback.getRating() > 5) {
            System.err.println("Error: Rating must be between 1 and 5");
            return;
        }

        try {
            String json = JsonParser.toJson(feedback);
            String response = ApiClient.post("/api/feedback", json);

            if (response != null && !response.isEmpty()) {
                Feedback saved = JsonParser.fromJson(response, Feedback.class);
                if (saved != null) {
                    feedback.setId(saved.getId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error guardando feedback: " + e.getMessage());
        }
    }

    
    public Feedback findById(int id) {
        if (id <= 0)
            return null;

        try {
            String response = ApiClient.get("/api/feedback?id=" + id);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Feedback.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando feedback: " + e.getMessage());
        }
        return null;
    }

    
    public List<Feedback> findByTutorId(int tutorId) {
        if (tutorId <= 0)
            return java.util.Collections.emptyList();

        try {
            String response = ApiClient.get("/api/feedback?tutorId=" + tutorId);
            if (response != null && !response.isEmpty()) {
                List<Feedback> result = JsonParser.fromJsonArray(response, Feedback.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error buscando feedbacks del tutor: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    
    public List<Feedback> findAll() {
        try {
            String response = ApiClient.get("/api/feedback");
            if (response != null && !response.isEmpty()) {
                List<Feedback> result = JsonParser.fromJsonArray(response, Feedback.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error obteniendo todos los feedbacks: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    
    public double calculateAverageRating(int tutorId) {
        if (tutorId <= 0)
            return 0.0;

        try {
            String response = ApiClient.get("/api/feedback/average?tutorId=" + tutorId);
            if (response != null && !response.isEmpty()) {
                return Double.parseDouble(response);
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("Error calculando promedio: " + e.getMessage());
        }
        return 0.0;
    }

    
    public void update(Feedback feedback) {
        if (feedback == null || feedback.getId() <= 0)
            return;

        try {
            String json = JsonParser.toJson(feedback);
            ApiClient.put("/api/feedback/" + feedback.getId(), json);
        } catch (IOException e) {
            System.err.println("Error actualizando feedback: " + e.getMessage());
        }
    }

    
    public void delete(int id) {
        if (id <= 0)
            return;

        try {
            ApiClient.delete("/api/feedback?id=" + id);
        } catch (IOException e) {
            System.err.println("Error eliminando feedback: " + e.getMessage());
        }
    }
}

