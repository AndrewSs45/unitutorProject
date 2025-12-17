package unitutor.model;

public class Availability {
    private int id;
    private int tutor_id;
    private int tutorId;  
    private String dia_semana;
    private String diaSemana;  
    private String hora_inicio;
    private String horaInicio;  
    private String hora_fin;
    private String horaFin;  

    public Availability() {
        this.id = 0;
        this.tutor_id = 0;
        this.dia_semana = "";
        this.hora_inicio = "";
        this.hora_fin = "";
    }

    public Availability(int tutor_id, String dia_semana, String hora_inicio, String hora_fin) {
        this.tutor_id = tutor_id;
        this.dia_semana = dia_semana;
        this.hora_inicio = hora_inicio;
        this.hora_fin = hora_fin;
    }

    public Availability(int id, int tutor_id, String dia_semana, String hora_inicio, String hora_fin) {
        this.id = id;
        this.tutor_id = tutor_id;
        this.dia_semana = dia_semana;
        this.hora_inicio = hora_inicio;
        this.hora_fin = hora_fin;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getTutor_id() {
        return tutor_id;
    }

    public void setTutor_id(int tutor_id) {
        this.tutor_id = tutor_id;
    }

    public String getDia_semana() {
        return dia_semana;
    }

    public void setDia_semana(String dia_semana) {
        this.dia_semana = dia_semana;
    }

    public String getHora_inicio() {
        return hora_inicio;
    }

    public void setHora_inicio(String hora_inicio) {
        this.hora_inicio = hora_inicio;
    }

    public String getHora_fin() {
        return hora_fin;
    }

    public void setHora_fin(String hora_fin) {
        this.hora_fin = hora_fin;
    }

    public String getDayOfWeek() {
        return this.dia_semana;
    }

    
    public void setTutorId(int tutorId) {
        this.tutorId = tutorId;
        this.tutor_id = tutorId;
    }

    public int getTutorId() {
        return this.tutor_id;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
        this.dia_semana = diaSemana;
    }

    public String getDiaSemana() {
        return this.dia_semana;
    }

    public void setHoraInicio(String horaInicio) {
        this.horaInicio = horaInicio;
        this.hora_inicio = horaInicio;
    }

    public String getHoraInicio() {
        return this.hora_inicio;
    }

    public void setHoraFin(String horaFin) {
        this.horaFin = horaFin;
        this.hora_fin = horaFin;
    }

    public String getHoraFin() {
        return this.hora_fin;
    }

    public void setDayOfWeek(String dayOfWeek) {
        this.dia_semana = dayOfWeek;
    }

    public String getStartTime() {
        return this.hora_inicio;
    }

    public void setStartTime(String startTime) {
        this.hora_inicio = startTime;
    }

    public String getEndTime() {
        return this.hora_fin;
    }

    public void setEndTime(String endTime) {
        this.hora_fin = endTime;
    }

    @Override
    public String toString() {
        return "Availability{" +
                "id=" + id +
                ", tutor_id=" + tutor_id +
                ", dia_semana='" + dia_semana + '\'' +
                ", hora_inicio='" + hora_inicio + '\'' +
                ", hora_fin='" + hora_fin + '\'' +
                '}';
    }
}

