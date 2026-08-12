package models;

import java.time.LocalDateTime;

public class Courses {

    /*private int idProfesor = 0;*/

    private int idCurso;
    private String materia;
    private String horario ;
    private String descripcion ;
    private int capacidadMaxima;
    private String createAt;

    public Courses(int idCurso, String materia, String horario, String descripcion, int capacidadMaxima){

        this.idCurso = idCurso;
        this.materia = materia;
        this.horario = horario;
        this.descripcion = descripcion;
        this.capacidadMaxima = capacidadMaxima;
        this.createAt = LocalDateTime.now().toString();

    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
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
