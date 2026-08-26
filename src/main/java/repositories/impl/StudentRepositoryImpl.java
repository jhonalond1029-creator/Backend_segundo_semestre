package repositories.impl;

import models.Student;
import repositories.StudentRepository;

import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private final List<Student> listStudents;

    public StudentRepositoryImpl(List<Student> listStudents) {
        this.listStudents = listStudents;
    }

    @Override
    public void save(Student student) {
        listStudents.add(student);
    }

    @Override
    public Student findById(long id) {
        for (Student student : listStudents){
            if (student.getId()==id);{
                return student;
            }
        }
        return null;
    }

    @Override
    public void deleteById(long id) {
        Student student = (Student) findById(id);
        if (student != null){
            listStudents.remove(student);
        }
    }



    @Override
    public List<Student> findALl() {
        return listStudents;
    }
}
