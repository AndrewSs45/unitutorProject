package unitutor.repository;

import unitutor.model.Availability;
import unitutor.data.impl.ApiClient;
import unitutor.util.JsonParser;
import java.io.IOException;
import java.util.List;


public class AvailabilityRepository {

    public void save(Availability availability) {
        if (availability == null || availability.getTutor_id() <= 0) {
            System.err.println("Error: Invalid availability data");
            return;
        }

        try {
            String json = JsonParser.toJson(availability);
            String response = ApiClient.post("/api/disponibilidad", json);

            if (response != null && !response.isEmpty()) {
                Availability saved = JsonParser.fromJson(response, Availability.class);
                if (saved != null && saved.getId() > 0) {
                    availability.setId(saved.getId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error guardando disponibilidad: " + e.getMessage());
        }
    }

    public Availability findById(int id) {
        if (id <= 0)
            return null;

        try {
            String response = ApiClient.get("/api/disponibilidad?id=" + id);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Availability.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando disponibilidad: " + e.getMessage());
        }
        return null;
    }

    public List<Availability> findByTutorId(int tutorId) {
        if (tutorId <= 0)
            return java.util.Collections.emptyList();

        try {
            String response = ApiClient.get("/api/disponibilidad?tutorId=" + tutorId);
            if (response != null && !response.isEmpty()) {
                List<Availability> result = JsonParser.fromJsonArray(response, Availability.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error buscando disponibilidad: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public List<Availability> findAll() {
        try {
            String response = ApiClient.get("/api/disponibilidad");
            if (response != null && !response.isEmpty()) {
                List<Availability> result = JsonParser.fromJsonArray(response, Availability.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error buscando disponibilidad: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public void update(Availability availability) {
        if (availability == null || availability.getId() <= 0)
            return;

        try {
            String json = JsonParser.toJson(availability);
            ApiClient.put("/api/disponibilidad/" + availability.getId(), json);
        } catch (IOException e) {
            System.err.println("Error actualizando disponibilidad: " + e.getMessage());
        }
    }

    public void delete(int id) {
        if (id <= 0)
            return;

        try {
            ApiClient.delete("/api/disponibilidad?id=" + id);
        } catch (IOException e) {
            System.err.println("Error eliminando disponibilidad: " + e.getMessage());
        }
    }
}

