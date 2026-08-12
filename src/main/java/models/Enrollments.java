package models;

public class Enrollments {

    private int idEstudiante;
    private int idMateria;

    public Enrollments(int idEstudiante, int idMateria) {
        this.idEstudiante = idEstudiante;
        this.idMateria = idMateria;
    }

    public int getIdEstudiante() {
        return idEstudiante;
    }

    public int getIdMateria() {
        return idMateria;
    }
}
