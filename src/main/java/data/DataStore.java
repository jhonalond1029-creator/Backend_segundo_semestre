package data;

import models.Courses;
import models.Enrollments;
import models.Student;

import java.util.ArrayList;
import java.util.List;

public class DataStore {


    private final List<Student> listStudents;
    private final List<Courses> listCourses;
   private  final List<Enrollments> listEnrollments;

    public DataStore (){
        listStudents = new ArrayList<>();
        listCourses = new ArrayList<>();
        listEnrollments = new ArrayList<>();
    }

    public Student getStudent(Long id){
        for (Student student : listStudents){

        }
        return null;
    }

    public void deleteStuden (Long id){

        Student student = (Student) getAllStudents(id);
        if (student != null){
            listStudents.remove(student);
        }
    }

    public void addStudent(Student student){

        listStudents.add(student);
    }

    public List<Student> getAllStudents(Long id){

        return listStudents;
    }
}
