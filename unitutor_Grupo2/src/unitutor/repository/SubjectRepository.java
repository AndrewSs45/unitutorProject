package unitutor.repository;

import unitutor.model.Subject;
import unitutor.data.impl.ApiClient;
import unitutor.util.JsonParser;
import java.io.IOException;
import java.util.List;


public class SubjectRepository {

    
    public void save(Subject subject) {
        if (subject == null || subject.getNombre() == null || subject.getNombre().trim().isEmpty()) {
            System.err.println("Error: Invalid subject data");
            return;
        }

        try {
            String json = JsonParser.toJson(subject);
            String response = ApiClient.post("/api/materias", json);

            if (response != null && !response.isEmpty()) {
                Subject saved = JsonParser.fromJson(response, Subject.class);
                if (saved != null && saved.getId() > 0) {
                    subject.setId(saved.getId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error guardando materia: " + e.getMessage());
        }
    }

    
    public Subject findById(int id) {
        if (id <= 0)
            return null;

        try {
            String response = ApiClient.get("/api/materias?id=" + id);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Subject.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando materia: " + e.getMessage());
        }
        return null;
    }

    
    public List<Subject> findAll() {
        try {
            String response = ApiClient.get("/api/materias");
            if (response != null && !response.isEmpty()) {
                List<Subject> result = JsonParser.fromJsonArray(response, Subject.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error buscando materias: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    
    public void update(Subject subject) {
        if (subject == null || subject.getId() <= 0) {
            System.err.println("Error: Invalid subject data for update");
            return;
        }

        try {
            String json = JsonParser.toJson(subject);
            ApiClient.put("/api/materias/" + subject.getId(), json);
        } catch (IOException e) {
            System.err.println("Error actualizando materia: " + e.getMessage());
        }
    }

    
    public boolean delete(int subjectId) {
        if (subjectId <= 0)
            return false;

        try {
            ApiClient.delete("/api/materias?id=" + subjectId);
            return true;
        } catch (IOException e) {
            System.err.println("Error eliminando materia: " + e.getMessage());
            return false;
        }    }
}
