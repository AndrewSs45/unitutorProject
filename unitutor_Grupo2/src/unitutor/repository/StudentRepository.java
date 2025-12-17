package unitutor.repository;

import unitutor.model.Student;
import unitutor.data.impl.ApiClient;
import unitutor.util.JsonParser;
import java.io.IOException;
import java.util.List;


public class StudentRepository {

    public void save(Student student) {
        if (student == null || student.getNombre() == null || student.getNombre().trim().isEmpty()) {
            System.err.println("Error: Invalid student data");
            return;
        }

        try {
            String json = JsonParser.toJson(student);
            String response = ApiClient.post("/api/estudiantes", json);

            if (response != null && !response.isEmpty()) {
                Student saved = JsonParser.fromJson(response, Student.class);
                if (saved != null) {
                    student.setId(saved.getId());
                }
            }
        } catch (IOException e) {
            System.err.println("Error guardando estudiante: " + e.getMessage());
        }
    }

    public Student findById(int id) {
        if (id <= 0)
            return null;

        try {
            String response = ApiClient.get("/api/estudiantes?id=" + id);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Student.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando estudiante: " + e.getMessage());
        }
        return null;
    }

    public Student searchByEmail(String email) {
        if (email == null || email.trim().isEmpty())
            return null;

        try {
            String response = ApiClient.get("/api/estudiantes?email=" + email);
            if (response != null && !response.isEmpty()) {
                return JsonParser.fromJson(response, Student.class);
            }
        } catch (IOException e) {
            System.err.println("Error buscando estudiante por email: " + e.getMessage());
        }
        return null;
    }

    public List<Student> findAll() {
        try {
            String response = ApiClient.get("/api/estudiantes");
            if (response != null && !response.isEmpty()) {
                List<Student> result = JsonParser.fromJsonArray(response, Student.class);
                return result != null ? result : java.util.Collections.emptyList();
            }
        } catch (IOException e) {
            System.err.println("Error obteniendo estudiantes: " + e.getMessage());
        }
        return java.util.Collections.emptyList();
    }

    public void update(Student student) {
        if (student == null || student.getId() <= 0)
            return;

        try {
            String json = JsonParser.toJson(student);
            ApiClient.put("/api/estudiantes/" + student.getId(), json);
        } catch (IOException e) {
            System.err.println("Error actualizando estudiante: " + e.getMessage());
        }
    }

    public void delete(int id) {
        if (id <= 0)
            return;

        try {
            ApiClient.delete("/api/estudiantes?id=" + id);
        } catch (IOException e) {
            System.err.println("Error eliminando estudiante: " + e.getMessage());
        }
    }
}

