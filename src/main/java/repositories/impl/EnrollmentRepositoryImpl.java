package repositories.impl;

import models.Enrollments;
import repositories.EnrollmentRepository;

import java.util.List;

public class EnrollmentRepositoryImpl implements EnrollmentRepository {

    private  final List<Enrollments> listEnrollments;

    public EnrollmentRepositoryImpl(List<Enrollments> listEnrollments) {
        this.listEnrollments = listEnrollments;
    }

    @Override
    public void save(Enrollments enrollments) {
        listEnrollments.add(enrollments);

    }

    @Override
    public Enrollments findById(long id) {
        for (Enrollments enrollment : listEnrollments){
            if (enrollment.getIdEnrollment()==id){
                return enrollment;
            }
        }
        return null;
    }

    @Override
    public void deleteById(long id) {
        Enrollments enrollments = (Enrollments) findById(id);
        if (enrollments != null){
            listEnrollments.remove(id);

        }
    }

    @Override
    public List<Enrollments> findALl() {
        return listEnrollments;
    }
}
