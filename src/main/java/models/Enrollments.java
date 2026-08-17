package models;

public class Enrollments {

    private long idEnrollment;
    private long idEstudiante;
    private long idMateria;
    public Enrollments(long idEnrollment, long idEstudiante, long idMateria) {
        this.idEstudiante = idEstudiante;
        this.idMateria = idMateria;
    }

    public long getIdEnrollment() {
        return idEnrollment;
    }

    public void setIdEnrollment(long idEnrollment) {
        this.idEnrollment = idEnrollment;
    }

    public long getIdEstudiante() {
        return idEstudiante;
    }

    public void setIdEstudiante(long idEstudiante) {
        this.idEstudiante = idEstudiante;
    }

    public long getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(long idMateria) {
        this.idMateria = idMateria;
    }
}
