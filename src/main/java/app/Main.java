package app;

import models.Students;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        //crear una lista con 5 estudiantes



        Students students2 = new Students();
        Students students3 = new Students();
        Students students4 = new Students();
        Students students5 = new Students();




        List <Students> estudiantes = new ArrayList<>();

        estudiantes.add(new Students(1, "Juan", "Pérez", "juan.perez@email.com","3001234567"));
        estudiantes.add(new Students(2, "María", "Gómez", "maria.gomez@email.com", "3012345678"));
        estudiantes.add(new Students(3, "Carlos", "Rodríguez", "carlos.rodriguez@email.com", "3023456789"));
        estudiantes.add(new Students(4, "Laura", "Martínez", "laura.martinez@email.com", "3034567890"));
        estudiantes.add(new Students(5, "Andrés", "López", "andres.lopez@email.com", "3045678901"));





    }
}
