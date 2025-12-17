package unitutor.model;

public class Feedback {
    private int id;
    private int estudiante_id;
    private int tutor_id;
    private int rating;
    private String comentario;

    public Feedback() {
        this.id = 0;
        this.estudiante_id = 0;
        this.tutor_id = 0;
        this.rating = 0;
        this.comentario = "";
    }

    public Feedback(int estudiante_id, int tutor_id, int rating, String comentario) {
        this.estudiante_id = estudiante_id;
        this.tutor_id = tutor_id;
        this.rating = rating;
        this.comentario = comentario;
    }

    public Feedback(int id, int estudiante_id, int tutor_id, int rating, String comentario) {
        this.id = id;
        this.estudiante_id = estudiante_id;
        this.tutor_id = tutor_id;
        this.rating = rating;
        this.comentario = comentario;
    }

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

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    @Override
    public String toString() {
        return "Feedback{" +
                "id=" + id +
                ", estudiante_id=" + estudiante_id +
                ", tutor_id=" + tutor_id +
                ", rating=" + rating +
                ", comentario='" + comentario + '\'' +
                '}';
    }
}

