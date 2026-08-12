package app;

import models.Courses;
import models.Enrollments;
import models.Student;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //crear una lista con 5 estudiantes


        List <Student> estudiantes = new ArrayList<>();
        List<Enrollments> enrollments = new ArrayList<>();
        List<Courses> courses = new ArrayList<>();

        estudiantes.add(new Student(1, "Juan", "Pérez", "juan.perez@email.com","3001234567"));
        estudiantes.add(new Student(2, "María", "Gómez", "maria.gomez@email.com", "3012345678"));
        estudiantes.add(new Student(3, "Carlos", "Rodríguez", "carlos.rodriguez@email.com", "3023456789"));
        estudiantes.add(new Student(4, "Laura", "Martínez", "laura.martinez@email.com", "3034567890"));
        estudiantes.add(new Student(5, "Andrés", "López", "andres.lopez@email.com", "3045678901"));

        //Crear 5 cursos


        courses.add(new Courses(1,"Matemáticas","6:00 AM","Curso de Matemáticas",10));
        courses.add(new Courses(2,"Backend","2:00 PM","Analisis y desarrollo de Software",20));
        courses.add(new Courses(3,"Frontend","6:00 PM","Analisis y desarrollo de Software",20));
        courses.add(new Courses(4,"Metodologías Ágiles","8:00 PM","Analisis y desarrollo de Software",20));
        courses.add(new Courses(5,"Lógica","2:00 PM","Analisis y desarrollo de Software",20));
        courses.add(new Courses(1,"Bases de datos","8:00 PM","Analis y desarrollo de Software",20));


        for (Courses courses : courses) {
            System.out.println();
        }



    }
}
