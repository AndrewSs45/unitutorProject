package com.unitutor;

import com.sun.net.httpserver.*;
import com.unitutor.config.DatabaseService;
import com.unitutor.model.*;
import com.unitutor.service.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.*;
import java.net.InetSocketAddress;
import java.util.*;
import java.util.regex.*;

public class BackendServer {

    private static final Logger log = LoggerFactory.getLogger(BackendServer.class);

    private static final int PORT = 8080;
    private HttpServer server;
    private EstudianteService estudianteService;
    private TutorService tutorService;
    private MateriaService materiaService;
    private DisponibilidadService disponibilidadService;
    private TutoriasService tutoriasService;
    private FeedbackService feedbackService;

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@(.+)$";
    private static final String PHONE_REGEX = "^[0-9]{7,15}$";
    private static final String DATE_REGEX = "^\\d{4}-\\d{2}-\\d{2}$";
    private static final String TIME_REGEX = "^([01]?[0-9]|2[0-3]):[0-5][0-9]$";

    public BackendServer() throws IOException {
        DatabaseService.initialize();
        estudianteService = new EstudianteService();
        tutorService = new TutorService();
        materiaService = new MateriaService();
        disponibilidadService = new DisponibilidadService();
        tutoriasService = new TutoriasService();
        feedbackService = new FeedbackService();

        server = HttpServer.create(new InetSocketAddress(PORT), 0);
        setupHandlers();
        server.setExecutor(java.util.concurrent.Executors.newFixedThreadPool(10));
    }

    private void setupHandlers() {
        server.createContext("/api/health", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                if ("GET".equals(exchange.getRequestMethod())) {
                    sendResponse(exchange, 200, "{\"status\": \"ok\"}");
                } else {
                    sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                }
            }
        });

        server.createContext("/api/estudiantes", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    String method = exchange.getRequestMethod();
                    if ("GET".equals(method)) {
                        handleGetEstudiantes(exchange);
                    } else if ("POST".equals(method)) {
                        handleCreateEstudiante(exchange);
                    } else if ("PUT".equals(method)) {
                        handleUpdateEstudiante(exchange);
                    } else if ("DELETE".equals(method)) {
                        handleDeleteEstudiante(exchange);
                    } else {
                        sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                    }
                } catch (Exception e) {
                    log.error("Error handling request: {}", e.getMessage(), e);
                    sendResponse(exchange, 500, "{\"error\":\"Internal server error\"}");
                }
            }
        });

        server.createContext("/api/tutores", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    String method = exchange.getRequestMethod();
                    if ("GET".equals(method)) {
                        handleGetTutores(exchange);
                    } else if ("POST".equals(method)) {
                        handleCreateTutor(exchange);
                    } else if ("PUT".equals(method)) {
                        handleUpdateTutor(exchange);
                    } else if ("DELETE".equals(method)) {
                        handleDeleteTutor(exchange);
                    } else {
                        sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                    }
                } catch (Exception e) {
                    log.error("Error handling request: {}", e.getMessage(), e);
                    sendResponse(exchange, 500, "{\"error\":\"Internal server error\"}");
                }
            }
        });

        server.createContext("/api/materias", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    String method = exchange.getRequestMethod();
                    if ("GET".equals(method)) {
                        handleGetMaterias(exchange);
                    } else if ("POST".equals(method)) {
                        handleCreateMateria(exchange);
                    } else if ("PUT".equals(method)) {
                        handleUpdateMateria(exchange);
                    } else if ("DELETE".equals(method)) {
                        handleDeleteMateria(exchange);
                    } else {
                        sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                    }
                } catch (Exception e) {
                    log.error("Error handling request: {}", e.getMessage(), e);
                    sendResponse(exchange, 500, "{\"error\":\"Internal server error\"}");
                }
            }
        });

        server.createContext("/api/disponibilidad", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    String method = exchange.getRequestMethod();
                    if ("GET".equals(method)) {
                        handleGetDisponibilidades(exchange);
                    } else if ("POST".equals(method)) {
                        handleCreateDisponibilidad(exchange);
                    } else if ("DELETE".equals(method)) {
                        handleDeleteDisponibilidad(exchange);
                    } else {
                        sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                    }
                } catch (Exception e) {
                    log.error("Error handling request: {}", e.getMessage(), e);
                    sendResponse(exchange, 500, "{\"error\":\"Internal server error\"}");
                }
            }
        });

        server.createContext("/api/tutorias", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    String method = exchange.getRequestMethod();
                    if ("GET".equals(method)) {
                        handleGetTutorias(exchange);
                    } else if ("POST".equals(method)) {
                        handleCreateTutoria(exchange);
                    } else if ("PUT".equals(method)) {
                        handleUpdateTutoria(exchange);
                    } else if ("DELETE".equals(method)) {
                        handleDeleteTutoria(exchange);
                    } else {
                        sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                    }
                } catch (Exception e) {
                    log.error("Error handling request: {}", e.getMessage(), e);
                    sendResponse(exchange, 500, "{\"error\":\"Internal server error\"}");
                }
            }
        });

        server.createContext("/api/feedback", new HttpHandler() {
            @Override
            public void handle(HttpExchange exchange) throws IOException {
                try {
                    String method = exchange.getRequestMethod();
                    if ("GET".equals(method)) {
                        handleGetFeedback(exchange);
                    } else if ("POST".equals(method)) {
                        handleCreateFeedback(exchange);
                    } else {
                        sendResponse(exchange, 405, "{\"error\": \"Method not allowed\"}");
                    }
                } catch (Exception e) {
                    log.error("Error handling request: {}", e.getMessage(), e);
                    sendResponse(exchange, 500, "{\"error\":\"Internal server error\"}");
                }
            }
        });
    }

    private void handleGetEstudiantes(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        
        if (query != null && query.contains("id=")) {
            String idStr = query.replaceAll(".*id=([0-9]+).*", "$1");
            try {
                int id = Integer.parseInt(idStr);
                if (id > 0) {
                    Estudiante est = estudianteService.findById(id);
                    if (est != null) {
                        String json = "{\"id\":" + est.getId()
                            + ",\"nombre\":\"" + escapeJson(est.getNombre()) + "\""
                            + ",\"email\":\"" + escapeJson(est.getEmail()) + "\""
                            + ",\"telefono\":\"" + escapeJson(est.getTelefono()) + "\"}";
                        sendResponse(exchange, 200, json);
                        return;
                    } else {
                        sendResponse(exchange, 404, "{\"error\": \"Estudiante not found\"}");
                        return;
                    }
                }
            } catch (NumberFormatException e) {
                sendResponse(exchange, 400, "{\"error\": \"Invalid id parameter\"}");
                return;
            }
        }
        
        List<Estudiante> estudiantes = estudianteService.findAll();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < estudiantes.size(); i++) {
            Estudiante est = estudiantes.get(i);
            if (i > 0) json.append(",");
            json.append("{\"id\":").append(est.getId())
                .append(",\"nombre\":\"").append(escapeJson(est.getNombre())).append("\"")
                .append(",\"email\":\"").append(escapeJson(est.getEmail())).append("\"")
                .append(",\"telefono\":\"").append(escapeJson(est.getTelefono())).append("\"}");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    private void handleCreateEstudiante(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        String nombre = parseJsonValue(body, "nombre");
        String email = parseJsonValue(body, "email");
        String telefono = parseJsonValue(body, "telefono");

        if (nombre == null || nombre.isEmpty()) {
            sendResponse(exchange, 400, "{\"error\": \"nombre is required\"}");
            return;
        }
        if (email == null || !isValidEmail(email)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid email format\"}");
            return;
        }
        if (telefono == null || !isValidPhone(telefono)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid phone format: must be 7-15 digits\"}");
            return;
        }

        Estudiante est = new Estudiante(nombre, email);
        est.setTelefono(telefono);
        estudianteService.save(est);
        sendResponse(exchange, 201, "{\"message\": \"Estudiante created\"}");
    }

    private void handleUpdateEstudiante(HttpExchange exchange) throws IOException {
        sendResponse(exchange, 501, "{\"error\": \"Not implemented\"}");
    }

    private void handleDeleteEstudiante(HttpExchange exchange) throws IOException {
        sendResponse(exchange, 501, "{\"error\": \"Not implemented\"}");
    }

    private void handleGetTutores(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        
        if (query != null && query.contains("id=")) {
            String idStr = query.replaceAll(".*id=([0-9]+).*", "$1");
            try {
                int id = Integer.parseInt(idStr);
                if (id > 0) {
                    Tutor tutor = tutorService.findById(id);
                    if (tutor != null) {
                        String json = "{\"id\":" + tutor.getId()
                            + ",\"nombre\":\"" + escapeJson(tutor.getNombre()) + "\""
                            + ",\"email\":\"" + escapeJson(tutor.getEmail()) + "\""
                            + ",\"telefono\":\"" + escapeJson(tutor.getTelefono()) + "\"}";
                        sendResponse(exchange, 200, json);
                        return;
                    } else {
                        sendResponse(exchange, 404, "{\"error\": \"Tutor not found\"}");
                        return;
                    }
                }
            } catch (NumberFormatException e) {
                sendResponse(exchange, 400, "{\"error\": \"Invalid id parameter\"}");
                return;
            }
        }
        
        List<Tutor> tutores = tutorService.findAll();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < tutores.size(); i++) {
            Tutor tutor = tutores.get(i);
            if (i > 0) json.append(",");
            json.append("{\"id\":").append(tutor.getId())
                .append(",\"nombre\":\"").append(escapeJson(tutor.getNombre())).append("\"")
                .append(",\"email\":\"").append(escapeJson(tutor.getEmail())).append("\"")
                .append(",\"telefono\":\"").append(escapeJson(tutor.getTelefono())).append("\"}");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    private void handleCreateTutor(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        String nombre = parseJsonValue(body, "nombre");
        String email = parseJsonValue(body, "email");
        String telefono = parseJsonValue(body, "telefono");

        if (nombre == null || nombre.isEmpty()) {
            sendResponse(exchange, 400, "{\"error\": \"nombre is required\"}");
            return;
        }
        if (email == null || !isValidEmail(email)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid email format\"}");
            return;
        }
        if (telefono == null || !isValidPhone(telefono)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid phone format\"}");
            return;
        }

        Tutor tutor = new Tutor(nombre, email, telefono, 0);
        tutorService.save(tutor);
        sendResponse(exchange, 201, "{\"message\": \"Tutor created\"}");
    }

    private void handleUpdateTutor(HttpExchange exchange) throws IOException {
        sendResponse(exchange, 501, "{\"error\": \"Not implemented\"}");
    }

    private void handleDeleteTutor(HttpExchange exchange) throws IOException {
        sendResponse(exchange, 501, "{\"error\": \"Not implemented\"}");
    }

    private void handleGetMaterias(HttpExchange exchange) throws IOException {
        List<Materia> materias = materiaService.findAll();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < materias.size(); i++) {
            Materia mat = materias.get(i);
            if (i > 0) json.append(",");
            json.append("{\"id\":").append(mat.getId())
                .append(",\"nombre\":\"").append(escapeJson(mat.getNombre())).append("\"")
                .append(",\"descripcion\":\"").append(escapeJson(mat.getDescripcion())).append("\"}");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    private void handleCreateMateria(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        String nombre = parseJsonValue(body, "nombre");
        String descripcion = parseJsonValue(body, "descripcion");

        if (nombre == null || nombre.isEmpty()) {
            sendResponse(exchange, 400, "{\"error\": \"nombre is required\"}");
            return;
        }

        Materia mat = new Materia(nombre, descripcion);
        materiaService.save(mat);
        sendResponse(exchange, 201, "{\"message\": \"Materia created\"}");
    }

    private void handleUpdateMateria(HttpExchange exchange) throws IOException {
        sendResponse(exchange, 501, "{\"error\": \"Not implemented\"}");
    }

    private void handleDeleteMateria(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        if (query == null || !query.contains("id=")) {
            sendResponse(exchange, 400, "{\"error\": \"id parameter required\"}");
            return;
        }
        
        String idStr = query.replaceAll(".*id=([0-9]+).*", "$1");
        try {
            int id = Integer.parseInt(idStr);
            materiaService.delete(id);
            sendResponse(exchange, 200, "{\"message\": \"Materia deleted\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid id parameter\"}");
        }
    }

    private void handleGetDisponibilidades(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        List<Disponibilidad> disponibilidades = disponibilidadService.findAll();
        
        if (query != null && (query.contains("tutorId=") || query.contains("tutor_id="))) {
            String tutorIdStr = query.replaceAll(".*tutor(?:_?[iI])?d=([0-9]+).*", "$1");
            try {
                int tutorId = Integer.parseInt(tutorIdStr);
                List<Disponibilidad> filtered = new ArrayList<>();
                for (Disponibilidad d : disponibilidades) {
                    if (d.getTutor_id() == tutorId) {
                        filtered.add(d);
                    }
                }
                disponibilidades = filtered;
            } catch (NumberFormatException e) {
            }
        }
        
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < disponibilidades.size(); i++) {
            Disponibilidad disp = disponibilidades.get(i);
            if (i > 0) json.append(",");
            json.append("{\"id\":").append(disp.getId())
                .append(",\"tutorId\":").append(disp.getTutor_id())
                .append(",\"diaSemana\":\"").append(escapeJson(disp.getDia_semana())).append("\"")
                .append(",\"horaInicio\":\"").append(escapeJson(disp.getHora_inicio())).append("\"")
                .append(",\"horaFin\":\"").append(escapeJson(disp.getHora_fin())).append("\"}");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    private void handleCreateDisponibilidad(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        
        String tutorIdStr = parseJsonValue(body, "tutorId");
        if (tutorIdStr == null) {
            tutorIdStr = parseJsonValue(body, "tutor_id");
        }
        
        String diaSemana = parseJsonValue(body, "diaSemana");
        if (diaSemana == null) {
            diaSemana = parseJsonValue(body, "dia_semana");
        }
        
        String horaInicio = parseJsonValue(body, "horaInicio");
        if (horaInicio == null) {
            horaInicio = parseJsonValue(body, "hora_inicio");
        }
        
        String horaFin = parseJsonValue(body, "horaFin");
        if (horaFin == null) {
            horaFin = parseJsonValue(body, "hora_fin");
        }

        if (tutorIdStr == null || tutorIdStr.isEmpty()) {
            sendResponse(exchange, 400, "{\"error\": \"tutorId is required\"}");
            return;
        }
        if (diaSemana == null || diaSemana.isEmpty()) {
            sendResponse(exchange, 400, "{\"error\": \"diaSemana is required\"}");
            return;
        }
        if (horaInicio == null || !isValidTime(horaInicio)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid horaInicio format (HH:mm)\"}");
            return;
        }
        if (horaFin == null || !isValidTime(horaFin)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid horaFin format (HH:mm)\"}");
            return;
        }

        try {
            int tutorId = Integer.parseInt(tutorIdStr);
            Disponibilidad disp = new Disponibilidad(tutorId, diaSemana, horaInicio, horaFin);
            disponibilidadService.save(disp);
            sendResponse(exchange, 201, "{\"message\": \"Disponibilidad created\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid tutorId format\"}");
        }
    }

    private void handleDeleteDisponibilidad(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        if (query == null || !query.contains("id=")) {
            sendResponse(exchange, 400, "{\"error\": \"id parameter required\"}");
            return;
        }
        
        String idStr = query.replaceAll(".*id=([0-9]+).*", "$1");
        try {
            int id = Integer.parseInt(idStr);
            disponibilidadService.delete(id);
            sendResponse(exchange, 200, "{\"message\": \"Disponibilidad deleted\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid id parameter\"}");
        }
    }

    private void handleGetTutorias(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        List<Tutoring> tutorias = tutoriasService.findAll();
        
        if (query != null && (query.contains("tutor_id=") || query.contains("tutorId="))) {
            String tutorIdStr = query.replaceAll(".*tutor(?:_?[iI])?d=([0-9]+).*", "$1");
            try {
                int tutorId = Integer.parseInt(tutorIdStr);
                List<Tutoring> filtered = new ArrayList<>();
                for (Tutoring t : tutorias) {
                    if (t.getTutor_id() == tutorId) {
                        filtered.add(t);
                    }
                }
                tutorias = filtered;
            } catch (NumberFormatException e) {
            }
        }
        else if (query != null && (query.contains("student_id=") || query.contains("studentId="))) {
            String studentIdStr = query.replaceAll(".*student(?:_?[iI])?d=([0-9]+).*", "$1");
            try {
                int studentId = Integer.parseInt(studentIdStr);
                List<Tutoring> filtered = new ArrayList<>();
                for (Tutoring t : tutorias) {
                    if (t.getEstudiante_id() == studentId) {
                        filtered.add(t);
                    }
                }
                tutorias = filtered;
            } catch (NumberFormatException e) {
            }
        }
        
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < tutorias.size(); i++) {
            Tutoring tut = tutorias.get(i);
            String subjectName = "";
            if (tut.getMateria_id() > 0) {
                Materia materia = materiaService.findById(tut.getMateria_id());
                if (materia != null) {
                    subjectName = materia.getNombre();
                }
            }
            
            if (i > 0) json.append(",");
            json.append("{\"id\":").append(tut.getId())
                .append(",\"estudianteId\":").append(tut.getEstudiante_id())
                .append(",\"tutor_id\":").append(tut.getTutor_id())
                .append(",\"tutorId\":").append(tut.getTutor_id())
                .append(",\"materiaId\":").append(tut.getMateria_id())
                .append(",\"subject\":\"").append(escapeJson(subjectName)).append("\"")
                .append(",\"status\":\"").append(escapeJson(tut.getStatus() != null ? tut.getStatus() : "")).append("\"")
                .append(",\"fecha\":\"").append(escapeJson(tut.getFecha())).append("\"")
                .append(",\"hora\":\"").append(escapeJson(tut.getHora())).append("\"")
                .append(",\"estado\":\"").append(escapeJson(tut.getStatus())).append("\"}");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    private void handleUpdateTutoria(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        String body = readBody(exchange);
        
        if (query == null || !query.contains("id=")) {
            sendResponse(exchange, 400, "{\"error\": \"id parameter required\"}");
            return;
        }
        
        String idStr = query.replaceAll(".*id=([0-9]+).*", "$1");
        try {
            int id = Integer.parseInt(idStr);
            String estado = parseJsonValue(body, "estado");
            if (estado == null) {
                estado = "Cancelada";
            }
            String fecha = parseJsonValue(body, "fecha");
            String hora = parseJsonValue(body, "hora");
            
            if (!estado.equals("Cancelada") && !estado.equals("agendada") && !estado.equals("completada")) {
                sendResponse(exchange, 400, "{\"error\": \"Invalid estado. Must be 'agendada', 'completada', or 'Cancelada'\"}");
                return;
            }
            
            Tutoring tut = new Tutoring();
            tut.setId(id);
            tut.setStatus(estado);
            if (fecha != null) {
                tut.setFecha(fecha);
            }
            if (hora != null) {
                tut.setHora(hora);
            }
            
            tutoriasService.updateTutoring(tut);
            sendResponse(exchange, 200, "{\"message\": \"Tutoria updated\", \"estado\": \"" + escapeJson(estado) + "\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid id parameter\"}");
        }
    }

    private void handleDeleteTutoria(HttpExchange exchange) throws IOException {
        String query = exchange.getRequestURI().getQuery();
        if (query == null || !query.contains("id=")) {
            sendResponse(exchange, 400, "{\"error\": \"id parameter required\"}");
            return;
        }
        
        String idStr = query.replaceAll(".*id=([0-9]+).*", "$1");
        try {
            int id = Integer.parseInt(idStr);
            tutoriasService.deleteTutoring(id);
            sendResponse(exchange, 200, "{\"message\": \"Tutoria deleted\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid id parameter\"}");
        }
    }

    private void handleCreateTutoria(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        String estudianteIdStr = parseJsonValue(body, "estudianteId");
        String tutorIdStr = parseJsonValue(body, "tutorId");
        String materiaIdStr = parseJsonValue(body, "materiaId");
        String fecha = parseJsonValue(body, "fecha");
        String hora = parseJsonValue(body, "hora");
        String estado = parseJsonValue(body, "estado");

        if (estudianteIdStr == null) {
            sendResponse(exchange, 400, "{\"error\": \"estudianteId is required\"}");
            return;
        }
        if (tutorIdStr == null) {
            sendResponse(exchange, 400, "{\"error\": \"tutorId is required\"}");
            return;
        }
        if (materiaIdStr == null) {
            sendResponse(exchange, 400, "{\"error\": \"materiaId is required\"}");
            return;
        }
        if (fecha == null || !isValidDate(fecha)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid fecha format (YYYY-MM-DD)\"}");
            return;
        }
        if (hora == null || !isValidTime(hora)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid hora format (HH:mm)\"}");
            return;
        }
        if (estado == null) {
            estado = "agendada";
        }
        if (!isValidEstado(estado)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid estado: must be agendada, completada, or cancelada\"}");
            return;
        }

        try {
            int estudianteId = Integer.parseInt(estudianteIdStr);
            int tutorId = Integer.parseInt(tutorIdStr);
            int materiaId = Integer.parseInt(materiaIdStr);
            Tutoring tut = new Tutoring(estudianteId, tutorId, materiaId, estado, fecha, hora);
            tutoriasService.createTutoring(tut);
            sendResponse(exchange, 201, "{\"message\": \"Tutoria created\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid ID format\"}");
        }
    }

    private void handleGetFeedback(HttpExchange exchange) throws IOException {
        List<FeedbackDetail> feedbacks = feedbackService.findAll();
        StringBuilder json = new StringBuilder("[");
        for (int i = 0; i < feedbacks.size(); i++) {
            FeedbackDetail fb = feedbacks.get(i);
            if (i > 0) json.append(",");
            json.append("{\"id\":").append(fb.getId())
                .append(",\"tutoriaId\":").append(fb.getTutoria_id())
                .append(",\"puntaje\":").append(fb.getPuntaje())
                .append(",\"comentario\":\"").append(escapeJson(fb.getComentario())).append("\"}");
        }
        json.append("]");
        sendResponse(exchange, 200, json.toString());
    }

    private void handleCreateFeedback(HttpExchange exchange) throws IOException {
        String body = readBody(exchange);
        String tutoriaIdStr = parseJsonValue(body, "tutoria_id");
        if (tutoriaIdStr == null) {
            tutoriaIdStr = parseJsonValue(body, "tutoriaId");
        }
        String puntajeStr = parseJsonValue(body, "puntaje");
        String comentario = parseJsonValue(body, "comentario");

        if (tutoriaIdStr == null) {
            sendResponse(exchange, 400, "{\"error\": \"tutoria_id or tutoriaId is required\"}");
            return;
        }
        if (puntajeStr == null || !isValidScore(puntajeStr)) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid puntaje: must be 1-5\"}");
            return;
        }

        try {
            int tutoriaId = Integer.parseInt(tutoriaIdStr);
            int puntaje = Integer.parseInt(puntajeStr);
            feedbackService.create(tutoriaId, puntaje, comentario != null ? comentario : "");
            sendResponse(exchange, 201, "{\"message\": \"Feedback created\"}");
        } catch (NumberFormatException e) {
            sendResponse(exchange, 400, "{\"error\": \"Invalid ID or puntaje format\"}");
        }
    }

    private boolean isValidEmail(String email) {
        return Pattern.matches(EMAIL_REGEX, email);
    }

    private boolean isValidPhone(String phone) {
        return Pattern.matches(PHONE_REGEX, phone);
    }

    private boolean isValidDate(String date) {
        return Pattern.matches(DATE_REGEX, date);
    }

    private boolean isValidTime(String time) {
        return Pattern.matches(TIME_REGEX, time);
    }

    private boolean isValidEstado(String estado) {
        return estado != null && (estado.equals("agendada") || estado.equals("completada") || estado.equals("cancelada"));
    }

    private boolean isValidScore(String score) {
        try {
            int s = Integer.parseInt(score);
            return s >= 1 && s <= 5;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String escapeJson(String str) {
        if (str == null) return "";
        return str.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", "\\n").replace("\r", "\\r");
    }

    private String readBody(HttpExchange exchange) throws IOException {
        InputStream is = exchange.getRequestBody();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is));
        StringBuilder body = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            body.append(line);
        }
        return body.toString();
    }

    private String parseJsonValue(String json, String key) {
        if (json == null || json.isEmpty()) return null;
        String pattern = "\"" + key + "\":\"([^\"]*)\"";
        Pattern p = Pattern.compile(pattern);
        java.util.regex.Matcher m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        pattern = "\"" + key + "\":([0-9]+)";
        p = Pattern.compile(pattern);
        m = p.matcher(json);
        if (m.find()) {
            return m.group(1);
        }
        return null;
    }

    private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
        exchange.getResponseHeaders().set("Content-Type", "application/json");
        String origin = exchange.getRequestHeaders().getFirst("Origin");
        if (origin != null && (origin.equals("http://localhost:3000") || origin.equals("http://localhost:5173") || origin.equals("http://127.0.0.1:3000"))) {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", origin);
        }
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization");
        byte[] responseBytes = response.getBytes();
        exchange.sendResponseHeaders(statusCode, responseBytes.length);
        OutputStream os = exchange.getResponseBody();
        os.write(responseBytes);
        os.close();
    }

    public void start() {
        try {
            server.start();
            log.info("========================================");
            log.info("UniTutor Backend Server Started");
            log.info("Port: {}", PORT);
            log.info("========================================");
            log.info("Server is listening on http://localhost:{}", PORT);
            log.info("Press Ctrl+C to stop");
            
            while (true) {
                Thread.sleep(1000);
            }
        } catch (Exception e) {
            log.error("ERROR: {}", e.getMessage(), e);
        }
    }

    public static void main(String[] args) {
        try {
            BackendServer backend = new BackendServer();
            backend.start();
        } catch (Exception e) {
            log.error("FATAL ERROR: {}", e.getMessage(), e);
        }
    }
}
