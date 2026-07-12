package com.unitutor.client.model;

public class Student extends User {

    public Student() {
        super(0, "", "", "", "student");
    }

    public Student(String nombre, String email) {
        super(0, nombre, email, "", "student");
    }

    public Student(int id, String nombre, String email, String telefono) {
        super(id, nombre, email, telefono, "student");
    }

    public String getName() {
        return this.nombre;
    }

    public void setName(String name) {
        this.nombre = name;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", email='" + email + '\'' +
                ", telefono='" + telefono + '\'' +
                '}';
    }
}
