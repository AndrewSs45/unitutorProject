package model;

/**
 * Clase Tutor - Representa un tutor en el sistema
 * Hereda de Usuario y contiene datos específicos del tutor
 */
public class Tutor {
    private int id;
    private String nombre;
    private String email;
    private String telefono;
    private int materia_id;

    // Constructores
    public Tutor() {
        this.id = 0;
        this.nombre = "";
        this.email = "";
        this.telefono = "";
        this.materia_id = 0;
    }

    public Tutor(String nombre, String email, String telefono, int materia_id) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.materia_id = materia_id;
    }

    public Tutor(int id, String nombre, String email, String telefono, int materia_id) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
        this.materia_id = materia_id;
    }

    // Getters y Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public int getMateria_id() {
        return materia_id;
    }

    public void setMateria_id(int materia_id) {
        this.materia_id = materia_id;
    }

    @Override
    public String toString() {
        return "Tutor{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                ", materia_id=" + materia_id +
                '}';
    }
}
