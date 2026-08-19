package app;

import data.DataStore;
import models.Course;
import models.Enrollments;
import models.Student;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        DataStore dataStore = new DataStore();

        //crear una lista con 5 estudiantes

        dataStore.createStudent(new Student(1,"jhonaa","lonodon","jhonai@gmail.com","3104894578"));
        dataStore.createStudent(new Student(2, "Juan", "Pérez", "juan.perez@email.com","3001234567"));

        dataStore.createEnrollment(new Enrollments(1,1,1));

        dataStore.createCourse(new Course(1,"Matemáticas","6:00 AM","Curso de Matemáticas",10));
        dataStore.createCourse(new Course(2,"Backend","2:00 PM","Analisis y desarrollo de Software",20));
        dataStore.createCourse(new Course(3,"Frontend","6:00 PM","Analisis y desarrollo de Software",20));


        dataStore.getAllCourses(1).forEach(course ->{
            System.out.println("Curso: "+course.getMateria()+"\nid:"+course.getIdCourse()+"\nhorario: "+course.getHorario()+"\ndescripción: "+course.getDescripcion()+"\nnúmero de cupos: "+course.getCapacidadMaxima()+"\n");
        } );
        dataStore.getAllStudents(1).forEach(student -> {
            System.out.println("nombre del estudiante: "+student.getFirstName()+" "+student.getLastName()+
                    "\nid estudiante: "+student.getId()+"\ncorreo: "+student.getEmail()+"\ntelefono: "+student.getPhone()+"\n");
        });







        List <Student> estudiantes = new ArrayList<>();
        List<Enrollments> enrollments = new ArrayList<>();
        List<Course> cours = new ArrayList<>();

        estudiantes.add(new Student(1, "Juan", "Pérez", "juan.perez@email.com","3001234567"));
        estudiantes.add(new Student(2, "María", "Gómez", "maria.gomez@email.com", "3012345678"));
        estudiantes.add(new Student(3, "Carlos", "Rodríguez", "carlos.rodriguez@email.com", "3023456789"));
        estudiantes.add(new Student(4, "Laura", "Martínez", "laura.martinez@email.com", "3034567890"));
        estudiantes.add(new Student(5, "Andrés", "López", "andres.lopez@email.com", "3045678901"));

        //Crear 5 cursos


        cours.add(new Course(1,"Matemáticas","6:00 AM","Curso de Matemáticas",10));
        cours.add(new Course(2,"Backend","2:00 PM","Analisis y desarrollo de Software",20));
        cours.add(new Course(3,"Frontend","6:00 PM","Analisis y desarrollo de Software",20));
        cours.add(new Course(4,"Metodologías Ágiles","8:00 PM","Analisis y desarrollo de Software",20));
        cours.add(new Course(5,"Lógica","2:00 PM","Analisis y desarrollo de Software",20));
        cours.add(new Course(1,"Bases de datos","8:00 PM","Analis y desarrollo de Software",20));

        enrollments.add(new Enrollments(1,1,1));
        enrollments.add(new Enrollments(5,1,2));
        enrollments.add(new Enrollments(2,2,2));
        enrollments.add(new Enrollments(3,2,3));
        enrollments.add(new Enrollments(4,2,4));


    }
}
