package repositories;

import models.Course;

import java.util.List;

public interface CoursesRepository {
    void save (Course course);
    Course findById(long id);
    void deleteById(long id);
    List<Course> findALl();
}
