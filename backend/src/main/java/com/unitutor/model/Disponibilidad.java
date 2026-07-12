package com.unitutor.model;

public class Disponibilidad {
    private int id;
    private int tutor_id;
    private String dia_semana;
    private String hora_inicio;
    private String hora_fin;

    public Disponibilidad() {
        this.id = 0;
        this.tutor_id = 0;
        this.dia_semana = "";
        this.hora_inicio = "";
        this.hora_fin = "";
    }

    public Disponibilidad(int tutor_id, String dia_semana, String hora_inicio, String hora_fin) {
        this.tutor_id = tutor_id;
        this.dia_semana = dia_semana;
        this.hora_inicio = hora_inicio;
        this.hora_fin = hora_fin;
    }

    public Disponibilidad(int id, int tutor_id, String dia_semana, String hora_inicio, String hora_fin) {
        this.id = id;
        this.tutor_id = tutor_id;
        this.dia_semana = dia_semana;
        this.hora_inicio = hora_inicio;
        this.hora_fin = hora_fin;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getTutor_id() { return tutor_id; }
    public void setTutor_id(int tutor_id) { this.tutor_id = tutor_id; }
    public String getDia_semana() { return dia_semana; }
    public void setDia_semana(String dia_semana) { this.dia_semana = dia_semana; }
    public String getHora_inicio() { return hora_inicio; }
    public void setHora_inicio(String hora_inicio) { this.hora_inicio = hora_inicio; }
    public String getHora_fin() { return hora_fin; }
    public void setHora_fin(String hora_fin) { this.hora_fin = hora_fin; }

    @Override
    public String toString() {
        return "Disponibilidad{" +
                "id=" + id +
                ", tutor_id=" + tutor_id +
                ", dia_semana='" + dia_semana + '\'' +
                ", hora_inicio='" + hora_inicio + '\'' +
                ", hora_fin='" + hora_fin + '\'' +
                '}';
    }
}
