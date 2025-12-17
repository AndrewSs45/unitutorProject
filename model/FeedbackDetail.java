package model;

/**
 * Clase FeedbackDetail - Representa la retroalimentación/calificación de una tutoría
 */
public class FeedbackDetail {
    private int id;
    private int tutoria_id;
    private int puntaje;
    private String comentario;

    // Constructores
    public FeedbackDetail() {
        this.id = 0;
        this.tutoria_id = 0;
        this.puntaje = 0;
        this.comentario = "";
    }

    public FeedbackDetail(int tutoria_id, int puntaje, String comentario) {
        this.tutoria_id = tutoria_id;
        this.puntaje = puntaje;
        this.comentario = comentario;
    }

    public FeedbackDetail(int id, int tutoria_id, int puntaje, String comentario) {
        this.id = id;
        this.tutoria_id = tutoria_id;
        this.puntaje = puntaje;
        this.comentario = comentario;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTutoria_id() {
        return tutoria_id;
    }

    public void setTutoria_id(int tutoria_id) {
        this.tutoria_id = tutoria_id;
    }

    public int getPuntaje() {
        return puntaje;
    }

    public void setPuntaje(int puntaje) {
        if (puntaje >= 1 && puntaje <= 5) {
            this.puntaje = puntaje;
        }
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "FeedbackDetail{" +
                "id=" + id +
                ", tutoria_id=" + tutoria_id +
                ", puntaje=" + puntaje +
                ", comentario='" + comentario + '\'' +
                '}';
    }
}
