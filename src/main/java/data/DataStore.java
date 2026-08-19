package data;

import models.Course;
import models.Enrollments;
import models.Student;

import java.util.ArrayList;
import java.util.List;

public class DataStore {


    private final List<Student> listStudents;
    private final List<Course> listCours;
    private  final List<Enrollments> listEnrollments;

    public DataStore (){
        listStudents = new ArrayList<>();
        listCours = new ArrayList<>();
        listEnrollments = new ArrayList<>();
    }

    public void createEnrollment (Enrollments enrollment){
        listEnrollments.add(enrollment);
    }

    public Enrollments getEnrollment (long idEnrollment){

        for (Enrollments enrollment : listEnrollments){
            if (enrollment.getIdEnrollment()==idEnrollment){
                return enrollment;
            }
        }
        return null;

    }

    public void deleteEnrollment(long idEnrollment){

        Enrollments enrollments = (Enrollments) getAllEnrollments(idEnrollment);
        if (enrollments != null){
            listEnrollments.remove(idEnrollment);

        }
    }

    public List<Enrollments> getAllEnrollments (long idEnrollment){
        return listEnrollments;
    }



    public void createCourse (Course course){

        listCours.add(course);

    }

    public Course getCourse (long idCourse){

        for(Course course : listCours){
            if (course.getIdCourse()==idCourse);{
                return course;
            }

        }
        return null;
    }

    public void deleteCourse (long idCourse){

        Course course = (Course) getAllCourses(idCourse);
        if (course != null){
            listCours.remove(idCourse);
        }
    }

    public List<Course> getAllCourses (long idCourses){
        return new ArrayList<>(listCours);
    }



    public void createStudent (Student student){

        listStudents.add(student);

    }

    public Student getStudent(long id){
        for (Student student : listStudents){
            if (student.getId()==id);{
                return student;
            }
        }
        return null;
    }

    public void deleteStuden (long id){

        Student student = (Student) getAllStudents(id);
        if (student != null){
            listStudents.remove(student);
        }
    }

    public List<Student> getAllStudents(long id){

        return listStudents;
    }
}
