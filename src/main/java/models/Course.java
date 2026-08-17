package models;

import java.time.LocalDateTime;

public class Course {

    /*private int idProfesor = 0;*/

    private long idCourse;
    private String materia;
    private String horario ;
    private String descripcion ;
    private int capacidadMaxima;
    private String createAt;

    public Course(long idCourse, String materia, String horario, String descripcion, int capacidadMaxima){

        this.idCourse = idCourse;
        this.materia = materia;
        this.horario = horario;
        this.descripcion = descripcion;
        this.capacidadMaxima = capacidadMaxima;
        this.createAt = LocalDateTime.now().toString();

    }

    public long getIdCourse() {
        return idCourse;
    }

    public void setIdCourse(int idCourse) {
        this.idCourse = idCourse;
    }

    public String getMateria() {
        return materia;
    }

    public void setMateria(String materia) {
        this.materia = materia;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public void setCapacidadMaxima(int capacidadMaxima) {
        this.capacidadMaxima = capacidadMaxima;
    }

    public String getCreateAt() {
        return createAt;
    }

    public void setCreateAt(String createAt) {
        this.createAt = createAt;
    }
}
