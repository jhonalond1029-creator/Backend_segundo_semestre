package repositories;

import models.Student;

import java.util.List;

public interface StudentRepository {

    void save (Student student);
    Student findById(long id);
    void deleteById(long id);
    List<Student> findALl();

}
