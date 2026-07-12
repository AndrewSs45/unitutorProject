package com.unitutor.client.repository;

import com.unitutor.client.model.Tutoring;
import com.unitutor.client.data.impl.ApiClient;
import com.unitutor.client.util.JsonParser;
import java.io.IOException;
import java.util.List;

public class TutoringRepository {

    public void save(Tutoring tutoring) {
        try {
            String json = buildTutoringJson(tutoring);
            String response = ApiClient.post("/api/tutorias", json);

            if (response != null && !response.isEmpty()) {
                Tutoring saved = JsonParser.fromJson(response, Tutoring.class);
                if (saved != null && saved.getId() > 0) {
                    tutoring.setId(saved.getId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error guardando tutoría: " + e.getMessage());
        }
    }

    private String buildTutoringJson(Tutoring tutoring) {
        return "{" +
            "\"estudianteId\":" + tutoring.getEstudiante_id() + "," +
            "\"tutorId\":" + tutoring.getTutor_id() + "," +
            "\"materiaId\":" + tutoring.getMateria_id() + "," +
            "\"fecha\":\"" + tutoring.getFecha() + "\"," +
            "\"hora\":\"" + tutoring.getHora() + "\"" +
            "}";
    }

    public Tutoring findById(int id) {
        if (id <= 0) return null;

        try {
            String response = ApiClient.get("/api/tutorias?id=" + id);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Tutoring.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando tutoría: " + e.getMessage());
        }
        return null;
    }

    public void update(Tutoring tutoring) {
        if (tutoring == null || tutoring.getId() <= 0) return;

        try {
            String json = "{\"estado\":\"" + tutoring.getStatus() + "\"}";
            ApiClient.put("/api/tutorias?id=" + tutoring.getId(), json);
        } catch (IOException e) {
            System.err.println("Error actualizando tutoría: " + e.getMessage());
        }
    }

    public List<Tutoring> findByTutorId(int tutorId) {
        if (tutorId <= 0) return java.util.Collections.emptyList();

        try {
            String response = ApiClient.get("/api/tutorias?tutorId=" + tutorId);
            if (response != null && !response.isEmpty()) {
                List<Tutoring> result = JsonParser.fromJsonArray(response, Tutoring.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error buscando tutorías: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public List<Tutoring> findByStudentId(int studentId) {
        if (studentId <= 0) return java.util.Collections.emptyList();

        try {
            String response = ApiClient.get("/api/tutorias?studentId=" + studentId);
            if (response != null && !response.isEmpty()) {
                List<Tutoring> result = JsonParser.fromJsonArray(response, Tutoring.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error buscando tutorías: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public List<Tutoring> findAll() {
        try {
            String response = ApiClient.get("/api/tutorias");
            if (response != null && !response.isEmpty()) {
                List<Tutoring> result = JsonParser.fromJsonArray(response, Tutoring.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error fetching all tutorings: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public void delete(int id) {
        if (id <= 0) return;

        try {
            ApiClient.delete("/api/tutorias?id=" + id);
        } catch (IOException e) {
            System.err.println("Error eliminando tutoría: " + e.getMessage());
        }
    }
}
