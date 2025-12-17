package model;

/**
 * Clase Tutoring - Representa una sesión de tutoría programada
 */
public class Tutoring {
    private int id;
    private int estudiante_id;
    private int tutor_id;
    private int materia_id;
    private String subject;
    private String status;
    private String fecha;
    private String hora;

    // Constructores
    public Tutoring() {
        this.id = 0;
        this.estudiante_id = 0;
        this.tutor_id = 0;
        this.materia_id = 0;
        this.subject = "";
        this.status = "scheduled";
        this.fecha = "";
        this.hora = "";
    }

    public Tutoring(int estudiante_id, int tutor_id, int materia_id, String status, String fecha, String hora) {
        this.estudiante_id = estudiante_id;
        this.tutor_id = tutor_id;
        this.materia_id = materia_id;
        this.status = status;
        this.fecha = fecha;
        this.hora = hora;
    }

    public Tutoring(int id, int estudiante_id, int tutor_id, int materia_id, String status, String fecha, String hora) {
        this.id = id;
        this.estudiante_id = estudiante_id;
        this.tutor_id = tutor_id;
        this.materia_id = materia_id;
        this.status = status;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEstudiante_id() {
        return estudiante_id;
    }

    public void setEstudiante_id(int estudiante_id) {
        this.estudiante_id = estudiante_id;
    }

    public int getTutor_id() {
        return tutor_id;
    }

    public void setTutor_id(int tutor_id) {
        this.tutor_id = tutor_id;
    }

    public int getMateria_id() {
        return materia_id;
    }

    public void setMateria_id(int materia_id) {
        this.materia_id = materia_id;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    @Override
    public String toString() {
        return "Tutoring{" +
                "id=" + id +
                ", estudiante_id=" + estudiante_id +
                ", tutor_id=" + tutor_id +
                ", materia_id=" + materia_id +
                ", status='" + status + '\'' +
                ", fecha='" + fecha + '\'' +
                ", hora='" + hora + '\'' +
                '}';
    }
}
