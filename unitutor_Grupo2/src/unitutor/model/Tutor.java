package unitutor.model;

public class Tutor extends User {
    private int materiaId;
    private String materiaNombre;

    public Tutor() {
        super(0, "", "", "", "tutor");
        this.materiaId = 0;
        this.materiaNombre = "";
    }

    public Tutor(String nombre, String email, String telefono, String specialty) {
        super(0, nombre, email, telefono, "tutor");
        this.materiaId = 0;
        this.materiaNombre = specialty;
    }

    public Tutor(int id, String nombre, String email, String telefono, int materiaId) {
        super(id, nombre, email, telefono, "tutor");
        this.materiaId = materiaId;
        this.materiaNombre = "";
    }

    public Tutor(int id, String nombre, String email, String telefono, int materiaId, String materiaNombre) {
        super(id, nombre, email, telefono, "tutor");
        this.materiaId = materiaId;
        this.materiaNombre = materiaNombre;
    }

    public int getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(int materiaId) {
        this.materiaId = materiaId;
    }

    public String getMateriaNombre() {
        return materiaNombre;
    }

    public void setMateriaNombre(String materiaNombre) {
        this.materiaNombre = materiaNombre;
    }

    public String getSpecialty() {
        return materiaNombre;
    }

    public void setSpecialty(String specialty) {
        this.materiaNombre = specialty;
    }

    public String getName() {
        return this.nombre;
    }

    public void setName(String name) {
        this.nombre = name;
    }

    @Override
    public String toString() {
        return "Tutor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", materiaId=" + materiaId +
                ", materiaNombre='" + materiaNombre + '\'' +
                '}';
    }
}

