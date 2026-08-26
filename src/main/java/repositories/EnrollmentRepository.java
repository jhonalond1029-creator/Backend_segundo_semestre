package repositories;

import models.Enrollments;

import java.util.List;

public interface EnrollmentRepository {
    void save (Enrollments enrollments);
    Enrollments findById(long id);
    void deleteById(long id);
    List<Enrollments> findALl();
}
