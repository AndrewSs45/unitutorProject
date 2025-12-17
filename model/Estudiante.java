package model;

/**
 * Clase Estudiante - Representa un estudiante en el sistema
 * Hereda de Usuario y contiene datos específicos del estudiante
 */
public class Estudiante {
    private int id;
    private String nombre;
    private String email;
    private String telefono;

    // Constructores
    public Estudiante() {
        this.id = 0;
        this.nombre = "";
        this.email = "";
        this.telefono = "";
    }

    public Estudiante(String nombre, String email) {
        this.nombre = nombre;
        this.email = email;
        this.telefono = "";
    }

    public Estudiante(int id, String nombre, String email, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.telefono = telefono;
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

    @Override
    public String toString() {
        return "Estudiante{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
