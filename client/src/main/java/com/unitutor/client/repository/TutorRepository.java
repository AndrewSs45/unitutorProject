package com.unitutor.client.repository;

import com.unitutor.client.model.Tutor;
import com.unitutor.client.data.impl.ApiClient;
import com.unitutor.client.util.JsonParser;
import java.io.IOException;
import java.util.List;

public class TutorRepository {

    public void save(Tutor tutor) {
        if (tutor == null || tutor.getNombre() == null || tutor.getNombre().trim().isEmpty()) {
            System.err.println("Error: Invalid tutor data");
            return;
        }

        try {
            String json = JsonParser.toJson(tutor);
            String response = ApiClient.post("/api/tutores", json);

            if (response != null && !response.isEmpty()) {
                Tutor saved = JsonParser.fromJson(response, Tutor.class);
                if (saved != null) {
                    tutor.setId(saved.getId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error guardando tutor: " + e.getMessage());
        }
    }

    public Tutor findById(int id) {
        if (id <= 0) return null;

        try {
            String response = ApiClient.get("/api/tutores?id=" + id);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Tutor.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando tutor: " + e.getMessage());
        }
        return null;
    }

    public List<Tutor> findAll() {
        try {
            String response = ApiClient.get("/api/tutores");
            if (response != null && !response.isEmpty()) {
                List<Tutor> result = JsonParser.fromJsonArray(response, Tutor.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error obteniendo tutores: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public void update(Tutor tutor) {
        if (tutor == null || tutor.getId() <= 0) return;

        try {
            String json = JsonParser.toJson(tutor);
            ApiClient.put("/api/tutores/" + tutor.getId(), json);
        } catch (IOException e) {
            System.err.println("Error actualizando tutor: " + e.getMessage());
        }
    }

    public void delete(int id) {
        if (id <= 0) return;

        try {
            ApiClient.delete("/api/tutores?id=" + id);
        } catch (IOException e) {
            System.err.println("Error eliminando tutor: " + e.getMessage());
        }
    }

    public List<Tutor> getAvailableSlots() {
        return findAll();
    }
}
