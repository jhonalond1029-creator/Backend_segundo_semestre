package repositories.impl;


import models.Course;
import repositories.CoursesRepository;

import java.util.List;

public class CoursesRepositoryImpl implements CoursesRepository {

    private final List<Course> listCours;

    public CoursesRepositoryImpl(List<Course> listCours) {
        this.listCours = listCours;
    }

    @Override
    public void save(Course course) {
        listCours.add(course);
    }

    @Override
    public Course findById(long id) {
        for(Course course : listCours){
            if (course.getIdCourse()==id);{
                return course;
            }

        }
        return null;
    }

    @Override
    public void deleteById(long id) {
        Course course = (Course) findById(id);
        if (course != null){
            listCours.remove(id);
        }

    }

    @Override
    public List<Course> findALl() {
        return (listCours);
    }
}
